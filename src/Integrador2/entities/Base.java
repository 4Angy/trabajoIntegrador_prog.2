package Integrador2.entities;

import java.time.LocalDateTime;

public class Base {

    protected Long id;
    protected boolean eliminado;
    protected LocalDateTime cratedAt;

    //constructores
    public Base() {
    }

    public Base(Long id, boolean eliminado, LocalDateTime cratedAt) {
        this.id = id;
        this.eliminado = eliminado;
        this.cratedAt = cratedAt;
    }

    //getters y setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getCratedAt() {
        return cratedAt;
    }

    public void setCratedAt(LocalDateTime cratedAt) {
        this.cratedAt = cratedAt;
    }

    public boolean isEliminado() {
        return eliminado;
    }

    public void setEliminado(boolean eliminado) {
        this.eliminado = eliminado;
    }
}
