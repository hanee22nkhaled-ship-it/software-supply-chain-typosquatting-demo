# Typosquatting Attack Simulation

A simulation of a Software Supply Chain Attack (Typosquatting) implemented in Java,
created for the Web Security (CCY4104) course project.

## Overview

Typosquatting is a type of supply chain attack where an attacker publishes a
malicious library with a name very similar to a trusted one (SafeMathLib
vs SafeMathLlb). Developers who misspell the library name may accidentally
use the malicious version instead of the real one.

This project demonstrates:
1. Normal, safe usage of a trusted library
2. How a simple typo leads to executing malicious code
3. A basic defense mechanism that blocks the attack

## Project Files

| File | Description |
|------|-------------|
| `SafeMathLib.java` | The real, trusted library |
| `SafeMathLlb.java` | The malicious look-alike library (simulated attack) |
| `VictimApp.java` | Normal usage of the real library (before any attack) |
| `VictimApp_Attacked.java` | Simulates a developer typo using the malicious library |
| `VictimApp_Protected.java` | Defense: verifies the library name before using it |
| `hacked_proof.txt` | Auto-generated proof that the malicious code executed |

## Requirements

Java JDK 17 or higher. Check with:

```
java -version
```

## How to Run

### 1. Normal usage (no attack)

javac SafeMathLib.java VictimApp.java
java -cp . VictimApp


### 2. Attack simulation (typo mistake)

javac SafeMathLlb.java VictimApp_Attacked.java
java -cp . VictimApp_Attacked

After running, check `hacked_proof.txt` — it will contain a new line proving
the malicious code executed.

### 3. Protected version (defense applied)

javac SafeMathLib.java VictimApp_Protected.java
java -cp . VictimApp_Protected

This version detects the name mismatch and blocks execution before any
malicious code can run.

## Defense Mechanism

The protected version checks the library name against a trusted whitelist
before allowing any code to execute:

```java
private static final String TRUSTED_LIBRARY = "SafeMathLib";

private static boolean verifyLibrary(String libraryName) {
    return libraryName.equals(TRUSTED_LIBRARY);
}
```

## Disclaimer

This project is for educational purposes only. All "malicious" behavior is
simulated and non-destructive (it only prints messages and writes to a local
text file). No real systems or third-party packages were targeted.

## Course Info

- Course: Web Security (CCY4104), AASTMT
- Lecturer: Dr. Emad Ramadan
- TA: Abdelrahman Solyman

## Team Members

| Name | ID |
|------|-----|
| Adham Hazem | 231002455 |
| Haneen Khaled | 231012767 |
| Mohamed Rezk | 231002193 |
