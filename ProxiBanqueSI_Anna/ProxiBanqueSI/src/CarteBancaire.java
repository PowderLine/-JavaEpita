public class CarteBancaire {
    private String type;
    private boolean active = true;

    public CarteBancaire(String type) {
        this.type = type;
    }

    public void desactiver() {
        active = false;
    }

    public boolean isActive() {
        return active;
    }
}
