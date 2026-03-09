#  Login Application (Android)

##  Project Overview

This is a simple **Android Login Application** built using **Java** and **Android Studio**.

The app allows a user to log in using a predefined **username and password**.  
If the credentials are correct, the user is redirected to the **Profile Page**.

To improve security, the application limits login attempts.  
After **3 incorrect attempts**, the login button becomes disabled.

---

##  Features

-  User login with username and password
-  Login attempt limit (3 tries)
-  Login button disabled after maximum attempts
-  Activity navigation using **Intent**
-  Simple and clean UI

---

##  Tech Stack

- Java  
- Android Studio  
- EditText  
- Button  
- TextView  
- Intent (Activity Navigation)

---

##  How It Works

1. User enters **username** and **password**.
2. App checks if credentials match:
   - **Username:** `Android`
   - **Password:** `cse1234`
3. If correct:
   - User is redirected to **ProfilePage Activity**.
4. If incorrect:
   - Remaining attempts decrease.
   - The remaining attempts are shown on screen.
5. After **3 failed attempts**, the **Login button is disabled**.

---

##  Project Structure


MainActivity.java
ProfilePage.java

res/
├── layout/
│ ├── activity_main.xml
│ └── activity_profile_page.xml
├── values/
│ ├── strings.xml
│ └── colors.xml


---

##  Learning Outcomes

This project helped me understand:

- User input handling using **EditText**
- Button click handling with **OnClickListener**
- Activity navigation using **Intent**
- Implementing simple **login validation**
- Limiting login attempts

---

##  Future Improvements

- Add **Toast messages** for wrong credentials
- Implement **Firebase Authentication**
- Add **password visibility toggle**
- Improve UI with **Material Design**

---

## Author

**Md. Motiur Rahman**  
Android Developer (Java)

---

⭐ If you like this project, consider giving it a star!
