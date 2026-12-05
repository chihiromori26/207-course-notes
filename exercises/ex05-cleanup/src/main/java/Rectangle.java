/**
 * Exercise 5 — THIS module turns CheckStyle on (Google Java
 * Style, the same google_checks.xml the `code` module uses). The plugin is
 * deliberately NOT bound to a build phase, so `mvn test` still runs while the
 * code is messy. Check your style on demand with:
 * mvn -P exercises -pl exercises/ex05-cleanup checkstyle:check
 * Clean the code below using CheckStyle.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Constructs a rectangle with width {@code w} and height {@code h}.
   *
   * @param w the width of the rectangle
   * @param h the height of the rectangle
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Returns the area of this rectangle, its width multiplied by its height.
   *
   * @return the area of this rectangle
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the width and height of this rectangle by the given factor.
   *
   * @param factor the amount to multiply the width and height by
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Returns whether this rectangle has a larger area than the other one.
   *
   * @param other the rectangle to compare with
   * @return true if this rectangle's area is larger than the other's
   */
  public boolean isLargerThan(Rectangle other) {
    if (area() > other.area()) {
      return true;
    } else {
      return false;
    }
  }
}
