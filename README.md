# Educational Java Key Generator & Validator

A simplified educational Java console project that demonstrates how classic offline serial-key systems worked.

This project includes:

* A serial key generator
* A serial key validator
* Checksum generation
* Character scrambling
* Embedded validation logic
* Human-readable serial formatting

The goal is to teach the core concepts behind traditional software key systems in a beginner-friendly way.

---

# Features

* Random serial generation
* Checksum-based validation
* Simple scrambling/unscrambling
* Human-readable keys
* Console-based Java application
* Lightweight and easy to understand

---

# Example Key

```text
7MQD-L29X-KRWA-TAAA
```

---

# Project Structure

```text
KeyGenerator.java
KeyValidator.java
README.md
```

---

# How It Works

The system follows a simplified version of classic offline activation logic:

```text
Random Characters
        ↓
Checksum Calculation
        ↓
Checksum Encoding
        ↓
Attach Validation Data
        ↓
Scramble Key
        ↓
Formatted Product Key
```

During validation:

1. The validator removes formatting
2. Reverses scrambling
3. Extracts checksum data
4. Recalculates checksum
5. Compares values
6. Accepts or rejects the key

---

# Educational Concepts Demonstrated

| Concept           | Description                         |
| ----------------- | ----------------------------------- |
| Random generation | Creates unique keys                 |
| Checksums         | Detects modifications               |
| Encoding          | Converts numbers into readable text |
| Scrambling        | Obfuscates structure                |
| Validation        | Recomputes expected values          |

---

# Running the Generator

Compile:

```bash
javac KeyGenerator.java
```

Run:

```bash
java KeyGenerator
```

Example output:

```text
Generated Key:
7MQD-L29X-KRWA-TAAA
```

---

# Running the Validator

Compile:

```bash
javac KeyValidator.java
```

Run:

```bash
java KeyValidator
```

Example:

```text
Enter key:
7MQD-L29X-KRWA-TAAA

VALID KEY
```

Modified key example:

```text
7MQD-L29X-KRWA-TAAB
```

Result:

```text
INVALID KEY
```

---

# Important Note

This project is educational only.

It is intended to demonstrate:

* checksum systems,
* serial formatting,
* validation logic,
* and basic obfuscation techniques.

It is NOT designed to provide secure modern licensing or cryptographic protection.

Modern licensing systems typically use:

* digital signatures,
* asymmetric cryptography,
* online activation,
* hardware binding,
* secure server validation.

---

# Possible Improvements

Ideas for extending the project:

* Add expiration dates
* Add user/company names
* Use CRC32
* Add Base32 encoding
* Add hardware ID checks
* Create a GUI version
* Add encrypted payload data
* Use RSA signatures

---

# License

MIT License
