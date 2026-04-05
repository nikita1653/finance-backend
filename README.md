# \# Finance Data Processing Backend

# \##  Overview

# This project is a backend system built using Spring Boot to manage financial records with role-based access and dashboard analytics.


# \##  Features
# 

# \* User registration API

# \* Financial records (income/expense) management

# \* Dashboard analytics (total income, expense, balance)

# \* REST APIs using Spring Boot

# \* H2 Database integration

# 

# \##  Tech Stack
# 

# \* Java

# \* Spring Boot

# \* Spring Data JPA

# \* H2 Database

# \* Spring Security (basic)

# 

# \##  APIs
# 

# \* POST /auth/register → Create user

# \* POST /records → Add financial record

# \* GET /records → View records

# \* GET /dashboard/summary → View analytics

# 

# \##  How to Run

# 1\. Open project in IntelliJ

# 2\. Run FinanceApplication.java

# 3\. Use Postman to test APIs

# 

# \##  Output Example
# 

# Dashboard API returns:

# {

# "income": 5000,

# "expense": 0,

# "balance": 5000

# }

# \##  Future Improvements
# 
# \* JWT Authentication

# \* Role-based authorization

# \* Pagination and filtering

# \* Frontend integration



