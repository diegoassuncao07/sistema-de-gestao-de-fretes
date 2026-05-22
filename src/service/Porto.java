package service;

import abstracts.Mercadoria;
import interfaces.Transportavel;

import java.util.ArrayList;

public class Porto {
    private ArrayList<Transportavel> inventario;

    public Porto(){
        this.inventario = new ArrayList<>();
    }

    public void adicionarCarga(Transportavel t){
        this.inventario.add(t);
    }

    public void gerarRelatorio(){
        for(Transportavel carga : inventario){
            carga.despachar();
            if(carga instanceof Mercadoria){
                Mercadoria m = (Mercadoria) carga;
                m.verificarSeguranca();
            }
            System.out.println(carga.toString());
            System.out.println("Valor do frete: R$" + carga.calcularFrete());
        }
    }
}
