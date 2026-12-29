**repository folder** aapke application ki **Data Access Layer (DAL)** hai. Is folder ki files ka ek hi kaam hai: **MySQL database ke saath baat karna** (data save, fetch, update aur delete karna).

### 1. Sabse Important Concept: Yeh `class` nahi, `interface` hain!

Notice karein ki chaaron files mein `public interface ... extends JpaRepository<Entity, Long>` likha hai — kahin bhi `class` ya SQL query nahi likhi hai.

* **Runtime Implementation:** Spring Data JPA application start hote waqt in interfaces ki *implementation class (Proxy object) khud memory mein bana leta hai* aur Hibernate ke through SQL queries chalata hai.

* **`JpaRepository<Entity, Long>`:**
* Pehla type (`Entity`): Kis table/model class par kaam hoga (jaise "User", "Product", "Order", "CartItem").
* Doosra type ("Long"): Us entity ki Primary Key (id) ka data type.

* **Built-in CRUD Methods (Free mein milte hain):** `extends JpaRepository` likhne se hi `save()`, `findById()`, `findAll()`, aur `deleteById()` bina code likhe ready mil jaate hain.

**Ek-Line Architecture Flow:**
`Controller` (Request/Response) → `Service` (Business Logic) → **`Repository`** (SQL / Database) → MySQL
