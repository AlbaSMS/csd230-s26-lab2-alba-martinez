package csd230.s26.lab1.pojos;

import java.util.Objects;
import java.util.Scanner;

public class Laptop extends Electronic {
    private double screenSizeInches = 0.0;
    private int ramGB;

    public Laptop() {super();}

    public Laptop(double screenSizeInches, int ramGB) {
        this.screenSizeInches = screenSizeInches;
        this.ramGB = ramGB;
    }

    public Laptop(double screenSizeInches, int ramGB, int warrantyMonths, String brand, double price) {
        super(warrantyMonths, brand, price);
        this.screenSizeInches = screenSizeInches;
        this.ramGB = ramGB;
    }

    @Override
    public void initialize(Scanner input) {
        // Pass scanner up to parent
        super.initialize(input);

        IO.println("Enter Screen Size Inches: ");
        this.screenSizeInches = getInput(input, 0.0);

        IO.println("Enter RAM GB: ");
        this.ramGB = getInput(input, 0);

        // Pass scanner to helper
        super.initPriceWarrantyMonths(input);
    }

    @Override
    public void edit(Scanner input) {
        super.edit(input);
        IO.println("Edit Screen Size Inches [" + this.screenSizeInches + "]: ");
        this.screenSizeInches = getInput(input, this.screenSizeInches);

        IO.println("Edit RAM GB [" + this.ramGB + "]: ");
        this.ramGB = getInput(input, this.ramGB);
    }

    @Override
    public void sellItem() {
        IO.println("Selling Laptop: " + getBrand() + " with " + screenSizeInches + " Screen Size Inches and " + ramGB + " RAM GB ");
    }

    // Getters and Setters
    public double getScreenSizeInches() {return screenSizeInches;}
    public void setScreenSizeInches(double screenSizeInches) {this.screenSizeInches = screenSizeInches;}

    public int getRamGB() {return ramGB;}
    public void setRamGB(int ramGB) {this.ramGB = ramGB;}

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Laptop laptop = (Laptop) o;
        return Double.compare(getScreenSizeInches(), laptop.getScreenSizeInches()) == 0 && getRamGB() == laptop.getRamGB();
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), getScreenSizeInches(), getRamGB());
    }

    @Override
    public String toString() {
        return "Laptop{" +
                "screenSizeInches=" + screenSizeInches +
                ", ramGB=" + ramGB +
                ", " + super.toString() +
                '}';
    }
}
