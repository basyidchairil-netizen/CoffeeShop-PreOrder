# CoffeeShop PreOrder

**Course:** Mobile Application Development (Semester 20261)

A sleek, modern Java-based native Android application for pre-ordering specialty coffee drinks without waiting in line. Built with XML Views and Material Design 3 components.

---

## 👥 Team Members

| No. | Student Name | Student ID (NIM) | Role |
|---|---|---|---|
| 1. | [Student Name 1] | [Student ID 1] | Team Leader / Developer |
| 2. | [Student Name 2] | [Student ID 2] | UI/UX Designer / Developer |
| 3. | [Student Name 3] | [Student ID 3] | QA / Documentation |

---

## ✨ Application Features & Architecture

### 📱 1. Intent Navigation & 4 Screens
- **`MainActivity` (`activity_main.xml`)**: Modern café storefront featuring brand header bar, hero gradient banner card, and interactive signature drink menu cards. Passes `MENU_INDEX` extra to the order form via explicit `Intent`.
- **`OrderFormActivity` (`activity_order_form.xml`)**: Grouped card form with a sticky docked checkout footer for real-time total price calculation.
- **`OrderReceiptActivity` (`activity_order_receipt.xml`)**: Formatted digital queue ticket showing order confirmation details and queue number (`#ORDER_ID`).
- **`OrderHistoryActivity` (`activity_order_history.xml`)**: Displays stored orders from SQLite in a custom card list with interactive deletion confirmation dialogs.

### 📝 2. Mandatory Form UI Widgets (6 Widgets)
1. **Text Input (`TextInputLayout` + `TextInputEditText`)**: Customer Name (`etCustomerName`, required) and Barista Notes (`etNotes`, optional).
2. **Selection (`Spinner`)**: Drink selection (`spinnerMenu`) styled with custom outline, pre-selected via `MENU_INDEX`.
3. **RadioGroup (`RadioButton`)**: Serving type selection (`rgServingType`: *Take Away* / *Dine In*).
4. **CheckBox**: Optional add-ons (*Extra Espresso Shot +Rp 5.000*, *Less Ice*).
5. **SeekBar**: Sweetness level slider (`0–100%`) with live percentage display and scale markers (`0%`, `50%`, `100%`).
6. **Password Input (`TextInputLayout` + `TextInputEditText`)**: E-Wallet confirmation PIN (`etPin`, 4–6 digits, `inputType="numberPassword"`) with password visibility toggle.

### 💾 3. SQLite Database Persistence (`OrderDatabaseHelper.java`)
- Extends `SQLiteOpenHelper` managing `coffeeshop.db` database.
- SQLite Table `orders`: `id`, `customer_name`, `menu_item`, `serving_type`, `addons`, `sweetness`, `notes`, `total_price`.
- CRUD Methods: `insertOrder()`, `getAllOrders()`, `deleteOrderById()`.

---

## 🛠️ Tech Stack & Requirements
- **Language:** Java
- **UI Framework:** Android XML Views & Material Components (Material 3)
- **Min SDK:** 24 (Android 7.0)
- **Target / Compile SDK:** 37
- **Database:** SQLite (`SQLiteOpenHelper`)

---

## 🚀 How to Run the Project in Android Studio

1. **Clone the Repository**:
   ```bash
   git clone https://github.com/basyidchairil-netizen/CoffeeShop-PreOrder.git
   ```
2. **Open in Android Studio**:
   - Open Android Studio.
   - Click on **File > Open...** and select the cloned `CoffeeShop-PreOrder` project directory.
3. **Gradle Sync & Build**:
   - Allow Android Studio to automatically perform Gradle sync.
   - If prompted, click **Sync Project with Gradle Files**.
4. **Run Application**:
   - Select an Android Virtual Device (Emulator) or connect a physical device with USB Debugging enabled.
   - Click the green **Run** button (`Shift + F10` / `Shift + R`) to compile and install the debug APK.
