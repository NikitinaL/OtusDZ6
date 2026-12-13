public enum BrowserType {
    CHROME,
    FIREFOX;

    public static BrowserType fromString(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя браузера не задано");
        }
        return BrowserType.valueOf(name.trim().toUpperCase());
    }
}
