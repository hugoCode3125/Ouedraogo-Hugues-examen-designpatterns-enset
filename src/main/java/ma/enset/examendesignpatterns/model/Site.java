package ma.enset.examendesignpatterns.model;

public class Site {

    public enum Type {
        DEPOT,
        CENTRE_TRI,
        POINT_RELAIS
    }

    private final String code;
    private final String nom;
    private final Type type;

    public Site(String code, String nom, Type type) {
        if (code == null || code.isBlank())
            throw new IllegalArgumentException("Code obligatoire");

        if (nom == null || nom.isBlank())
            throw new IllegalArgumentException("Nom obligatoire");

        this.code = code;
        this.nom = nom;
        this.type = java.util.Objects.requireNonNull(type);
    }

    public String getCode() {
        return code;
    }

    public String getNom() {
        return nom;
    }

    public Type getType() {
        return type;
    }

    @Override
    public String toString() {
        return code + " - " + nom + " (" + type + ")";
    }
}