BEGIN
FOR c IN(
SELECT CustomerID, InterestRate
FROM Loans
)
LOOP
UPDATE Loans
SET InterestRate=InterestRate-1
WHERE CustomerID=c.CustomerID;
END LOOP;
COMMIT;
DBMS_OUTPUT.PUT_LINE('Interest Updated');
END;
/