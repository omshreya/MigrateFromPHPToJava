-- ============================================================================
-- Sample Data for Stock Database
-- Insert MRF company and sample stock data
-- ============================================================================

-- Insert MRF Company
INSERT INTO companies (name, symbol, industry, exchange, founded_year, headquarters, website)
VALUES (
    'MRF Ltd',
    'MRF',
    'Tyres and Rubber',
    'NSE',
    1946,
    'Chennai, India',
    'https://www.mrftyres.com'
) ON CONFLICT (symbol) DO NOTHING;

-- Insert Stock Data for 2024
INSERT INTO stocks (month_name, open, high, low, close, volume, company_id)
SELECT 'Jan-2024', 10000, 1000, 10000, 10000, 10000, companies.id FROM companies WHERE symbol = 'MRF'
ON CONFLICT (month_name) DO NOTHING;

INSERT INTO stocks (month_name, open, high, low, close, volume, company_id)
SELECT 'Feb-2024', 133500, 138000, 132500, 137200, 1100, companies.id FROM companies WHERE symbol = 'MRF'
ON CONFLICT (month_name) DO NOTHING;

INSERT INTO stocks (month_name, open, high, low, close, volume, company_id)
SELECT 'Mar-2024', 137200, 139500, 136000, 138000, 1500, companies.id FROM companies WHERE symbol = 'MRF'
ON CONFLICT (month_name) DO NOTHING;

INSERT INTO stocks (month_name, open, high, low, close, volume, company_id)
SELECT 'Apr-2024', 138000, 141000, 137000, 140200, 1250, companies.id FROM companies WHERE symbol = 'MRF'
ON CONFLICT (month_name) DO NOTHING;

INSERT INTO stocks (month_name, open, high, low, close, volume, company_id)
SELECT 'May-2024', 140200, 142800, 139500, 141900, 1180, companies.id FROM companies WHERE symbol = 'MRF'
ON CONFLICT (month_name) DO NOTHING;

INSERT INTO stocks (month_name, open, high, low, close, volume, company_id)
SELECT 'Jun-2024', 141900, 145000, 141200, 143800, 1300, companies.id FROM companies WHERE symbol = 'MRF'
ON CONFLICT (month_name) DO NOTHING;

INSERT INTO stocks (month_name, open, high, low, close, volume, company_id)
SELECT 'Jul-2024', 143800, 147000, 142900, 146500, 1600, companies.id FROM companies WHERE symbol = 'MRF'
ON CONFLICT (month_name) DO NOTHING;

INSERT INTO stocks (month_name, open, high, low, close, volume, company_id)
SELECT 'Aug-2024', 146500, 150000, 145000, 148800, 1750, companies.id FROM companies WHERE symbol = 'MRF'
ON CONFLICT (month_name) DO NOTHING;

INSERT INTO stocks (month_name, open, high, low, close, volume, company_id)
SELECT 'Sep-2024', 148800, 151200, 147500, 149900, 1400, companies.id FROM companies WHERE symbol = 'MRF'
ON CONFLICT (month_name) DO NOTHING;

INSERT INTO stocks (month_name, open, high, low, close, volume, company_id)
SELECT 'Oct-2024', 149900, 153500, 149000, 152700, 1500, companies.id FROM companies WHERE symbol = 'MRF'
ON CONFLICT (month_name) DO NOTHING;

INSERT INTO stocks (month_name, open, high, low, close, volume, company_id)
SELECT 'Nov-2024', 152700, 156000, 152000, 155200, 1650, companies.id FROM companies WHERE symbol = 'MRF'
ON CONFLICT (month_name) DO NOTHING;

INSERT INTO stocks (month_name, open, high, low, close, volume, company_id)
SELECT 'Dec-2024', 155200, 158000, 154000, 157400, 1780, companies.id FROM companies WHERE symbol = 'MRF'
ON CONFLICT (month_name) DO NOTHING;
