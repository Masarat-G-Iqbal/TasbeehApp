# Tasbeeh App 📿

An Android application that acts as a digital Tasbeeh (prayer bead) counter, allowing Muslims to easily track their dhikr (remembrance of Allah) with a simple tap interface.

---

## 📖 About

Tasbeeh App is a clean and minimal dhikr counter built for Muslims who want a convenient digital alternative to traditional prayer beads. Users can increment or decrement their count with a tap, making it easy to keep track of common dhikr such as SubhanAllah, Alhamdulillah, and Allahu Akbar, or any other form of remembrance.

---

## ✨ Features

- ➕ Tap to increment the dhikr count
- ➖ Option to subtract from the count (in case of accidental taps)
- 🔢 Clear, large number display for easy reading
- 🔄 Reset counter to start fresh
- 📱 Simple, distraction-free interface
- ⚡ Lightweight and fast — no internet connection required

---

## 🛠️ Tech Stack

| Technology | Details |
|---|---|
| Language | Java |
| Platform | Android |
| Build System | Gradle |
| IDE | Android Studio |

---

## 🚀 Getting Started

### Prerequisites

- Android Studio (latest stable recommended)
- Android SDK
- Java Development Kit (JDK 8+)

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/Masarat-G-Iqbal/TasbeehApp.git
   ```

2. **Open in Android Studio**
   - Launch Android Studio
   - Select **File → Open**
   - Navigate to the cloned folder and open it

3. **Sync Gradle**
   - Wait for Gradle to sync automatically
   - If it doesn't, click **File → Sync Project with Gradle Files**

4. **Run the app**
   - Connect an Android device via USB (with Developer Options & USB Debugging enabled), or use an Android Virtual Device (AVD)
   - Click the **Run ▶** button or press `Shift + F10`

---

## 📂 Project Structure

```
TasbeehApp/
├── app/                    # Main application module
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/       # Java source files (MainActivity, counter logic)
│   │   │   ├── res/        # Layouts, drawables, strings
│   │   │   └── AndroidManifest.xml
│   └── build.gradle        # App-level Gradle config
├── gradle/                 # Gradle wrapper files
├── build.gradle            # Project-level Gradle config
├── settings.gradle
└── gradlew / gradlew.bat   # Gradle wrapper scripts
```

---

## 🎯 How to Use

1. Open the app
2. Tap the **+** button each time you complete a dhikr
3. If you tap by mistake, use the **−** button to go back
4. When you reach your target count, tap **Reset** to start again

Common dhikr targets:
- **33×** SubhanAllah (سبحان الله)
- **33×** Alhamdulillah (الحمد لله)
- **34×** Allahu Akbar (الله أكبر)

---

## 🤝 Contributing

Contributions are welcome! If you'd like to add features (such as vibration feedback, custom targets, or dhikr presets):

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/your-feature`)
3. Commit your changes (`git commit -m 'Add your feature'`)
4. Push to the branch (`git push origin feature/your-feature`)
5. Open a Pull Request

---

## 📄 Licence

This project is open source. Please check the repository for licence details or contact the author for usage permissions.

---

## 👤 Author

**Masarat G Iqbal**
- GitHub: [@Masarat-G-Iqbal](https://github.com/Masarat-G-Iqbal)
