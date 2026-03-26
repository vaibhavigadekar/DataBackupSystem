# Data Backup System

## 📌 Project Description
This project is a Java-based Data Backup System that allows users to:
- Save data using serialization
- Compress backup files
- Export data to CSV and JSON
- Manage multiple backup versions
- Restore previous versions

## 🚀 Features
- File Serialization (ObjectOutputStream)
- File Compression (GZIP)
- CSV Export
- JSON Export
- Version Management
- Restore Functionality

## 🛠️ Technologies Used
- Java
- File Handling
- Collections (Optional Extension)

## 📂 Project Structure
src/com/backup/
- data/
- io/
- compression/
- Main.java

backups/
docs/
examples/

## ▶️ How to Run
1. Open project in VS Code
2. Compile:
   javac -d . src/com/backup/Main.java
3. Run:
   java com.backup.Main

## 📌 Output Files
- backup.dat
- backup.gz
- backup.csv
- backup.json
- backups/backup_1.dat