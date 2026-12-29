## Registering a new user

```java
@PostMapping("/register")
public ResponseEntity<User> register(@Valid @RequestBody User user) {   
    return ResponseEntity.ok(userService.registerUser(user));
}
```

Is 4-line code ka har hissa alag-alag kaam kar raha hai:

### Line 1: `@PostMapping("/register")`

* Yeh batata hai ki yeh method HTTP POST request accept karega.

* Class ke upar `@RequestMapping("/api/users")` laga hai, toh poora endpoint `POST /api/users/register` ban jaata hai.

### Line 2: `public ResponseEntity<User> register(@Valid @RequestBody User user)`

- `ResponseEntity<User>` (Return Type): Sirf "User" data return karne ke bajaye, yeh poora HTTP response return karta hai — jismein *HTTP Status Code* (jaise 200 OK, 400 Bad Request) + *Response Body* (User ka JSON) dono hote hain.

- `register(...)`: Method ka naam.

- `@RequestBody User user`: Frontend se aane wale JSON data ko automatically "User.java" ke Java object mein convert karke "user" variable mein daal deta hai (Jackson ki madad se).

- `@Valid`: Controller ke andar jaane se pehle "User.java" ke validation rules (@NotBlank, @Email) check karta hai. Agar koi field blank ya email galat hai, toh method chalega hi nahi aur Spring seedha "400 Bad Request" return kar dega.

### Line 3: `return ResponseEntity.ok(userService.registerUser(user));`

* `userService.registerUser(user)`: Validated "user" object ko Service layer ko bhejta hai (jahan duplicate email check hota hai aur user DB mein save hokar naye "id" ke saath wapas aata hai).

* `ResponseEntity.ok(...)`: Us saved "User" object ko "200 OK" HTTP status ke saath wrap karke frontend ko JSON ke roop mein wapas bhej deta hai.

**Short summary (step-by-step):**

1. Request aayi `POST /api/users/register` par.
2. `@RequestBody` ne JSON → `User` object banaya.
3. `@Valid` ne rules check kiye.
4. `userService.registerUser(user)` ne DB mein save kiya.
5. `ResponseEntity.ok(...)` ne `200 OK` + saved user JSON wapas bhej diya.

## User login

```java
    @PostMapping("/login")
    public ResponseEntity<User> login(@RequestBody Map<String, String> credentials) {
        String email = credentials.get("email");
        String password = credentials.get("password");
        return ResponseEntity.ok(userService.login(email, password));
    }
```

### Line 1: `@PostMapping("/login")`

* Yeh endpoint `POST /api/users/login` banata hai (kyunki class par `@RequestMapping("/api/users")` laga hai).

* Login mein `POST` isliye use karte hain taaki email aur password URL mein na dikhein, balki safe tareeke se request body mein jaayein.

### Line 2: `public ResponseEntity<User> login(@RequestBody Map<String, String> credentials)`

- `ResponseEntity<User>` (Return Type): Same meaning as in user registration. Sirf "User" data return karne ke bajaye, yeh poora HTTP response return karta hai — jismein *HTTP Status Code* (jaise 200 OK, 400 Bad Request) + *Response Body* (User ka JSON) dono hote hain.

- `@RequestBody Map<String, String> credentials`: Yahan `User` object ki jagah ek `Map` liya gaya hai (jo key-value pairs rakhta hai).

- **Kyun?** Kyunki login ke waqt frontend sirf 2 cheezein bhejta hai: `{"email": "...", "password": "..."}`. Agar yahan `@Valid @RequestBody User user` likhte, toh `name` missing hone ki wajah se validation fail ho jaati.

- Jackson is JSON ko seedha ek Java `Map` mein convert kar deta hai.

### Lines 3–4: Data nikaalna

```java
String email = credentials.get("email");
String password = credentials.get("password");
```

* Map se `"email"` aur `"password"` key ke against unki values nikaal kar normal `String` variables mein store karta hai.

### Line 5: `return ResponseEntity.ok(userService.login(email, password));`

* **`userService.login(email, password)`**: Email aur password ko `UserService` mein bhejta hai, jahan database se check hota hai ki aisa user hai ya nahi aur password match karta hai ya nahi.

* **`ResponseEntity.ok(...)`**: Agar login sahi hai, toh `200 OK` HTTP status ke saath us `User` ka poora data JSON bankar frontend ko wapas mil jaata hai.

**Short summary:**

1. Request aayi `POST /api/users/login` par with JSON `{"email": "...", "password": "..."}`.
2. `@RequestBody Map` ne use Java Map mein badla.
3. `credentials.get(...)` se email aur password nikale gaye.
4. `userService.login(...)` ne check kiya aur sahi hone par `200 OK` + user JSON return kar diya.

## Admin Login

```java
@PostMapping("/admin/login")
public ResponseEntity<Map<String, String>> adminLogin(@RequestBody Map<String, String> credentials) {
```

Is 2-line method signature ka har hissa yeh kaam kar raha hai:

### 1. `@PostMapping("/admin/login")`

* Yeh batata hai ki yeh method **HTTP `POST`** request accept karega.

* Class ke upar `@RequestMapping("/api/users")` laga hai, toh poora endpoint `POST /api/users/admin/login` ban jaata hai.

### 2. `ResponseEntity>` (Return Type)

* **`ResponseEntity`:** HTTP Status Code (jaise `200 OK` ya `401 Unauthorized`) + Response Body dono bhejta hai.

* **`Map<String, String>`:** Pehle wale "register" aur "login" mein "<User>" tha, kyunki wahan database ka "User" object wapas bhejna tha. Yahan admin database mein save nahi hai, isliye ek simple *key-value JSON* wapas bhej rahe hain (jaise {"username": "admin", "role": "ADMIN", "message": "Admin login successful"}).

### 3. `adminLogin(...)`

* Yeh method ka naam hai.

### 4. `@RequestBody Map<String, String> credentials` (Input Parameter)

* Frontend se jo JSON body aayegi (`{"username": "...", "password": "..."}`), `@RequestBody` aur Jackson usse automatically ek Java **`Map<String, String>`** mein convert karke `credentials` variable mein daal denge.

* Iske andar key bhi `String` hai (jaise `"username"`) aur value bhi `String` hai (jaise `"admin"`).

**Short summary:**

* **Aata kya hai (Input):** `Map<String, String>` (JSON se "username" aur "password").
* **Jaata kya hai (Output):** `ResponseEntity>` (HTTP status code + JSON message/role).

## Admin logout

```java
// Logout (simple stateless confirmation for basic UI)
@PostMapping("/logout")
public ResponseEntity<String> logout() {
    return ResponseEntity.ok("Logged out successfully");
}
```

### 1. `@PostMapping("/logout")`

* Yeh endpoint **`POST /api/users/logout`** banata hai (kyunki class ke upar `@RequestMapping("/api/users")` laga hai).
* `POST` isliye use hota hai kyunki logout ek **action** hai, na ki database se data padhna (`GET`).

### 2. `public ResponseEntity<String> logout()`

* **`ResponseEntity<String>` (Return Type):** Yahan HTTP response ke andar `<User>` ya `` nahi, balki ek simple **text message (`String`)** jaayega.

* **`logout()` (No parameters):** Iske brackets khaali hain kyunki backend ko frontend se kisi email, password, ya ID ki zaroorat nahi hai.

### 3. `return ResponseEntity.ok("Logged out successfully");`

* **`ResponseEntity.ok(...)`:** Yeh HTTP **`200 OK`** status code ke saath plain text message `"Logged out successfully"` frontend ko wapas bhej deta hai.



