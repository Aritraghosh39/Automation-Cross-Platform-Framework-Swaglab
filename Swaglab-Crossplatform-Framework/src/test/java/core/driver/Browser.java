package core.driver;

public enum Browser {
    CHROME("Chrome"),
    FIREFOX("Firefox"),
    EDGE("Edge");

    private final String name;

    Browser(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
