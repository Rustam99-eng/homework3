package builder;

public class Pizza {
    private final String cheese;
    private final String sauce;
    private final String size;

    private Pizza(Builder builder) {
        this.cheese = builder.cheese;
        this.sauce = builder.sauce;
        this.size = builder.size;
    }

    public void describe() {
        System.out.println("Пицца: размер=" + size + ", сыр=" + cheese + ", соус=" + sauce);
    }

    public static class Builder {
        private String cheese;
        private String sauce;
        private String size;

        public Builder addCheese(String cheese) {
            this.cheese = cheese;
            return this;
        }

        public Builder addSauce(String sauce) {
            this.sauce = sauce;
            return this;
        }

        public Builder setSize(String size) {
            this.size = size;
            return this;
        }

        public Pizza build() {
            return new Pizza(this);
        }
    }
}
