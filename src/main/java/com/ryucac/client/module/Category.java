package com.ryucac.client.module;

/** Module categories shown as panels in the ClickGUI. */
public enum Category {
    HUD("HUD"),
    CLIENT("Client");

    private final String displayName;

    Category(String displayName) { this.displayName = displayName; }

    public String displayName() { return displayName; }
}
