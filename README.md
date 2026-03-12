📈 Smart Online Stock Price Analysis System
A Java DSA Mini Project

A simple yet intelligent stock price analysis system built using Data Structures and Algorithms (DSA) in Java.
The system automatically simulates stock prices and predicts the future price using analytical algorithms.

🚀 Project Overview

The Smart Online Stock Price Analysis System analyzes stock price movements using core DSA concepts.

Instead of manually entering stock prices, the program automatically generates realistic stock price data, stores it using Linked Lists, processes it using sorting algorithms, and predicts the future stock price using the Moving Average technique.

The user simply enters the stock name, and the system displays:

✅ Current Stock Price
✅ Predicted Stock Price

✨ Key Features

🔹 Enter only the stock name
🔹 Automatic stock price simulation
🔹 Predicts future stock price
🔹 Implements real DSA concepts from syllabus
🔹 Clean Object-Oriented Java design
🔹 Console-based interactive application

🧠 DSA Concepts Implemented
DSA Topic	Implementation
Linked List	Stores historical stock prices
Queue (FIFO)	Simulates real-time stock updates
Merge Sort	Sorts stock price data
Algorithm Analysis	Moving Average prediction
List ADT	ArrayList for efficient data access
🏗 System Architecture
User Input (Stock Name)
        │
        ▼
Random Stock Price Generator
        │
        ▼
Queue (Simulated Live Updates)
        │
        ▼
Linked List (Price Storage)
        │
        ▼
ArrayList Conversion
        │
        ▼
Merge Sort Algorithm
        │
        ▼
Moving Average Prediction
        │
        ▼
Current Price + Predicted Price
⚙️ How It Works

1️⃣ User enters a stock name
2️⃣ System generates random stock prices
3️⃣ Prices are stored in a Linked List
4️⃣ Queue simulates live market updates
5️⃣ Prices are converted to ArrayList for processing
6️⃣ Merge Sort algorithm organizes price data
7️⃣ Moving Average algorithm predicts next price
8️⃣ System displays current and predicted prices

🖥 Example Output
Enter Stock Name: Tesla

Stock Name: Tesla
Current Stock Price: 118.42
Predicted Stock Price: 116.97

⚠ Each run generates different stock values because prices are simulated dynamically.

🛠 Technologies Used

☕ Java

📚 Data Structures and Algorithms

🧮 Algorithm Analysis

🧩 Object-Oriented Programming

📂 Project Structure
Stockprice.java
│
├── Node class (Linked List node)
├── PriceList class (Linked List implementation)
├── Sorting class (Merge Sort algorithm)
├── Prediction class (Moving Average algorithm)
├── Stock class (Stock data model)
└── Main program (User interaction)
📊 Prediction Formula

The predicted price is calculated using Moving Average:

Predicted Price =
(last price + second last price + third last price) / 3

This helps estimate the next expected stock value based on recent trends.

▶️ How to Run
Compile the program
javac Stockprice.java
Run the program
java Stockprice
🔮 Future Enhancements

📡 Real-time stock API integration
📊 Graph visualization of stock trends
🧠 Machine learning based prediction
🖥 GUI application using Java Swing / JavaFX
📈 Multi-stock comparison system

👨‍💻 Author

Developed as a DSA Mini Project for academic purposes.
