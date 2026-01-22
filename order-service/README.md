STEP 4 - ORDER SERVICE

Port: 8081

Prerequisites:
- PostgreSQL running
- Database: orderdb
- Kafka running
- Topic: order-events

Run:
mvn spring-boot:run

POST Order:
POST http://localhost:8081/orders
{
  "product": "Laptop",
  "quantity": 2
}
