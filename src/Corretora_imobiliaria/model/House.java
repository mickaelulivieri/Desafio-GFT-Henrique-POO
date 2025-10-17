package Corretora_imobiliaria.model;

public class House extends Property {

    public House(String address, int number, double totalValue, Owner owner) {
        super(address, number, totalValue, owner);
    }

    @Override
    public String checkRentalStatus() {
        if (isRented) {
            return "The house is rented.";
        } else {
            return "The house is available.";
        }
    }

    @Override
    public String getFormattedAddress() {
        return address + ", No. " + number;
    }
}