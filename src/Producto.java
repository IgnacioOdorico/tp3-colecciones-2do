import java.util.Objects;

public class Producto {
    private String cod;
    private String descripcion;


    public String getCod() {
        return cod;
    }

    public void setCod(String cod) {
        this.cod = cod;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }


    public Producto(String cod, String descripcion) {
        this.cod = cod;
        this.descripcion = descripcion;
    }

    public Producto() {
    }


    @Override
    public String toString() {
        return "Producto{" +
                "cod='" + cod + '\'' +
                ", descripcion='" + descripcion + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Producto producto)) return false;
        return Objects.equals(cod, producto.cod);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(cod);
    }
}
