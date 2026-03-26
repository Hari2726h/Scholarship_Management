-- Fix notification table schema mismatch
-- The database has 'title' and 'type' columns that don't exist in the entity
-- Option 1: Make them nullable (safer)
ALTER TABLE notifications MODIFY COLUMN title VARCHAR(255) NULL;
ALTER TABLE notifications MODIFY COLUMN type VARCHAR(100) NULL;

-- Option 2: Drop the columns entirely if not needed (uncomment if you prefer this):
-- ALTER TABLE notifications DROP COLUMN title;
-- ALTER TABLE notifications DROP COLUMN type;
