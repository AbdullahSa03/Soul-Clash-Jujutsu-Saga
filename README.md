# 🎮 Soul Clash - Jujutsu Saga  
*A Sensor-Interactive Text-Based RPG inspired by Jujutsu Kaisen*

### **American University of Sharjah**  
**COE 312 – Software Design for Engineering**  
**Spring 2024**

## 👥 Team Members
| Name | ID |
|------|------|
| Mohamad Chehab | b00090578 |
| Abdullah Salmeh | b00093434 |
| Mustafa Alani | b00093659 |
| Abdulaziz Alotaibi | b00091606 |

Submitted to: **Dr. Omar Arif & Ali Reza**  
Submitted on: **7 / 05 / 2024**

---

# 📺 Demo Video
Watch the full gameplay demo here:  
👉 **https://www.youtube.com/watch?v=oJv3xrcb3ZI**

---

# 📘 Overview

**Soul Clash – Jujutsu Saga** is a **sensor-based, text-driven RPG** that immerses the player in the world of *Jujutsu Kaisen*.  
Play as Sorcerers or Curses, collect objects, battle powerful enemies, and explore multiple scenes — each powered by **real smartphone sensors**.

Players switch between multiple characters, interact with objects, and progress through three main scenes involving athletic challenges, exploration, and tactical combat.

The game uses:
- **Accelerometer** for discus throwing  
- **Light Sensor** for picking up objects  
- **Gravity Sensor** for battle actions  
- **TCP socket communication**  
- **Multi-threading**  
- **Multiple design patterns** (Observer, Singleton, Template, Strategy, State, Command)

This creates an engaging, highly interactive text-RPG experience.

---

# 🎯 Game Objective
Collect powerful cursed items, strengthen your characters, and ultimately defeat **Sukuna**, the King of Curses.

---

# 🗺️ Game Scenes

## **1. Discus Scene**
Compete as **Yuji**, **Megumi**, and **Panda** in a sensor-controlled discus throw challenge.  
- Swing phone using **Accelerometer**  
- Optionally spend extra energy to boost distance  
- Winner receives a **Cursed Finger**

---

## **2. School Scene**
A timed search mission across the Jujutsu High School map.  
- Play as **Yuji**
- Navigate using text commands + Command Pattern  
- Pick up items using **Light Sensor**  
- Megumi gives hints  
- Clock runs in background using **Clock Thread**

---

## **3. Arena Scene**
A strategic 1v1 battle: **Gojo vs Sukuna**  
- Attack = phone upright (gravity sensor → attack)  
- Defend = phone horizontal (gravity sensor → defend)  
- AI uses Strategy Pattern for attacks & defenses  
- Weapons & defensive tools chosen randomly  
- Sukuna regenerates energy every 10 seconds using a separate thread

---

# 🧩 Design Patterns Used

### ✔ **Observer + Singleton**
Used with:
- `TCPClient`  
- `Clock`  
- `Discus`  
- `SchoolScene`  
- `ArenaScene`

Characters react to sensor messages sent through TCP in real time.

---

### ✔ **Template Method**
Used for the **Discus Throw** sequence.  
Defines the flow:
1. getReady()  
2. enterField()  
3. useExtraEnergy() (hook)  
4. addDistance()  
5. throwDiscus()

---

### ✔ **Strategy Pattern**
Used in the Arena battle:
- `AttackStrategy`
- `DefendStrategy`

Characters choose random weapons or defensive items.

---

### ✔ **State Pattern**
Controls scene progression:
- `OpeningScene`
- `DiscusScene`
- `SchoolScene`
- `ArenaScene`
- `TransitionScene`

Player location on map determines which scene is activated.

---

### ✔ **Command Pattern**
Used for map movement:
- walk left / right / up / down  
- undo last movement  
- `MovementHandler` acts as the invoker  
- `Player` is the Singleton receiver  

---

# 📱 Sensors & Algorithms

### **Accelerometer — Discus Throw**
Detects backwards motion → forward swing → publishes “discus throw” event.

### **Light Sensor — Picking Up Objects**
High → low light drop triggers “pick up” event.

### **Gravity Sensor — Combat Actions**
- Y-axis > 9 → Attack  
- X-axis > 9 → Defend  

---

# 🧵 Multi-threading
The game uses **6 threads**:
1. Main Game Thread  
2. UI Input Thread  
3. TCP Sensor Thread  
4. Background Music Thread  
5. Clock Thread  
6. Arena Energy-Regeneration Thread  

All synchronized where necessary.
