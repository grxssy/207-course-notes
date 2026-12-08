/**
 * A class representing a rectangle.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Creates a rectangle with the given dimensions.
   *
   * @param w the width of the rectangle.
   * @param h the height of the rectangle.
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * returns the area of the rectangle.
   *
   * @return the area.
   */
  public double area() {
    return width * height;
  }

  /**
   * scales the rectangle.
   *
   * @param factor any double.
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * compares rectangle sizes.
   *
   * @param other rectangle to be compared.
   * @return if this is larger than the other.
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
