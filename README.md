Rewards API Assignment

Technology:
- Java 8
- Spring Boot 2.7
- Oracle DB
- Spring Data JPA
- Swagger
- JUnit 5
- Mockito

Run:

mvn clean install

mvn spring-boot:run

API:

GET /api/rewards/{customerId}

Reward Logic:

Amount <= 50 => 0 points

50-100 => 1 point per dollar

Above 100 => 2 points per dollar over 100
             + 50 points for previous slab