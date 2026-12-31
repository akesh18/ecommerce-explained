Swagger UI ko use karna bahut simple hai — ismein aapko Postman ki tarah URLs ya headers manually type nahi karne padte.

Apna Spring Boot app start karne ke baad, browser mein 
http://localhost:8080/swagger-ui/index.html 
kholein aur yeh steps follow karein:

### 1. Endpoints aur Color Codes Samjhein

Page khulte hi aapko apne saare controllers (jaise `user-controller`, `product-controller`, `cart-controller`, `order-controller`) ek list mein dikhenge. Har endpoint ka HTTP method color-coded hota hai:

* **Blue (`GET`):** Data fetch karne ke liye (e.g., saare products dekhna).

* **Green (`POST`):** Naya data create karne ke liye (e.g., user register, product add, order place).

* **Orange (`PUT`):** Existing data update karne ke liye.

* **Red (`DELETE`):** Data delete karne ke liye.

### 2. Koi Bhi API Test Karne Ke 4 Steps

1. **Endpoint Expand karein:** Jis API ko test karna ho, us par click karein.

2. **"Try it out" dabayein:** Right side mein `Try it out` button hoga — us par click karte hi input fields / JSON box editable ho jayenge.

3. **Data bharein:**
* Agar `GET`/`DELETE` hai (jaise `id`), toh parameter box mein value daalein (e.g., `1`).

* Agar `POST`/`PUT` hai, toh **Request body** mein pehle se bana sample JSON edit karein.

4. **"Execute" par click karein:** Blue color ka `Execute` button dabayein.

### 3. Output (Response) Check Karein

`Execute` dabane ke turant baad thoda neeche scroll karein — **Server response** section mein aapko do main cheezein dikhengi:

* **Code:** HTTP status code (`200` / `201` = Success, `400` = Validation error, `404` = Data/URL nahi mila, `500` = Server/code error).

* **Response body:** Server se wapas aaya hua actual JSON data (e.g., saved user/product ki generated `id`).

### 4. Aapke E-commerce Project Ke Liye Best Test Order

Flow test karne ke liye is sequence mein APIs chalayein:

1. **`POST` (User Register)** → Response se mili `userId` (jaise `1`) note karein.

2. **`POST` (Add Product)** → Response se mili `productId` note karein (ya `GET` se existing products ki ID dekh lein).

3. **`POST` (Add to Cart)** → `userId`, `productId` aur `quantity` daalkar execute karein.

4. **`POST` (Place Order)** → Usi `userId` se order place karein, aur phir **`GET` (Order History)** se confirm karein ki order save ho gaya.

*(Tip: Aapko agar page par `Schemas` section dikhe, toh neeche scroll karke apne Entity models jaise `User`, `Product`, `Order` ke saare field names aur data types bhi dekh sakte hain.)*