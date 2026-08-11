# 🔐 TrustAuth AI

## Adaptive Risk-Based E-Authentication & Identity Verification System

---

## 📌 Project Overview

**TrustAuth AI** is a Java-based e-authentication and identity verification system designed to provide smarter and more secure user authentication.

Traditional authentication systems mainly depend on:

    Username + Password

TrustAuth AI goes beyond traditional authentication by analyzing multiple authentication factors before deciding whether access should be granted.

The system considers:

- Username
- Password
- OTP
- Trusted device
- Login time
- Previous failed attempts
- Risk score
- Authentication history
- Session status
- Security audit information

The goal is to demonstrate the concept of **risk-based and adaptive authentication** in a simple, modular Java application.

---

# 🎯 Problem Statement

Traditional login systems generally work like:

    Username
         +
    Password
         ↓
       Login

This creates a security problem when a password is stolen or guessed.

For example:

    Attacker obtains password
             ↓
       Enters username
             ↓
       Enters password
             ↓
       Access granted

The system may not know whether the person is the legitimate user.

TrustAuth AI improves the concept by considering additional factors.

---

# 💡 Proposed Solution

TrustAuth AI follows a multi-factor authentication approach:

    User
      ↓
    Username
      ↓
    Password Verification
      ↓
    OTP Verification
      ↓
    Device Verification
      ↓
    Login-Time Analysis
      ↓
    Failed Attempt Analysis
      ↓
    Risk Calculation
      ↓
    Authentication Decision
      ↓
    Audit Logging
      ↓
    Session Management

This allows the system to make a more informed authentication decision.

---

# ⭐ Key Features

## 1. 👤 User Registration

Users can create an account by providing:

- Username
- Password
- Trusted device

Example:

    Username: shireesha
    Password: test123
    Trusted Device: Laptop01

---

## 2. 🔑 Password Authentication

The system verifies the entered password against the registered user information.

If the password is incorrect, the authentication attempt is treated as suspicious.

---

## 3. 🔢 OTP Authentication

A six-digit OTP is generated during login.

Example:

    Your OTP is: 483921

The user must enter the correct OTP.

This provides an additional authentication factor.

---

## 4. 💻 Trusted Device Verification

The system stores the user's trusted device.

Example:

    Registered Device:
    Laptop01

If the user logs in using another device:

    Mobile01

the system detects:

    UNKNOWN DEVICE

and adjusts the risk score.

---

## 5. ⏰ Login-Time Analysis

The system checks the login hour.

Normal login period:

    06:00 AM – 10:00 PM

Example:

    Login Time: 10:00 AM
    Result: Normal

Suspicious example:

    Login Time: 02:00 AM
    Result: Unusual Login Time

---

## 6. 🚨 Failed Login Detection

The system tracks failed authentication attempts.

Example:

    Attempt 1 → Failed
    Attempt 2 → Failed
    Attempt 3 → Failed

Repeated failures can increase the security risk.

---

## 7. 📊 Risk Score

The system calculates a risk score between:

    0 – 100

The score is calculated using multiple authentication factors.

Example:

    Correct Password
          +
    Correct OTP
          +
    Trusted Device
          +
    Normal Login Time
          +
    Login History
          ↓
      Risk Score

---

# 📈 Risk Levels

| Score | Risk Level |
|------:|------------|
| 0–29 | LOW |
| 30–59 | MEDIUM |
| 60–79 | HIGH |
| 80–100 | CRITICAL |

The current Phase-1 implementation uses the risk score as one part of the authentication decision.

---

# 🛡️ Authentication Logic

Successful authentication requires:

    Correct Password
          +
    Correct OTP
          +
    Sufficient Risk Score

Example:

    Password → CORRECT
    OTP      → CORRECT
    Device   → TRUSTED
    Risk     → 95

Result:

    ACCESS GRANTED

---

# 🚫 Failed Authentication

Example:

    Password → INCORRECT
    OTP      → INCORRECT
    Device   → UNKNOWN
    Risk     → 20

Result:

    ACCESS DENIED

The failed attempt is recorded.

---

# 📋 Security Audit Logging

TrustAuth AI records authentication events using the Audit Logger.

Example:

    ====================================
             SECURITY AUDIT
    ====================================

    Time     : 2026-08-11T20:30
    User     : shireesha
    Status   : LOGIN SUCCESS
    Risk     : 95%

    ====================================

Audit logs can help administrators understand authentication activity.

---

# 🔐 Session Management

After successful authentication, TrustAuth AI creates a unique session ID.

Example:

    =================================
             SESSION
    =================================

    User       : shireesha
    Session ID : 8f3a2c9e-xxxx-xxxx
    Status     : ACTIVE

    =================================

When the user logs out, the session is destroyed.

---

# 🏗️ System Architecture

```text
                    TRUSTAUTH AI
                         |
                         |
                 +-------+-------+
                 |               |
             Registration    Authentication
                                 |
                 +---------------+---------------+
                 |               |               |
             Password           OTP          Device
                 |               |               |
                 +---------------+---------------+
                                 |
                         Login-Time Analysis
                                 |
                         Failed Attempt Analysis
                                 |
                         +-------+-------+
                         |               |
                     Risk Engine     Security Rules
                         |               |
                         +-------+-------+
                                 |
                           Risk Score
                                 |
                    +------------+------------+
                    |                         |
              Authentication              Block
                 Allowed
                    |
                    ↓
              Session Manager
                    |
                    ↓
               Audit Logger