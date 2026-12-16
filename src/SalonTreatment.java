public enum SalonTreatment implements Treatment {
    HAIRCUT("Klippning", 400, 40),
    BEARD("Skäggtrimning", 250, 20),
    COMBO("Klippning och skägg", 550, 60);

    private final String name;
    private final int price;
    private final int duration;

    SalonTreatment(String name, int price, int duration) {
        this.name = name;
        this.price = price;
        this.duration = duration;
    }
    public String getName() { return name; }
    public int getPrice() { return price; }
    public int getDuration() { return duration; }
}