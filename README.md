# 🌌 StellarX

**StellarX** is a Java-based space mission planning system that integrates multiple scientific and operational modules.  
The goal is to assist scientists and researchers in planning interplanetary missions by providing tools for planetary calculations, satellite visualization, weather forecasting, mission management, and fuel efficiency analysis — **all implemented purely in Java without external ML APIs**.

---

## ✨ Features & Modules

### 🔭 1. Planetary Positions
- Store planetary data (e.g., distances, orbital positions) in **MySQL database**.  
- Calculate **real-time positions** of planets with respect to Earth using formulas like the **Haversine formula**.  
- Retrieve planet–Earth distances for a given date.  
- Helps scientists design mission trajectories more effectively.

### 🛰 2. Satellite Visualizer
- Interactive **2D globe view** of Earth.  
- Real-time plotting of satellites to avoid collisions or interference.  
- Supports visualization of satellites’ positions across different parts of the world.

### 🌦 3. Weather Forecasting (Approximate, Java-based)
- Forecast approximate weather conditions for a given launch date.  
- Provides buffer planning for launches (e.g., predicting unfavorable weather).  
- Implemented with formulas and logic in Java (no APIs/ML frameworks).

### 📜 4. Mission Logs
- Add, edit, and delete mission details.  
- Maintain a log of all missions with essential metadata.  
- Search and display mission history for reference.

### 🏢 5. Department Info
- Database table for employee/department details in **MySQL**.  
- Uses `dept_id` as primary key to retrieve and display employee data.  

### 👤 6. User Profile
- Scientists can view and update their personal details stored in the system.  
- Ensures up-to-date and personalized user experience.

### ⛽ 7. Fuel Efficiency Calculator
- Calculate fuel required for missions between planets or satellites.  
- Compute average distance from Sun for a given trip.  
- Estimate available **solar energy** and subtract from total fuel needs.  
- Provide final fuel requirements for the mission.

---

## 🗂 Project Structure
StellarX/
├── src/ # Java source code for all modules
├── lib/ # External libraries (e.g., jdatepicker, JSON)
├── StellarX_SQL_Database_Codes.sql # Database schema & queries
├── .gitignore
├── StellarX.iml # IntelliJ project file


---

## 🛠 Tech Stack

- **Language**: Java  
- **Database**: MySQL  
- **Visualization**: Java-based 2D rendering (for satellites and planetary views)  
- **Libraries**:
  - `jdatepicker-1.3.4.jar` — Date handling UI  
  - `json-20230227.jar` — JSON parsing and serialization  

---

## 🚀 Setup & Installation

1. **Clone the Repository**
   ```bash
   git clone https://github.com/Riddhi256/StellarX.git
   cd StellarX

└── README.md
