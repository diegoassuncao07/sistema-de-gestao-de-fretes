package model;

import abstracts.Mercadoria;
import interfaces.Transportavel;

public class Eletronico extends Mercadoria implements Transportavel {

    public Eletronico(String descricao, double pesoKg) {
        super(descricao, pesoKg);
    }

    @Override
    public double calcularFrete() {
        return (pesoKg * 10) + 50;
    }

    @Override
    public void despachar() {
        System.out.println("Embalando em plástico bolha e enviando " + descricao);
    }

    @Override
    public boolean verificarSeguranca() {
        System.out.println("Varredura de raio-X concluída e peso Ok");
        return true;
    }

    @Override
    public String toString() {
        return super.toString() + " | Categoria: Eletrônico.";
    }
}
