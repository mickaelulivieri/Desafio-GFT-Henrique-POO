package Corretora_imobiliaria;
import Corretora_imobiliaria.exception.InvalidValueException;
import Corretora_imobiliaria.model.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private final List<Property> propertyList = new ArrayList<>();
    private final List<Owner> ownerList = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);

    private Property findProperty(int number) {
        for (Property p : propertyList) {
            if (p.getNumber() == number) {
                return p;
            }
        }
        return null;
    }

    private Owner findOwner(String name) {
        for (Owner o : ownerList) {
            if (o.getName().equalsIgnoreCase(name)) {
                return o;
            }
        }
        return null;
    }

    // 1 REGISTER PROPERTY
    public void registerProperty() {
        try {
            System.out.println("\n--- REGISTER PROPERTY ---");

            scanner.nextLine();
            System.out.print("Owner Name (must be registered): ");
            String ownerName = scanner.nextLine();
            Owner owner = findOwner(ownerName);

            if (owner == null) {
                System.err.println("Error: Owner not found. Please register the owner first (Option 1).");
                return;
            }

            System.out.print("Address: ");
            String address = scanner.nextLine();
            System.out.print("Building/Street Number: ");
            int number = scanner.nextInt();
            System.out.print("Total Market Value ($): ");
            double totalValue = scanner.nextDouble();
            scanner.nextLine();

            System.out.println("Type (1: House, 2: Apartment):");
            int type = scanner.nextInt();

            Property newProperty = null;

            if (type == 1) {
                newProperty = new House(address, number, totalValue, owner);
            } else if (type == 2) {
                System.out.print("Unit Number: ");
                int unitNumber = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Block: ");
                String block = scanner.nextLine();
                newProperty = new Apartment(address, number, unitNumber, block, totalValue, owner);
            } else {
                System.err.println("Invalid property type.");
                return;
            }

            propertyList.add(newProperty);
            owner.addProperty(newProperty);
            System.out.println("Property registered! Monthly Rent: " + String.format("$%.2f", newProperty.getRentValue()));

        } catch (InvalidValueException e) {
            System.err.println("Validation Error: " + e.getMessage());
            scanner.nextLine();
        } catch (java.util.InputMismatchException e) {
            System.err.println("Input Error. Please enter correct numerical data.");
            scanner.nextLine();
        } catch (Exception e) {
            System.err.println("An unexpected error occurred: " + e.getMessage());
            scanner.nextLine();
        }
    }

    // 2. MANAGE OWNER
    public void manageOwner() {
        try {
            scanner.nextLine();
            System.out.println("\n--- MANAGE OWNER ---");
            System.out.print("Owner Name: ");
            String name = scanner.nextLine();

            Owner existingOwner = findOwner(name);

            if (existingOwner == null) { // REGISTER
                System.out.print("Phone: ");
                String phone = scanner.nextLine();
                System.out.print("CPF: ");
                String cpf = scanner.nextLine();

                Owner newOwner = new Owner(name, phone, cpf);
                ownerList.add(newOwner);
                System.out.println("Owner '" + name + "' registered successfully!");
            } else { // DELETE Logic
                System.out.println("Owner already exists. Portfolio size: " + existingOwner.getProperties().size());

                System.out.print("Delete Owner? (Y/N): ");
                String deleteOption = scanner.nextLine();

                if (deleteOption.equalsIgnoreCase("Y")) {
                    if (existingOwner.getProperties().isEmpty()) {
                        ownerList.remove(existingOwner);
                        System.out.println("Owner deleted.");
                    } else {
                        System.err.println("ERROR: Cannot delete. Owner still has properties.");
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Error managing owner.");
            scanner.nextLine();
        }
    }

    // 3. DELETE PROPERTY
    public void deleteProperty() {
        try {
            System.out.println("\n--- DELETE PROPERTY ---");
            System.out.print("Enter Property Number to delete: ");
            int number = scanner.nextInt();
            scanner.nextLine();

            Property propertyToRemove = null;
            boolean found = false;

            for (int i = propertyList.size() - 1; i >= 0; i--) {
                Property p = propertyList.get(i);

                if (p.getNumber() == number) {
                    propertyToRemove = p;
                    propertyList.remove(i);
                    found = true;
                    break;
                }
            }

            if (found) {
                propertyToRemove.getOwner().removeProperty(propertyToRemove);
                System.out.println("Property Num " + number + " deleted successfully.");
            } else {
                System.err.println("Property not found.");
            }
        } catch (Exception e) {
            System.err.println("Error deleting property.");
            scanner.nextLine();
        }
    }

    // 4. RENT / UNRENT PROPERTY
    public void rentOrUnrentProperty() {
        try {
            System.out.println("\n--- RENTAL OPERATIONS ---");
            scanner.nextLine();

            System.out.print("Enter Owner Name: ");
            String ownerName = scanner.nextLine();
            Owner owner = findOwner(ownerName);

            if (owner == null) {
                System.err.println("Error: Owner not found.");
                return;
            }

            System.out.println("\n--- PROPERTIES FOR " + owner.getName() + " ---");
            for (Property p : owner.getProperties()) {
                String status = p.checkRentalStatus();
                String tenantInfo = "";

                if (p.getIsRented()) {
                    RentalContract contract = p.getCurrentContract();
                    if (contract != null) {
                        tenantInfo = " (Rented by: " + contract.getTenant().getName() + ")";
                    }
                }

                System.out.println("ID: " + p.getNumber() + " | Type: " + p.getClass().getSimpleName() + " | Status: " + status + tenantInfo);
            }

            System.out.print("\nEnter the ID number of the property to operate on: ");
            int number = scanner.nextInt();
            scanner.nextLine();

            Property property = findProperty(number);

            if (property == null || property.getOwner() != owner) {
                System.err.println("Error: Invalid ID or property does not belong to this owner.");
                return;
            }

            System.out.println("\nProperty " + number + " found. Status: " + property.checkRentalStatus());
            System.out.println("1. Rent | 2. Unrent");
            System.out.print("Select option: ");
            int option = scanner.nextInt();
            scanner.nextLine();

            if (option == 1) { // RENT
                if (property.getIsRented()) {

                    RentalContract contract = property.getCurrentContract();
                    String tenantName = "Unknown";
                    if (contract != null && contract.getTenant() != null) {
                        tenantName = contract.getTenant().getName();
                    }

                    System.err.println("Error: Property is already rented by " + tenantName + ".");
                    return;
                }

                System.out.print("Tenant Name: ");
                String tName = scanner.nextLine();

                System.out.print("Tenant Phone: ");
                String tPhone = scanner.nextLine();

                Tenant newTenant = new Tenant(tName, tPhone, "N/A");

                System.out.print("Duration (months): ");
                int durationMonths = scanner.nextInt();
                scanner.nextLine();

                RentalContract contract = new RentalContract(newTenant, property, durationMonths);
                property.rent(contract);

                System.out.println("Rented successfully!");
                System.out.println(contract.getContractDetails());

            } else if (option == 2) { // UNRENT
                property.unrent();
                System.out.println("Property is now available. Contract terminated.");
            } else {
                System.err.println("Invalid option.");
            }
        } catch (Exception e) {
            System.err.println("Error during rental operation.");
            scanner.nextLine();
        }
    }

    // 5. LIST ALL PROPERTIES
    public void listAllProperties() {
        System.out.println("\n--- ALL REGISTERED PROPERTIES (" + propertyList.size() + ") ---");
        if (propertyList.isEmpty()) {
            System.out.println("No properties registered.");
            return;
        }

        for (Property p : propertyList) {
            System.out.println("\n------------------------------");
            System.out.println("Type: " + p.getClass().getSimpleName() + " | Num: " + p.getNumber());
            System.out.println("  Address: " + p.getFormattedAddress());
            System.out.println("  Status: " + p.checkRentalStatus());
            System.out.println("  Owner: " + p.getOwner().getName());
        }
    }


    // MAIN METHOD (MENU LOOP)
    public static void main(String[] args) {
        Main manager = new Main();
        int option = -1;

        do {
            System.out.println("\n=====================================");
            System.out.println("| REAL ESTATE BROKERAGE SYSTEM |");
            System.out.println("=====================================");
            System.out.println("1. Manage Owner (Register/Delete)");
            System.out.println("2. Register Property");
            System.out.println("3. Delete Property");
            System.out.println("4. Rent / Unrent Property");
            System.out.println("5. List All Properties");
            System.out.println("0. Exit");
            System.out.print("Select an option: ");

            try {
                option = manager.scanner.nextInt();
            } catch (java.util.InputMismatchException e) {
                System.err.println("Invalid option. Please enter a number.");
                manager.scanner.nextLine();
                option = -1;
                continue;
            }

            switch (option) {
                case 1: manager.manageOwner(); break;
                case 2: manager.registerProperty(); break;
                case 3: manager.deleteProperty(); break;
                case 4: manager.rentOrUnrentProperty(); break;
                case 5: manager.listAllProperties(); break;
                case 0:
                    System.out.println("Shutting down system. Goodbye!");
                    manager.scanner.close();
                    break;
                default:
                    System.err.println("Option not recognized. Try again.");
            }
        } while (option != 0);
    }
}