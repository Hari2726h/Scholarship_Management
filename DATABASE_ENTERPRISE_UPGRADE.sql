-- Database migration for Scholarship Scraper support
-- Add source tracking columns

ALTER TABLE scholarship 
ADD COLUMN source VARCHAR(50) DEFAULT 'MANUAL' AFTER is_deleted,
ADD COLUMN source_hash VARCHAR(32) UNIQUE AFTER source,
ADD INDEX idx_source (source),
ADD INDEX idx_source_hash (source_hash);

-- Add scholarship bookmarking
CREATE TABLE IF NOT EXISTS scholarship_bookmark (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    student_id BIGINT NOT NULL,
    scholarship_id BIGINT NOT NULL,
    bookmarked_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (student_id) REFERENCES student(id) ON DELETE CASCADE,
    FOREIGN KEY (scholarship_id) REFERENCES scholarship(id) ON DELETE CASCADE,
    UNIQUE KEY unique_bookmark (student_id, scholarship_id),
    INDEX idx_student_bookmarks (student_id),
    INDEX idx_scholarship_bookmarks (scholarship_id)
);

-- Add waitlist system
ALTER TABLE application
ADD COLUMN priority INT DEFAULT 0 AFTER status,
ADD COLUMN waitlist_position INT DEFAULT NULL AFTER priority,
ADD INDEX idx_waitlist (scholarship_id, status, priority DESC);

-- Add application status for waitlist
-- Enum will be updated in Java code to include WAITLISTED

-- Add recommendation score tracking
CREATE TABLE IF NOT EXISTS recommendation_score (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    student_id BIGINT NOT NULL,
    scholarship_id BIGINT NOT NULL,
    match_score DECIMAL(5,2) NOT NULL COMMENT 'Score from 0.00 to 100.00',
    cgpa_score DECIMAL(5,2),
    income_score DECIMAL(5,2),
    category_score DECIMAL(5,2),
    calculated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (student_id) REFERENCES student(id) ON DELETE CASCADE,
    FOREIGN KEY (scholarship_id) REFERENCES scholarship(id) ON DELETE CASCADE,
    UNIQUE KEY unique_recommendation (student_id, scholarship_id),
    INDEX idx_student_recommendations (student_id, match_score DESC),
    INDEX idx_scholarship_recommendations (scholarship_id, match_score DESC)
);

-- Add profile strength tracking
ALTER TABLE student
ADD COLUMN profile_strength_score INT DEFAULT 0 COMMENT 'Score from 0 to 100',
ADD COLUMN profile_completeness_percentage INT DEFAULT 0,
ADD INDEX idx_profile_strength (profile_strength_score DESC);

-- Add 2FA support
ALTER TABLE user
ADD COLUMN two_factor_enabled BOOLEAN DEFAULT FALSE,
ADD COLUMN two_factor_secret VARCHAR(255) DEFAULT NULL,
ADD COLUMN failed_login_attempts INT DEFAULT 0,
ADD COLUMN account_locked_until TIMESTAMP DEFAULT NULL,
ADD COLUMN last_login_at TIMESTAMP DEFAULT NULL,
ADD COLUMN last_login_ip VARCHAR(45) DEFAULT NULL;

-- Create OTP verification table for 2FA
CREATE TABLE IF NOT EXISTS otp_verification (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    otp_code VARCHAR(6) NOT NULL,
    purpose VARCHAR(50) NOT NULL COMMENT 'LOGIN, PASSWORD_RESET, etc',
    expires_at TIMESTAMP NOT NULL,
    is_used BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES user(id) ON DELETE CASCADE,
    INDEX idx_user_otp (user_id, is_used, expires_at),
    INDEX idx_otp_code (otp_code, expires_at)
);

-- Add scholarship views tracking (for analytics)
CREATE TABLE IF NOT EXISTS scholarship_view (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    scholarship_id BIGINT NOT NULL,
    student_id BIGINT DEFAULT NULL,
    viewed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    ip_address VARCHAR(45) DEFAULT NULL,
    FOREIGN KEY (scholarship_id) REFERENCES scholarship(id) ON DELETE CASCADE,
    FOREIGN KEY (student_id) REFERENCES student(id) ON DELETE SET NULL,
    INDEX idx_scholarship_views (scholarship_id, viewed_at),
    INDEX idx_student_views (student_id, viewed_at)
);

-- Add settings table for admin configuration
CREATE TABLE IF NOT EXISTS system_setting (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    setting_key VARCHAR(100) UNIQUE NOT NULL,
    setting_value TEXT NOT NULL,
    setting_type VARCHAR(20) DEFAULT 'STRING' COMMENT 'STRING, INTEGER, BOOLEAN, JSON',
    description TEXT,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    updated_by VARCHAR(100),
    INDEX idx_setting_key (setting_key)
);

-- Insert default system settings
INSERT INTO system_setting (setting_key, setting_value, setting_type, description) VALUES
('MAX_FILE_SIZE_MB', '5', 'INTEGER', 'Maximum file upload size in megabytes'),
('DEFAULT_SCHOLARSHIP_DEADLINE_DAYS', '90', 'INTEGER', 'Default deadline for new scholarships (days from creation)'),
('NOTIFICATION_FREQUENCY_HOURS', '24', 'INTEGER', 'How often to send digest notifications'),
('AUTO_CLOSE_EXPIRED_SCHOLARSHIPS', 'true', 'BOOLEAN', 'Automatically mark expired scholarships as inactive'),
('MIN_PROFILE_STRENGTH_TO_APPLY', '50', 'INTEGER', 'Minimum profile strength score to apply for scholarships'),
('ENABLE_EMAIL_NOTIFICATIONS', 'true', 'BOOLEAN', 'Enable email notifications system-wide'),
('MAX_LOGIN_ATTEMPTS', '5', 'INTEGER', 'Maximum failed login attempts before account lockout'),
('ACCOUNT_LOCKOUT_DURATION_MINUTES', '30', 'INTEGER', 'Duration of account lockout after max failed attempts')
ON DUPLICATE KEY UPDATE setting_value = VALUES(setting_value);
