package Corretora_imobiliaria.model;

public class Apartment extends Property {

    private String block;
    private int unitNumber;

    public Apartment(String address, int number, int unitNumber, String block, double totalValue, Owner owner) {
        super(address, number, totalValue, owner);
        this.unitNumber = unitNumber;
        this.block = block;
    }

    public int getUnitNumber() {
        return unitNumber;
    }

    public void setUnitNumber(int unitNumber) {
        this.unitNumber = unitNumber;
    }

    public String getBlock() {
        return block;
    }

    public void setBlock(String block) {
        this.block = block;
    }

    @Override
    public String getFormattedAddress() {
        // Para Apartment, adiciona block e unitNumber
        return address + ", No. " + number +
                " | Unit: " + unitNumber + ", Block: " + block;
    }

    @Override
    public String checkRentalStatus() {
        if (isRented) {
            return "Apartment unit " + unitNumber + " in building " + number + " is rented.";
        } else {
            return "Apartment unit " + unitNumber + " in building " + number + " is available.";
        }


    }

}