# Optimal Central City Finder

![Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Topic](https://img.shields.io/badge/Topic-Computational%20Geometry-0969DA?style=for-the-badge)

A **Java** program that identifies the central city among a set of 2D coordinates by finding the point with the minimum total Euclidean distance to all other cities.

## Overview
- **Euclidean Distance Calculation:** Computes straight-line distances between all coordinate pairs in $O(n^2)$ time.
- **Optimal Hub Selection:** Evaluates cumulative travel distances per city to return the best central coordinate and total distance.

## Run Locally
    javac CentralCityFinder.java
    java CentralCityFinder
