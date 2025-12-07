⭐ README.md for E-Commerce Platform
🛒 E-Commerce Platform

A full-stack e-commerce application built using Spring Boot, Spring Data JPA, and React (Vite).

This project demonstrates:

✔ Product management
✔ Order placement
✔ Inventory updates
✔ Searching and filtering
✔ CRUD operations
✔ DTO-based clean architecture
✔ Entity relationships (Order ↔ OrderItem ↔ Product)

📌 Project Structure
E-Commerce-Platform/
│
├── EcommerceBackEnd/          # Spring Boot Backend
├── Advanced Order Frontend/   # React + Vite Frontend
└── images/                    # Screenshots (optional)

🚀 Tech Stack
Backend

Java 17+

Spring Boot

Spring Data JPA (Hibernate)

MySQL / H2 (Your choice)

Lombok

REST API

Maven

Frontend

React (Vite)

Axios

Bootstrap

React Router

📦 Backend Features
✔ Product Module

Add product

Update product

Delete product

Search by keyword

Fetch all products

Fetch product images

✔ Order Module

Place an order

Reduce product stock automatically

Generate unique order ID

Save order with multiple items

Fetch all orders

✔ DTO Layer

Clean separation between:

Entities (database)

DTOs (API request/response)

✔ Entity Relationships

Order 1 — N OrderItem

Product 1 — N OrderItem

🧱 Backend Architecture
Controller → Service → Repository → Entity → Database
                      ↑
                   DTO Layer

DTOs Used:

OrderRequest

OrderItemRequest

OrderResponse

OrderItemResponse

Entities:

Product

Order

OrderItem

📝 Order Processing Flow
1️⃣ Frontend sends an OrderRequest
{
  "customerName": "John",
  "email": "john@gmail.com",
  "items": [
    { "productId": 1, "quantity": 2 },
    { "productId": 3, "quantity": 1 }
  ]
}

2️⃣ Backend performs:

Generates orderId (UUID)

Fetches each product

Reduces stock

Creates Order entity

Creates OrderItem for each product

Saves automatically using CascadeType.ALL

3️⃣ Backend returns OrderResponse
{
  "orderId": "ORD56A91F21",
  "customerName": "John",
  "email": "john@gmail.com",
  "status": "PLACED",
  "orderDate": "2025-12-06",
  "items": [
    { "productName": "Laptop", "quantity": 2, "totalPrice": 120000 },
    { "productName": "Mouse", "quantity": 1, "totalPrice": 1500 }
  ]
}

📚 API Endpoints
Product APIs
Method	Endpoint	Description
GET	/api/products	Get all products
GET	/api/product/{id}	Get product by ID
POST	/api/product	Add product
PUT	/api/product/{id}	Update product
DELETE	/api/product/{id}	Delete product
GET	/api/products/search?keyword=	Search product
Order APIs
Method	Endpoint	Description
POST	/api/order	Place new order
GET	/api/orders	Get all orders
▶️ How to Run the Backend
1️⃣ Navigate to backend folder:
cd EcommerceBackEnd

2️⃣ Start Spring Boot:
mvn spring-boot:run


Backend runs at:

http://localhost:8080

💻 How to Run the Frontend
1️⃣ Navigate to frontend folder:
cd "Advanced Order Frontend"

2️⃣ Install dependencies:
npm install

3️⃣ Run:
npm run dev


Frontend runs at:

http://localhost:5173
