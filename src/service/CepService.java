package service;

import model.Adress;

public class CepService {
    private final ApiService apiService = new ApiService();

    public Adress searchCep(String cep) {
        if (cep == null || cep.isEmpty()) {
            System.out.println("Invalid cep.");
            return null;
        }
        return apiService.getResponse(cep);
    }



}
