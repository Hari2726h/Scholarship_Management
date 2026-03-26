-- Database migration script for notification enhancements
-- Add new columns to notifications table

-- Add notification type column
ALTER TABLE notifications 
ADD COLUMN IF NOT EXISTS notification_type VARCHAR(50) DEFAULT 'GENERAL';

-- Add scholarship reference column
ALTER TABLE notifications 
ADD COLUMN IF NOT EXISTS scholarship_id BIGINT;

-- Add action link column
ALTER TABLE notifications 
ADD COLUMN IF NOT EXISTS action_link VARCHAR(500);

-- Add index on notification_type for better query performance
CREATE INDEX IF NOT EXISTS idx_notifications_type ON notifications(notification_type);

-- Add index on scholarship_id for better query performance
CREATE INDEX IF NOT EXISTS idx_notifications_scholarship_id ON notifications(scholarship_id);

-- Add index on user_id and is_read for faster unread count queries
CREATE INDEX IF NOT EXISTS idx_notifications_user_read ON notifications(user_id, is_read);

-- Update existing notifications to have GENERAL type
UPDATE notifications 
SET notification_type = 'GENERAL' 
WHERE notification_type IS NULL;

COMMIT;
