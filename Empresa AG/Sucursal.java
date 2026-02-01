public class Sucursal {

    private String nom;
    private String adreca;
    private String telefon;
    private String email;

    public Sucursal(String nom, String adreca, String telefon, String email) {
        this.nom = nom;
        this.adreca = adreca;
        this.telefon = telefon;
        this.email = email;
    }

    public void descansa(Transportista t) {
    }

    public void treballa(Transportista t) {
    }

    public void altaClient(Client c) {
    }

    public void baixaClient(Client c) {
    }

    public void altaEncarrec(Client c, Transportista t, Encarrec e) {

    }

    public void anulLaEncarrec(Encarrec e) {
     
    }
}
