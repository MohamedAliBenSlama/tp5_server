package service;

import java.util.ArrayList;
import java.util.List;

import corbaBanque.Compte;
import corbaBanque.IBanqueRemotePOA;

public class BanqueImpl extends IBanqueRemotePOA {
    private List<Compte> comptes = new ArrayList<>();
    @Override
    public double conversion (float mt){
        return mt*3.3;
    }
    @Override
public void creerCompte (corbaBanque.Compte cpte){
        comptes.add(cpte);
        System.out.println("Compte cree avec code: " + cpte.code + " et solde: " + cpte.solde);

    }
    @Override
    public void verser (float mt, int code){
        for (Compte compte : comptes) {
            if (compte.code == code) {
                compte.solde += mt;
                System.out.println("Versement de " + mt + " effectue sur le compte " + code + ". Nouveau solde: " + compte.solde);
                return;
            }
        }
    }
    @Override
    public void retirer (float mt, int code){
        for (Compte compte : comptes) {
            if (compte.code == code) {
                if (compte.solde >= mt) {
                    compte.solde -= mt;
                    System.out.println("Retrait de " + mt + " effectue sur le compte " + code + ". Nouveau solde: " + compte.solde);
                } else {
                    System.out.println("Fonds insuffisants pour le retrait de " + mt + " sur le compte " + code);
                }
                return;
            }
        }
    }
    @Override
    public corbaBanque.Compte getCompte (int code){
        for (Compte compte : comptes) {
            if (compte.code == code) {
                return compte;
            }
        }
        System.out.println("Compte avec le code " + code + " non trouve.");
        return null;
    }
    @Override
    public corbaBanque.Compte[] getComptes (){
        

        return comptes.toArray(new Compte[0]);
    }
}
