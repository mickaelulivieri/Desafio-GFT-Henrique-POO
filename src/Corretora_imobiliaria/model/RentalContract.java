package Corretora_imobiliaria.model;

import java.time.LocalDate;

public class RentalContract {

    private Tenant tenant;
    private Property property;
    private LocalDate startDate;
    private int durationMonths;
    private double monthlyRent;
    private double totalContractValue;

    public RentalContract(Tenant tenant, Property property, int durationMonths) {
        this.tenant = tenant;
        this.property = property;
        this.durationMonths = durationMonths;
        this.startDate = LocalDate.now();

        this.monthlyRent = property.getRentValue();
        this.totalContractValue = property.calculateRent(durationMonths);
    }

    public LocalDate getEndDate() {
        return startDate.plusMonths(durationMonths);
    }

    public String getContractDetails() {
        return "--- Contract Details ---" +
                "\n  Property: " + property.getFormattedAddress() +
                "\n  Tenant: " + tenant.getName() + " (Phone: " + tenant.getPhone() + ")" +
                "\n  Start Date: " + startDate +
                "\n  End Date (Estimate): " + getEndDate() +
                "\n  Duration: " + durationMonths + " months" +
                "\n  Monthly Rent: $ " + String.format("%.2f", monthlyRent) +
                "\n  Total Value: $ " + String.format("%.2f", totalContractValue);
    }

    public Tenant getTenant() {
        return tenant;
    }

    public Property getProperty() {
        return property;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public int getDurationMonths() {
        return durationMonths;
    }


    public double getMonthlyRent() {
        return monthlyRent;
    }

    public double getTotalContractValue() {
        return totalContractValue;
    }


}