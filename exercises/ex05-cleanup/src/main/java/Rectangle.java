/**
 * Represents a rectangle with width and height.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Construct a Rectangle object with @param width and @param height.
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Calculate the area of the current rectangle.
   *
   * @return area = width * height
   */
  public double area() {
    return width * height;
  }

  /**
   * scales the rectangle.
   * scales the rectangle by the @param factor
   */
  public void scale(double factor) {
    width *= factor;
    height *= factor;
  }

  /**
   * check if the current rectangle's area is larger than the given area.
   *
   * @return true if the current rectangle's area is larger than the area of @param other
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
