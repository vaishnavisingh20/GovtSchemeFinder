## Govt Scheme Finder
---
## Overview

Govt Scheme Finder is an Android mobile application built using Kotlin and Jetpack Compose that helps users discover relevant government welfare schemes through simple text or voice-based queries.
The application is designed to be accessible, and user-friendly, especially for users who may not be familiar with navigating complex government portals.

---
## Problem Statement

Citizens often struggle to find accurate and relevant information about government welfare schemes due to fragmented sources, complex terminology, and lack of language accessibility. Existing platforms are frequently text-heavy, difficult to navigate, or not optimized for mobile-first users.

There is a need for a simple, intelligent, and inclusive mobile solution that allows users to discover government schemes based on natural language input, while ensuring accuracy, accessibility, and respectful user interaction.

---
## Proposed Solution

The Govt Scheme Finder application addresses this problem by providing:

A mobile-first Android application

Text and voice-based search for government schemes

Polite and guided responses for irrelevant queries


A clean and scalable MVVM architecture following Single Responsibility Principle (SRP)

The app ensures that users receive only government-scheme-related information, while gracefully guiding them elsewhere for unrelated queries.

---
## Key Features
1. Authentication

Mobile number login using Firebase Phone Authentication

Secure OTP verification flow

2. Smart Search

Text-based search for government schemes

Keyword and category-based filtering

Scrollable result list

3. Voice Search

Voice input using Android Speech Recognizer

Automatically converts speech to text and triggers search

4. Polite Query Handling

If the query is unrelated to government schemes, the app:

Politely declines

Guides the user appropriately without showing irrelevant content

---
## Architecture & Design Principles

MVVM (Model–View–ViewModel) architecture

Jetpack Compose for modern declarative UI

Single Responsibility Principle (SRP) followed across layers

Clear separation of:

UI (Screens)

Business Logic (ViewModels)

Data Layer (Repository)

---
## Tech Stack

Language: Kotlin

UI: Jetpack Compose (Material 3)

Architecture: MVVM

Authentication: Firebase Phone Auth

Voice Input: Android Speech Recognizer

Navigation: Navigation Compose

Localization: Android Resources (strings.xml)

---
## Example Queries

Valid queries:

“Farmer insurance scheme”

“Health government scheme”

“Housing scheme for poor”

Invalid queries (handled politely):

“Price of shoes”

“Weather today"

---
