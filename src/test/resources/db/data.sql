INSERT INTO account (number, name)
VALUES ('123456789', 'Keith and Keri Donald');

INSERT INTO account_credit_card (account_id, number)
SELECT ID, '1234123412341234'
FROM account
WHERE NUMBER = '123456789';

INSERT INTO account_beneficiary (account_id, name, allocation_percentage, savings)
SELECT ID, 'Annabelle', 0.50, 0.00
FROM account
WHERE NUMBER = '123456789';

INSERT INTO account_beneficiary (account_id, name, allocation_percentage, savings)
SELECT ID, 'Corgan', 0.50, 0.00
FROM account
WHERE NUMBER = '123456789';

INSERT INTO restaurant (merchant_number, name, benefit_percentage)
VALUES ('1234567890', 'AppleBees', 0.08);
