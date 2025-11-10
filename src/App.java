import service.CepService;

public class App {
    public static void main(String[] args) {
        CepService cepService = new CepService();

        System.out.println(cepService.searchCep("68909842"));
    }
}
