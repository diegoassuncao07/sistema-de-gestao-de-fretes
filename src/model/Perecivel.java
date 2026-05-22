package model;

import abstracts.Mercadoria;
import interfaces.Transportavel;

public class Perecivel extends Mercadoria implements Transportavel {
    public Perecivel(String descricao, double pesoKg) {
        super(descricao, pesoKg);
    }

    @Override
    public double calcularFrete() {
        return pesoKg * 25;
    }

    @Override
    public void despachar() {
        System.out.println("Colocando " + descricao + " em container refrigerado.");
    }

    @Override
    public boolean verificarSeguranca() {
        System.out.println("Produtos colocados em refrigeração.");
        return true;
    }

    @Override
    public String toString() {
        return super.toString() + " | Categoria: Perecível.";
    }
}
