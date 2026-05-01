/*
* Module 3 Assignment 1
* Author: Tucker Vanderwielen
* Date 5/1/2026
* Description: (Enable Circle comparable) Rewrite the Circle class in LiveExample 13.2 
* to extend GeometricObject and implement the Comparable interface. Override the equals method in the Object class. 
* Two Circle objects are equal if their radii are the same.
*/



import java.util.Objects;
// Assuming GeometricObject is defined elsewhere, Implementing Comparable interface using <Circle> to specify the type of objects being compared.
public class Circle extends GeometricObject implements Comparable<Circle> {

    private double radius;

    public Circle() 
    {
        this.radius = 1.0;
    }

    public Circle(double radius) 
    {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) 
    {
        this.radius = radius;
    }

    @Override
    public double getArea() 
    {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() 
    {
        return 2 * Math.PI * radius;
    }

    // Overriding the equals method to compare Circle objects based on their radius.
    @Override
    public boolean equals(Object obj) 
    {
        // First Check if the object is the same instance
        if (obj == this) 
        {
            return true;
        }
        //Next Check if the object is an instance of Circle, If not skips to false
        if (obj instanceof Circle) 
        {
            Circle other = (Circle) obj;
            return radius == other.radius;
        }
        return false;
    }
    // Overriding hashCode to maintain the contract between equals and hashCode, ensuring that equal objects have the same hash code.
    @Override
    public int hashCode() 
    {
        return Objects.hash(radius);
    }
    // Implementing the compareTo method to compare Circle objects based on their radius, using Double.compare for accurate comparison of double values.
    @Override
    public int compareTo(Circle other) 
    {
        return Double.compare(radius, other.radius);
    }

    public void printCircle() 
    {
        System.out.println("The circle is created " + getDateCreated() + " and the radius is " + radius);
    }
}