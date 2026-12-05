# Minecraft – Block Inventory

## Overview

Minecraft is a Java project that models a simplified Minecraft-style block inventory using a `HashSet`. The inventory stores unique block types, identified by their **material** and **color**.

The project explores the relationship between `equals()` and `hashCode()`, duplicate detection, hash collisions, and the impact of hash function quality on collection performance.

This is a standalone programming exercise, not a Minecraft mod or an official Minecraft product.

## Features

- Object-oriented representation of blocks using a dedicated `Block` class.
- Storage of unique block types in a `HashSet<Block>`.
- Value-based equality using material and color.
- Comparison of three different `hashCode()` implementations.
- Performance measurement using `System.nanoTime()` and 100,000 insertion attempts.
- Investigation of incorrect equality and inefficient hashing.

## Class Design

### `Block`

| Attribute | Type | Description |
| --- | --- | --- |
| `material` | `String` | Material of the block, such as Stone or Wood. |
| `color` | `String` | Color of the block, such as Gray or Brown. |

| Method | Description |
| --- | --- |
| `Block(String material, String color)` | Initializes a block. |
| `getMaterial()` | Returns the material. |
| `getColor()` | Returns the color. |
| `toString()` | Returns a readable representation of the block. |
| `equals(Object o)` | Compares blocks by material and color. |
| `hashCode()` | Calculates the hash value used by hash-based collections. |

### Application Entry Point

The class containing `main()` creates the inventory, inserts sample blocks, displays its contents and size, and provides an entry point for the performance experiments.


## Equality and Hashing

Two blocks are equal when both their material and color match. Java requires equal objects to have the same hash code; unequal objects may have identical hash codes.

`HashSet` uses hash values to locate candidate entries and equality checks to determine whether an equivalent element already exists. Overriding `equals()` without a compatible `hashCode()` can therefore cause logically equal objects to be stored separately.

### Hash Code Implementations

| Strategy | Implementation | Expected behavior |
| --- | --- | --- |
| Combined fields | `Objects.hash(material, color)` | Uses both attributes and generally provides better distribution. |
| Color only | `color.hashCode()` | Correct for non-null colors, but different materials with the same color collide. |
| Constant hash | `return 1;` | Preserves the equality/hash contract but forces all blocks to share a hash value. |


## Getting Started

### Prerequisites

- Java Development Kit (JDK), Java 8 or later recommended.
- IntelliJ IDEA (Community or Ultimate).
- Git (optional, for cloning the repository).

### Compile and Run

1. Clone or download this repository from GitHub.
2. Open **IntelliJ IDEA** and select **File > Open**.
3. Select the Minecraft project directory.
4. Open **File > Project Structure > Project** and configure an installed JDK.
5. If necessary, right-click the Java source directory and select **Mark Directory as > Sources Root**.
6. Open the Java class containing the `public static void main(String[] args)` method.
7. Click the green **Run** triangle next to the `main()` method and select **Run**.
8. View the inventory output and benchmark results in the **Run** tool window.

IntelliJ IDEA automatically compiles the Java source files before execution.

