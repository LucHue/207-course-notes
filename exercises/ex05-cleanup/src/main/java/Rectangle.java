/**
 * Returns the sum of all integers stored at odd indices of {@code arr}
 * (index 1, 3, 5, ...). If there are no odd indices, returns 0.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * initalize a rectangle.
   *
   * @param w width of the rectangle
   * @param h height of the rectangle
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Returns the area of the rectangle.
   *
   * @return the area of this rectangle
   */
  public double area() {
    return width * height;
  }

  /**
   * scales the rectangle.
   *
   * @param factor scale of the rectangle
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * return whether this rectangle is larger than the other rectangle.
   *
   * @param other a rectangle object
   * @return whether this rectangle is larger than the other rectangle
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
