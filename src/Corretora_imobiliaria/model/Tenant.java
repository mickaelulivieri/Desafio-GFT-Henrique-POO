package Corretora_imobiliaria.model;

public class Tenant {
    private String name;
    private String phone;
    private String cpf;

    public Tenant(String name, String phone, String cpf) {
        this.name = name;
        this.phone = phone;
        this.cpf = cpf;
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
        return "Tenant: " + name + " | Phone: " + phone;
    }
}
