package com.epicode.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class CategoryTree {

    private Category category;
    private List<CategoryTree> subcategories;

    public CategoryTree(Category category) {
        this.category = category;
        this.subcategories = new ArrayList<>();
    }

    public Category getCategory() {
        return category;
    }

    public List<CategoryTree> getSubcategories() {
        return subcategories;
    }

    public void addSubcategory(CategoryTree subcategory) {
        if (subcategory != null && !subcategories.contains(subcategory)) {
            subcategories.add(subcategory);
        }
    }

    public void removeSubcategory(CategoryTree subcategory) {
        subcategories.remove(subcategory);
    }

    // Recursively search for a category by name
    public CategoryTree findByName(String name) {
        if (category.getName().equalsIgnoreCase(name)) {
            return this;
        }
        for (CategoryTree child : subcategories) {
            CategoryTree result = child.findByName(name);
            if (result != null) return result;
        }
        return null;
    }

    @Override
    public String toString() {
        return printTree(0);
    }

    private String printTree(int depth) {
        StringBuilder builder = new StringBuilder("  ".repeat(depth));
        builder.append("- ").append(category.getName()).append("\n");
        for (CategoryTree child : subcategories) {
            builder.append(child.printTree(depth + 1));
        }
        return builder.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CategoryTree)) return false;
        CategoryTree other = (CategoryTree) o;
        return Objects.equals(category, other.category);
    }

    @Override
    public int hashCode() {
        return Objects.hash(category);
    }
}
