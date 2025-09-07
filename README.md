# 📘 Adaptive Learning Quiz System  

## 📖 Description  
The **Adaptive Learning Quiz System** is a simple Java web application built using **JDBC, Servlets, JSP, and MySQL**.  
It allows users to **register, log in, and take MCQ quizzes** hosted on a local server.  

What makes this system unique is its **adaptive behavior**:  
- After completing a quiz, the user’s **score determines the next quiz difficulty**.  
- The **current difficulty level** is displayed on the homepage.  
- Scores and progress are stored in the database for a **personalized quiz experience**.  

---

## 🎯 Adaptive Logic (Score vs Difficulty)  

| Score Range | Difficulty Change | Example Transition |
|-------------|------------------|-------------------|
| 80% - 100%  | ⬆️ Increase by 1 | 1 → 2, 2 → 3      |
| 51% - 79%   | ➡️ No change     | 1 → 1, 2 → 2      |
| 0% - 50%    | ⬇️ Decrease by 1 | 3 → 2, 2 → 1      |

✔ Example: If a user consistently scores around **60%**, their difficulty level will **stay the same** until they improve or decline.  

---

## ⚡ Features  
- 🔐 **User Authentication**: Secure registration and login.  
- 📝 **Quiz System**: MCQs fetched dynamically by difficulty level.  
- 🎚 **Adaptive Difficulty**: Question sets evolve with performance.  
- 📊 **Progress Tracking**: View difficulty level, last score, and stats.  
- 💾 **Database Integration**: MySQL stores users, questions, and results.  

---

## 🛠 Tech Stack  
- **Backend**: Java 21, JDBC, Servlets  
- **Frontend**: JSP (Java Server Pages)  
- **Server**: Apache Tomcat 9.0.104  
- **Database**: MySQL 8.x  
- **Libraries**: MySQL Connector (8.0.33)  

---

## Project Images
<img width="1018" height="619" alt="Image" src="https://github.com/user-attachments/assets/24847360-6928-4752-9988-1a883a3b8a7d" />
---
<img width="1117" height="754" alt="Image" src="https://github.com/user-attachments/assets/aa3c5f22-97af-438c-a816-c9550f6674c5" />
---
<img width="972" height="635" alt="Image" src="https://github.com/user-attachments/assets/0ea0ed13-351b-4451-b4c0-53a3f1d0d79d" />
---
<img width="1010" height="803" alt="Image" src="https://github.com/user-attachments/assets/4cb75f10-e2c6-4cf4-af6f-d48df69b62c2" />
---
<img width="933" height="576" alt="Image" src="https://github.com/user-attachments/assets/a2dfb283-1a73-4a5b-bec7-1fefdd0b1141" />
---
<img width="891" height="518" alt="Image" src="https://github.com/user-attachments/assets/516bba49-8fd7-44a4-a7ec-fcaea7db0324" />
