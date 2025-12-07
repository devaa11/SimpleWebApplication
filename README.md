# 🌱 Spring Boot REST API – Learning Project

This is my **first Spring Boot project**, where I learned how to build REST APIs using all major **HTTP methods**:

* **GET**
* **POST**
* **PUT**
* **DELETE**

The project is a simple **Product Management API** that performs CRUD operations using a `ProductService`.

---

## 🚀 What I Learned

* How to create a Spring Boot project
* How to create REST controllers using `@RestController`
* How to map URLs using `@GetMapping`, `@PostMapping`, `@PutMapping`, and `@DeleteMapping`
* How to send and receive JSON data using `@RequestBody`
* How to extract path parameters with `@PathVariable`
* Basic service layer usage with dependency injection (`@Autowired`)

---

## 📦 Project Structure

```
src/main/java/com/devthenext/SimpleWebApplication
│
├── controller
│   └── ProductController.java
│
├── models
│   └── Product.java
│
└── service
    └── ProductService.java
```

---

## 🛠 API Endpoints

### ✔ GET – Fetch all products

**URL:** `/products`
**Method:** `GET`
**Description:** Returns a list of all products.

---

### ✔ GET – Fetch product by ID

**URL:** `/products/{prodId}`
**Method:** `GET`
**Description:** Returns a single product by its `prodId`.

---

### ✔ POST – Add a new product

**URL:** `/add/product`
**Method:** `POST`
**Body Example:**

```json
{
  "prodId": 101,
  "prodName": "iPhone",
  "price": 70000
}
```

---

### ✔ PUT – Update an existing product

**URL:** `/update/product`
**Method:** `PUT`
**Body Example:**

```json
{
  "prodId": 101,
  "prodName": "iPhone 15",
  "price": 75000
}
```

---

### ✔ DELETE – Delete a product by ID

**URL:** `/delete/product/{prodId}`
**Method:** `DELETE`
**Description:** Removes the product with the given ID.

---

## ▶ Running the Project

1. Open the project in **IntelliJ IDEA** or any Java IDE.
2. Make sure **JDK 17** is installed.
3. Run the Spring Boot application using:

```
mvn spring-boot:run
```

or
Run the main class from your IDE.

---

## 📚 Summary

This project helped me understand the fundamentals of building REST APIs using Spring Boot.
It includes complete CRUD operations with a clean controller structure.

---

🎉 **This is just the beginning of my Spring Boot journey!**
