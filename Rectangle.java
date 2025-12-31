class Rectangle {
    private int width;
    private int height;

    public Rectangle() {
        width = 2;
        height = 3;
    }

    public Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public int Area() {
        return this.width * this.height;
    }

    public static void main(String[] args) {
        Rectangle r = new Rectangle();
        System.out.println("Area = " + r.Area());
    }
}
