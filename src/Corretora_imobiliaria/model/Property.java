package Corretora_imobiliaria.model;

import Corretora_imobiliaria.exception.InvalidValueException;

public abstract class Property {

    protected String address;
    protected int number;
    protected boolean isRented;
    protected Owner owner;
    protected double rentValue;
    protected double totalValue;
    protected RentalContract currentContract;

    public Property(String address, int number, double totalValue, Owner owner) {
        this.address = address;
        this.number = number;
        this.isRented = false;
        this.owner = owner;
        this.currentContract = null;

        if (totalValue <= 0) {
            // Throws exception to prevent object creation
            throw new InvalidValueException("Property total value must be a positive number.");
        }
        this.totalValue = totalValue;

        this.rentValue = this.totalValue * 0.01;
    }

    public abstract String checkRentalStatus();

    public void rent(RentalContract contract) {
        if (this.isRented) {
            System.err.println("Warning: Property is already rented. Operation ignored.");
            return;
        }
        this.isRented = true;
        this.currentContract = contract;
    }

    public void unrent() {
        if (!this.isRented) {
            System.err.println("Warning: Property is already available. Operation ignored.");
            return;
        }
        this.isRented = false;
        this.currentContract = null;
    }

    public String contactOwner() {
        return owner.contactInfo();
    }

    public double calculateRent(int months) {
        return rentValue * months;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public boolean getIsRented() {
        return isRented;
    }

    public double getRentValue() {
        return rentValue;
    }

    public double getTotalValue() {
        return totalValue;
    }

    public void setTotalValue(double totalValue) {
        if (totalValue <= 0) {
            // Throws exception to prevent value alteration
            throw new InvalidValueException("Property total value must be a positive number.");
        }
        this.totalValue = totalValue;
        this.rentValue = totalValue * 0.01;
    }

    public Owner getOwner() {
        return owner;
    }

    public void setOwner(Owner owner) {
        this.owner = owner;
    }

    public RentalContract getCurrentContract() {
        return currentContract;
    }

    public abstract String getFormattedAddress();
}