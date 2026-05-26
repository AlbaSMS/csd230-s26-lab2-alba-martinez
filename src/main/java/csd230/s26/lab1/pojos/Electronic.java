package csd230.s26.lab1.pojos;

import java.util.Objects;
import java.util.Scanner;

public abstract class Electronic extends Product {
    private int warrantyMonths = 0;
    private String brand = "";
    private double price = 0.0;

    public Electronic() {}

    public Electronic(int warrantyMonths, String brand, double price) {
        this.warrantyMonths = warrantyMonths;
        this.brand = brand;
        this.price = price;
    }

    @Override
    public void initialize(Scanner input) {
        IO.println("Enter brand: ");
        this.brand = getInput(input, "Available Brand");
    }

    // Pass scanner to helper
    protected void initPriceWarrantyMonths(Scanner input) {
        IO.println("Enter Warranty Months: ");
        this.warrantyMonths = getInput(input, 0);

        IO.println("Enter price:");
        this.price = getInput(input, 0.0);
    }

    @Override
    public void edit(Scanner input) {
        IO.println("Edit Brand [" + this.brand + "]:");
        this.brand = getInput(input, this.brand);

        IO.println("Edit Price [" + this.price + "]:");
        this.price = getInput(input, this.price);

        IO.println("Edit Warranty Months [" + this.warrantyMonths + "]:");
        this.warrantyMonths = getInput(input, this.warrantyMonths);
    }

    // Getters and Setters
    public int getWarrantyMonths() {return warrantyMonths;}
    public void setWarrantyMonths(int warrantyMonths) {this.warrantyMonths = warrantyMonths;}

    @Override
    public double getPrice() {return price;}
    public void setPrice(double price) {this.price = price;}

    public String getBrand() {return brand;}
    public void setBrand(String brand) {this.brand = brand;}

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Electronic that = (Electronic) o;
        return getWarrantyMonths() == that.getWarrantyMonths() && Double.compare(getPrice(), that.getPrice()) == 0 && Objects.equals(getBrand(), that.getBrand());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getWarrantyMonths(), getBrand(), getPrice());
    }

    @Override
    public String toString() {
        return "Electronic{" +
                "warrantyMonths=" + warrantyMonths +
                ", brand='" + brand + '\'' +
                ", price=" + price +
                "} " + super.toString();
    }
}