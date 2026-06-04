Bank Account API – User Guide

dev mode 
1)mvn clean install
2)mvn spring-boot:run


Overview:
This API allows deposit, withdrawal, balance check, statement viewing, filtering, pagination.
Base URL:
http://localhost:8080

1. Deposit Money
POST /account/deposit?amount=1000
2. Withdraw Money
POST /account/withdraw?amount=200
3. Get Balance
GET /account/balance
4. Get Statement
GET /account/statement?page=0&size=5
5. Filter Statement
GET /account/statement?from=YYYY-MM-DD&to=YYYY-MM-DD
6. Link for swagger 
http://localhost:8080/swagger-ui.html

Notes:
- Use POST for deposit/withdraw
- Use GET for balance/statement
- 401 means auth issue
- 405 means wrong HTTP method
