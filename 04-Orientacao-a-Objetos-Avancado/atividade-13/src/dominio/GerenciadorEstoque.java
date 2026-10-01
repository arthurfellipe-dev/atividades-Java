package dominio;

import java.util.List;

public class CalculadoraTributo {

    public static double somarImpostos(List<Tributavel> itens){
        double soma = 0;
        for(Tributavel item: itens){
            soma += item.calcularImposto();
        }
        return soma;
    }
}
