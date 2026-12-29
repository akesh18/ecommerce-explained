## Controller folder purpose 

**`controller` folder ka main kaam** aapke backend ka **receptionist / waiter** banna hai — yeh frontend (ya Postman) se aane wali HTTP requests (`GET`, `POST`, `PUT`, `DELETE`) ko receive karta hai, unka data nikaal kar `service` layer ko deta hai, aur kaam hone ke baad JSON response wapas bhejta hai.

Controller khud koi business logic ya database query nahi likhta — woh sirf **URL endpoints define karta hai** aur request ko sahi Service method tak pahunchata hai.

Aapke e-commerce project mein iske andar ki chaaron files yeh kaam karti hain:

- **`UserController.java` (`/api/users`):** Users aur authentication se judi requests handle karta hai — jaise register karna, login/logout, admin login, saare users dekhna, profile update, aur user delete karna.

- **`ProductController.java` (`/api/products`):** Store ke items ki APIs sambhalta hai — jaise saare products list karna, kisi ek product ki details dena, search/filter karna, aur admin dwara naya product add, update, ya delete karna.

- **`CartController.java` (`/api/cart`):** Shopping cart ke actions handle karta hai — jaise cart mein item add karna, kisi user ka cart dikhana, item ki quantity badhana/ghatana, aur item remove karna.

- **`OrderController.java` (`/api/orders`):** Checkout aur order history handle karta hai — jaise cart se naya order place karna, kisi user ke past orders dikhana, aur admin ke liye saare orders dekhna ya order status update karna.

**Short mein:** `controller` folder aapke poore app ki *URL directory* hai — jo batata hai ki frontend kis URL par kaunsa kaam karwa sakta hai.

## Endpoints description and working

**Endpoint** woh exact **virtual URL (address)** hota hai jahan frontend (ya Postman) koi specific kaam karwane ke liye backend ko request bhejta hai.

Ek **restaurant analogy** se samjhein:

* Agar aapka backend server (`localhost:8080`) ek restaurant hai, toh **endpoints** uske alag-alag counters hain:
- **Order Counter** → `POST /api/orders`
- **Menu Counter** → `GET /api/products`
- **Registration Desk** → `POST /api/users/register`

Spring Boot mein har endpoint ek **HTTP Method** + **URL path** ka combination hota hai, jo `Controller` ke kisi ek Java method se juda hota hai:

- `GET /api/users` → Saare users ki list laata hai (`getAllUsers()`)
- `GET /api/users/5` → ID 5 wala user laata hai (`getUserById()`)
- `POST /api/users/register` → Naya user database mein save karta hai (`register()`)
- `PUT /api/users/5` → ID 5 wale user ko update karta hai (`updateUser()`)
- `DELETE /api/users/5` → ID 5 wale user ko delete karta hai (`deleteUser()`)

**Short mein:** Endpoint aapke backend ka ek specific darwaza hai — alag-alag kaam ke liye alag-alag URL!

**Endpoint file ka path nahi hota hai**

`/api/users/register` koi file ya folder nahi hai — yeh sirf ek **virtual URL (address)** hai joh Spring Boot ne memory mein banaya hai.

Yeh kaam aapke **`UserController.java`** ke andar in do lines se hota hai:

```java
@RestController
@RequestMapping("/api/users")   // <-- 1. Pehla hissa (base path)
public class UserController {

    @PostMapping("/register")   // <-- 2. Doosra hissa (method path)
    public ResponseEntity<User> register(@Valid @RequestBody User user) {
        return ResponseEntity.ok(userService.registerUser(user));
    }
}
```

### Spring Boot isse kaise map karta hai?

1. Class ke upar `@RequestMapping("/api/users")` aur method ke upar `@PostMapping("/register")` ko jod kar Spring Boot khud ek route bana leta hai: `POST /api/users/register`.

2. Jab frontend `fetch("/api/users/register", { method: "POST", ... })` call karta hai, toh Spring Boot aapke project mein koi `api/users/register` naam ki file nahi dhoondhta — woh seedha check karta hai ki **kaunse Controller method par yeh URL aur HTTP method likha hai**.

3. Usse `UserController.java` ka `register()` method milta hai aur woh us code ko chala deta hai.

**Simple comparison:**

* Purane static websites mein URL = file ka path (`localhost:8080/register.html`).
* Spring Boot REST APIs mein URL = Controller ke kisi **Java method ka address** (`localhost:8080/api/users/register` → `UserController.register()`).

## Terms meaning used in it

### JSON (JavaScript Object Notation) 
data store aur transfer karne ka ek lightweight, readable format hai. Yeh *key-value pairs*
(jaise `{"name": "Rahul", "id": 1}`) mein data likhta hai, jisse frontend aur backend (Spring Boot) aasani se aapas mein data exchange kar sakte hain.

### @GetMapping, @PostMapping, @PutMapping, @DeleteMapping

Yeh chaaron HTTP methods ko Java methods se jodte hain:

* **`@GetMapping` (Data padhna / Read):**
* **Kya karta hai:** Database se data fetch karke frontend ko dene ke liye.
* **Example:** `@GetMapping("/{id}")` → `GET /api/users/5` (User 5 ki details lao).


* **`@PostMapping` (Naya data banana / Create):**
* **Kya karta hai:** Frontend se naya data lekar database mein save karne ke liye.
* **Example:** `@PostMapping("/register")` → `POST /api/users/register` (Naya user banao).


* **`@PutMapping` (Purana data update karna / Update):**
* **Kya karta hai:** Database mein pehle se maujood data ko modify/replace karne ke liye.
* **Example:** `@PutMapping("/{id}")` → `PUT /api/users/5` (User 5 ka naam ya address update karo).

* **`@DeleteMapping` (Data hatana / Delete):**
* **Kya karta hai:** Database se kisi record ko delete karne ke liye.
* **Example:** `@DeleteMapping("/{id}")` → `DELETE /api/users/5` (User 5 ko delete karo).

### @RequestBody and @PathVariable

Jab frontend request bhejta hai, toh data do jagah se aa sakta hai — **URL ke andar se** ya **Request Body (JSON) ke andar se**:

**`@RequestBody` (JSON Body se data uthana):**

**Kya karta hai:** HTTP request ki *body* mein jo JSON data aata hai (mostly `POST` aur `PUT` mein), usse automatic Java object mein convert kar deta hai (Jackson ki help se).

**Example:**

```java
public ResponseEntity<User> register(@RequestBody User user)
```

Frontend se `{"name": "Akesh", "email": "..."}` aaya, toh `@RequestBody` usse sidha `User` object mein bhar dega.

**`@PathVariable` (URL ke andar se value uthana):**

**Kya karta hai:** URL path ke variable hisse (`{id}`) ko nikaal kar Java variable mein daal deta hai.

**Example:**
```java
@GetMapping("/{id}")
public User getUserById(@PathVariable Long id)
```

Agar URL `/api/users/5` hai, toh `@PathVariable` us `5` ko nikaal kar `Long id` mein daal dega.

### Ek-Line Summary

**`@GetMapping` / `@PostMapping` / `@PutMapping` / `@DeleteMapping`** → Kya kaam karna hai? (Read / Create / Update / Delete)

**`@PathVariable`** → URL se value lo (`/api/users/5`)
 
**`@RequestBody`** → Hidden JSON body se object lo (`{"name": "..."}`)


