-- Add application_link column to scholarships table
ALTER TABLE scholarships 
ADD COLUMN IF NOT EXISTS application_link VARCHAR(500);

-- Update existing records with default value
UPDATE scholarships 
SET application_link = 'https://www.scholarships.gov.in' 
WHERE application_link IS NULL;
