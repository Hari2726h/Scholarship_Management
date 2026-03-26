-- Quick Database Fix for "Field 'created_at' doesn't have a default value" Error
-- Run this SQL in your MySQL client

-- Connect to the scholarship_db database first
USE scholarship_db;

-- Fix the applications table by adding DEFAULT CURRENT_TIMESTAMP to created_at
ALTER TABLE applications MODIFY created_at DATETIME DEFAULT CURRENT_TIMESTAMP NOT NULL;

-- Verify the change
DESC applications;

-- You should see created_at column with:
-- DATETIME, NO for Null, NO for Key, DEFAULT: CURRENT_TIMESTAMP, Extra: DEFAULT_GENERATED

-- After running this, restart your Spring Boot application
-- The students should now be able to apply for scholarships without errors
