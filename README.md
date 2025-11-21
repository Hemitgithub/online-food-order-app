# Foodify – Online Food Ordering App 🍕🍔

Foodify is a full-stack online food ordering application where users can:

- Register and log in
- Browse food items from a menu
- Add items to cart and update quantities
- Place an order
- Store orders in a MySQL database

---

## 🧰 Tech Stack

### Frontend
- HTML5
- CSS3
- JavaScript (Fetch API)
- Responsive, Zomato-style UI

### Backend
- Java
- Spring Boot
- Spring Web (REST APIs)
- Spring Data JPA

### Database
- MySQL

---

## 📂 Project Structure

```text
online-food-order-app/
├── Backend/        # Spring Boot project
│   ├── src/main/java/com/foodapp/
│   │   ├── OnlineFoodOrderAppApplication.java
│   │   ├── controller/
│   │   │   ├── FoodController.java    # /api/menu
│   │   │   ├── OrderController.java   # /api/order
│   │   │   └── AuthController.java    # /api/auth/register, /api/auth/login
│   │   ├── model/
│   │   │   ├── FoodItem.java
│   │   │   ├── OrderEntity.java
│   │   │   └── User.java
│   │   └── repository/
│   │       ├── FoodRepo.java
│   │       ├── OrderRepo.java
│   │       └── UserRepo.java
│   └── src/main/resources/application.properties
│
└── Frontend/       # HTML/CSS/JS
    ├── login.html
    ├── register.html
    └── index.html  # main app (menu + cart)
