package com.epicode.model;

import java.util.Objects;

public class Category {
private String name;

public Category(String name) {
    this.name = sanitize(name);
}

private String sanitize(String input) {
    // Simple input sanitization
    return input == null ? "" : input.trim().replaceAll("[\\\\n\\\\r]", "");
}

public String getName() {
    return name;
}

public void setName(String name) {
    this.name = sanitize(name);
}

@Override
public String toString() {
    return name;
}

// Optional: equals & hashCode for use in maps, sets, or deduplication
@Override
public boolean equals(Object obj) {
    if (this == obj) return true;
    if (!(obj instanceof Category)) return false;
    Category other = (Category) obj;
    return Objects.equals(this.name, other.name);
}

@Override
public int hashCode() {
    return Objects.hash(name);
}
}