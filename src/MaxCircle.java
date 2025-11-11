public class MaxCircle {
    public static void main(String[] args) {
        Circle[] circles = {
                new Circle(3),
                new Circle(7),
                new Circle(2),
                new Circle(5)
        };

        Circle maxCircle = circles[0];
        for (int i = 1; i < circles.length; i++) {
            if (circles[i].getArea() > maxCircle.getArea()) {
                maxCircle = circles[i];
            }
        }

        System.out.println("Круг с наибольшей площадью: " +
                maxCircle.getArea() + " (радиус = " + maxCircle.getRadius() + ")");
    }
}
