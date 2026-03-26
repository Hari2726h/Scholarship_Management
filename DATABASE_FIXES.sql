-- ============================================
-- SCHOLARSHIP PORTAL - COMPREHENSIVE DATABASE FIXES
-- ============================================
-- Run these SQL commands to fix all database schema issues
-- Execute in order on your scholarship_db database

-- ============================================
-- STEP 1: FIX APPLICATIONS TABLE SCHEMA
-- ============================================

-- 1.1: Fix the status column (supports VARCHAR(20) for APPROVED, REJECTED, PENDING)
ALTER TABLE applications MODIFY COLUMN status VARCHAR(20) NOT NULL DEFAULT 'PENDING';

-- 1.2: Ensure created_at column has proper default value
ALTER TABLE applications MODIFY COLUMN created_at DATETIME DEFAULT CURRENT_TIMESTAMP NOT NULL;

-- 1.3: Fix applied_date if needed
ALTER TABLE applications MODIFY COLUMN applied_date DATE;

-- ============================================
-- STEP 2: FIX NOTIFICATIONS TABLE SCHEMA
-- ============================================

-- 2.1: Ensure created_at column has proper default
ALTER TABLE notifications MODIFY COLUMN created_at DATETIME DEFAULT CURRENT_TIMESTAMP NOT NULL;

-- 2.2: Ensure is_read has proper default
ALTER TABLE notifications MODIFY COLUMN is_read BOOLEAN DEFAULT FALSE NOT NULL;

-- ============================================
-- STEP 3: FIX USERS TABLE (if needed)
-- ============================================

-- 3.1: Ensure created_at has proper default
ALTER TABLE users MODIFY COLUMN created_at DATETIME DEFAULT CURRENT_TIMESTAMP NOT NULL;

-- 3.2: Ensure is_active has proper default
ALTER TABLE users MODIFY COLUMN is_active BOOLEAN DEFAULT TRUE NOT NULL;

-- ============================================
-- STEP 4: FIX SCHOLARSHIPS TABLE (if needed)
-- ============================================

-- 4.1: Ensure created_at has proper default
ALTER TABLE scholarships MODIFY COLUMN created_at DATETIME DEFAULT CURRENT_TIMESTAMP NOT NULL;

-- ============================================
-- STEP 5: DATA CLEANUP (if needed)
-- ============================================

-- 5.1: Fix any NULL created_at values in applications
UPDATE applications SET created_at = NOW() WHERE created_at IS NULL;

-- 5.2: Fix any NULL created_at values in notifications
UPDATE notifications SET created_at = NOW() WHERE created_at IS NULL;

-- 5.3: Fix any NULL created_at values in users
UPDATE users SET created_at = NOW() WHERE created_at IS NULL;

-- 5.4: Fix any NULL created_at values in scholarships
UPDATE scholarships SET created_at = NOW() WHERE created_at IS NULL;

-- ============================================
-- STEP 6: VERIFY SCHEMA
-- ============================================

-- Show applications table structure
DESCRIBE applications;

-- Show notifications table structure
DESCRIBE notifications;

-- Show users table structure
DESCRIBE users;

-- Show scholarships table structure
DESCRIBE scholarships;

-- ============================================
-- OPTIONAL: COMPLETE TABLE RECREATION
-- ============================================

-- WARNING: Only run if the above doesn't work and you have no data or have backed it up
-- This will drop and recreate tables with correct schema

-- Backup existing data first (optional):
-- CREATE TABLE applications_backup AS SELECT * FROM applications;

-- Drop and recreate (WARNING: Data Loss!)
-- DROP TABLE IF EXISTS applications;
-- After dropping, restart the Spring Boot application and Hibernate will recreate it correctly