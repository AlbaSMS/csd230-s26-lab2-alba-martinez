package csd230.s26.lab1.pojos;

import java.util.Objects;
import java.util.Scanner;

/**
 * DTO for {@link csd230.s26.lab1.entities.PhoneEntity}
 */
public class Phone extends Electronic {
    private boolean supports5G = true;
    private int cameraMP = 0;

    public Phone() {super();}

    public Phone(boolean supports5G, int cameraMP) {
        this.supports5G = supports5G;
        this.cameraMP = cameraMP;
    }

    public Phone(boolean supports5G, int cameraMP, int warrantyMonths, String brand, double price) {
        super(warrantyMonths, brand, price);
        this.supports5G = supports5G;
        this.cameraMP = cameraMP;
    }

    @Override
    public void initialize(Scanner input) {
        // Pass scanner up to parent
        super.initialize(input);

        IO.println("Enter Supports 5G: ");
        this.supports5G = getInput(input, true);

        IO.println("Enter Camera Mega Pixels: ");
        this.cameraMP = getInput(input, 0);

        // Pass scanner to helper
        super.initPriceWarrantyMonths(input);
    }

    @Override
    public void edit(Scanner input) {
        super.edit(input);
        IO.println("Edit Supports 5G [" + this.supports5G + "]: ");
        this.supports5G = getInput(input, this.supports5G);

        IO.println("Edit Camera Mega Pixels [" + this.cameraMP + "]: ");
        this.cameraMP = getInput(input, this.cameraMP);
    }

    @Override
    public void sellItem() {
        IO.println("Selling Phone: " + getBrand() + " (Supports 5G: " + supports5G + ") with " + cameraMP + " Camera Mega Pixels");
    }

    // Getters and Setters
    public boolean isSupports5G() {return supports5G;}
    public void setSupports5G(boolean supports5G) {this.supports5G = supports5G;}

    public int getCameraMP() {return cameraMP;}
    public void setCameraMP(int cameraMP) {this.cameraMP = cameraMP;}

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Phone phone = (Phone) o;
        return isSupports5G() == phone.isSupports5G() && getCameraMP() == phone.getCameraMP();
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), isSupports5G(), getCameraMP());
    }

    @Override
    public String toString() {
        return "Phone{" +
                "supports5G=" + supports5G +
                ", cameraMP=" + cameraMP +
                ", " + super.toString() +
                '}';
    }
}
