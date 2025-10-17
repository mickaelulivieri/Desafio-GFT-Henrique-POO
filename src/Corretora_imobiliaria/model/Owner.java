package Corretora_imobiliaria.model;

import java.util.ArrayList;
import java.util.List;

public class Owner {
    private String name;
    private String phone;
    private String cpf;
    private List<Property> properties;

    public Owner(String name, String phone, String cpf) {
        this.name = name;
        this.phone = phone;
        this.cpf = cpf;
        this.properties = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getCpf() {
        return cpf;
    }

    public String contactInfo() {
        return "Owner: " + name + " | Phone: " + phone;
    }

    public void addProperty(Property property) {
        this.properties.add(property);
    }

    public void removeProperty(Property property) {
        this.properties.remove(property);
    }

    public List<Property> getProperties() {
        return properties;
    }
}