package model;

public record Adress(String cep, String logradouro, String localidade, String bairro, String uf, String complemento) {

    @Override
    public String toString() {
        return "Cep: " + cep + "\n"
                + "Logradouro: " + logradouro + "\n"
                + "Localidade: " + localidade + "\n"
                + "Bairro: " + bairro + "\n"
                + "UF: " + uf + "\n"
                + "Complemento: " + complemento + "\n";
    }
}
