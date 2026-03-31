# ecommerceMSA
E-Commerce Microservices Project Deliverables
1.	Microservices Writeup 
🧾 Overview
The E-commerce system is designed using microservices architecture, where each service is responsible for a specific business capability. This ensures scalability, maintainability, and independent deployment.

This project is designed using microservices architecture consisting of:
🔹 1. API Gateway
•	Acts as the single-entry point for all client requests 
•	Responsibilities: 
o	Request routing to appropriate services 
o	JWT authentication validation 
o	Role-based authorization (ADMIN / USER) 
•	Benefits: 
o	Centralized security 
o	Reduced client complexity

🔹 2. Auth Service
•	Handles user authentication and authorization 
•	Responsibilities: 
o	User registration 
o	Login validation 
o	JWT token generation 
•	Stores: 
o	User credentials 
o	Roles (ADMIN, USER)
🔹 3. Service Discovery
Using Spring Cloud Netflix Eureka
•	Registers all microservices dynamically 
•	Enables services to communicate using service names instead of hardcoded URLs 
•	Helps in load balancing and scalability
🔹 4. Product Service
•	Manages product catalog operations 
•	Responsibilities: 
o	Add product (ADMIN only) 
o	Update/Delete product (ADMIN only) 
o	Fetch product list (USER & ADMIN)
🔹 5. Product Details Service
•	Provides detailed information of products 
•	Responsibilities: 
o	Product specifications (size, variants, etc.) 
o	Pricing details 
o	Extended attributes
🔹 6. Cart Service
•	Handles shopping cart operations 
•	Responsibilities: 
o	Add product to cart 
o	Remove product from cart 
o	Update quantity 
o	View cart
🔹 7. Order Service
•	Manages order processing 
•	Responsibilities: 
o	Checkout process 
o	Generate unique Order ID 
o	Store order details
🔹 7. Order Service
•	Manages order processing 
•	Responsibilities: 
o	Checkout process 
o	Generate unique Order ID 
o	Store order details
🔹 8. Notification Service
•	Handles user notifications 
•	Responsibilities: 
o	Send order confirmation 
o	Notify order status updates
Why This Design is Good
•	 Loose coupling (services independent) 
•	Scalable (scale only required services) 
•	Fault isolation (failure in one service doesn’t crash system) 
•	Real-world architecture (used by companies like Amazon)
“The system follows a Domain-Driven Design (DDD) approach where each microservice represents a bounded context such as authentication, product management, and order processing.”

2.	High Level Design


 


The API Gateway validates JWT tokens and routes requests to respective services.
3. CI/CD Pipeline
Flow:
Developer → GitHub → CI Tool → Build → Docker Image → Deployment

Tools used: Maven, Docker, Jenkins/GitHub Actions.
4. API Collection 
https://warped-crater-933675.postman.co/workspace/My-Workspace~47ff5874-9b47-41f8-8d9c-625a0878abfb/collection/4078796-1b6e155c-3be6-4820-a0ff-b8baa798d9c6?action=share&source=copy-link&creator=4078796
Includes:
- POST /auth/login
- POST /auth/register
- GET /products
- POST /products (Admin only)
- PUT /products/id} POST /products (Admin only)
- PUT /products/id}
- POST /cart/id
- POST /orders/checkout
5. Dockerization
Each service is containerized using Docker with a standard Dockerfile.
6. Communication Patterns
Synchronous: REST APIs via Gateway.
Asynchronous: Event-driven (optional using Kafka).
7. Screenshots
Include:
- Login success
 
- JWT token
- Product fetch
 

- Admin access control
User can’t add products
 

-Add to cart 
 


-checkout 
 
- Eureka dashboard
 



-Kafka running
 

-Notification Served
 
-Zipkin instance running for tracking 
 

- Docker containers running
 
 

