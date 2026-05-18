# 🚧 Namma-Raste Reporter

Namma-Raste Reporter is an Android application that enables citizens to report public infrastructure issues such as potholes, broken streetlights, damaged roads, overflowing drains, and garbage accumulation.

The app allows users to capture a photo, automatically fetch their current GPS location, add a short description and severity level, and submit the report to Firebase Firestore. Users can also track submitted complaints and view their current status.

> **"Namma Raste"** means **"Our Road"** in Kannada.

---

## 📱 Features

- 📷 Capture issue photos using **CameraX**.
- 📍 Automatically fetch current GPS location using **Fused Location Provider**.
- 📝 Add issue description, category, and severity.
- ☁️ Store reports in **Firebase Firestore**.
- 🆔 Generate unique ticket IDs for each complaint.
- 📋 View all submitted reports in a RecyclerView.
- 🔄 Track complaint status: `Submitted`, `In Progress`, `Resolved`.
- 🔐 User authentication with Firebase Auth.
- 🛠️ Admin dashboard to update complaint status.

---

## 🛠️ Tech Stack

| Technology | Purpose |
|----------|----------|
| Kotlin | Android application logic |
| XML | User interface layouts |
| CameraX | Image capture |
| Fused Location Provider | GPS location |
| Firebase Authentication | Login and registration |
| Firebase Firestore | Cloud database |
| RecyclerView | Report list display |
| Material Design | UI components |

---

## 📂 Project Structure

```text
Namma-Raste-Reporter/
├── app/
│   ├── src/main/java/com/nammaraste/reporter/
│   │   ├── data/
│   │   │   ├── AuthService.kt
│   │   │   ├── FirebaseService.kt
│   │   │   └── LocalReportStore.kt
│   │   ├── model/
│   │   │   ├── Report.kt
│   │   │   └── UserProfile.kt
│   │   ├── ui/
│   │   │   ├── MainActivity.kt
│   │   │   ├── LoginActivity.kt
│   │   │   ├── RegisterActivity.kt
│   │   │   ├── CaptureActivity.kt
│   │   │   ├── StatusActivity.kt
│   │   │   ├── ReportDetailActivity.kt
│   │   │   └── AdminDashboardActivity.kt
│   │   └── adapter/
│   └── src/main/res/
├── docs/
│   └── Namma-Raste-Reporter-PRD.pdf
└── README.md
