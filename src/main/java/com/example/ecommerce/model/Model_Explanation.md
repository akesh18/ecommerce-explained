## Overview

**`model` folder ka kaam** aapke application ke **data ka structure (blueprint)** define karna hota hai.

Spring Boot (JPA/Hibernate) ke saath kaam karte waqt, `model` folder ki har ek class MySQL database ki ek **table** ban jaati hai, aur us class ke fields us table ke **columns** ban jaate hain. Jab bhi koi data database se aata hai ya jaata hai, ya API par JSON ke form mein transfer hota hai, toh woh inhi model classes ke objects ke through hota hai.

**Is folder ki chaaron files yeh kaam kar rahi hain:**

**`User.java` (`users` table):** Store mein register karne wale customers ka data store karta hai — jaise id, name, email (unique), password, aur address. Isse login, registration, aur har user ke cart/orders ko identify kiya jaata hai.

**`Product.java` (`products` table):** Store par bikne wale items ki details rakhta hai — jaise id, name, category, price, stock, imageUrl, aur description. Product listing, search, aur admin panel se add/update/delete sab isi par chalta hai.

**`CartItem.java` (`cart_items` table):** Yeh batata hai ki **kis user ke cart mein kaunsa product aur kitni quantity** mein hai. Ismein User aur Product dono ke saath `@ManyToOne` relationship hota hai (user_id aur product_id foreign keys ke through) plus quantity.

**`Order.java` (`orders` table):** Jab user cart se checkout karke order place karta hai, toh uski summary yahan save hoti hai — jaise id, user (kisne order kiya), totalAmount, status (e.g., PLACED), aur orderDate.

**Short mein:** `User` aur `Product` aapka main data hain, `CartItem` temporary selection ko track karta hai, aur `Order` final purchase record ko save karta hai.
