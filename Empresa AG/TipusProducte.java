public class TipusProducte {

    private String nom;
    private int codiIdentificador;
    private double preu;
    private int estoc;
    private boolean aLaVenda;

    public TipusProducte(String nom, int codiIdentificador, double preu, int estoc, boolean aLaVenda) {
        this.nom = nom;
        this.codiIdentificador = codiIdentificador;
        this.preu = preu;
        this.estoc = estoc;
        this.aLaVenda = aLaVenda;
    }
}
