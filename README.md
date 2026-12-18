# Parcel Code Generator

## Overview
A Java terminal application developed for a fictional freight company. The app generates parcel tracking codes formatted using a combination of the sender's first name; the parcel's destination town; a user-selected special character chosen from an array of options and the parcel number. This was submitted as a CA during my Higher Diploma in Cybersecurity on December 13th, 2026. It received a First Class Honours-equivalent grade of 75%.

## Features

- Input validation
- Algorithmic tracking code generation
- String manipulation & vowel identification
- Calculation of the sum of parcel number digits
- Alphabetic character counting
- Processing of multiple parcels within a single session

## Technologies
Java | Scanner | CLI

## Technical Implementation
| Class | Responsibility |
|---|---|
| ParcelCodeGeneratorApp.java | User interface, validation & parcel processing loop |
| ParcelCodeGenerator.java | String manipulation, tracking code generation & letter counting |

## Installation & Usage

```bash
cd src
javac ParcelCodeGenerator.java ParcelCodeGeneratorApp.java
java ParcelCodeGeneratorApp
```

## Screenshots

![Code Generator](screenshots/delivery.png)
