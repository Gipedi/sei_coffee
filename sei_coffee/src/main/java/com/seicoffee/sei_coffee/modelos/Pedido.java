package com.seicoffee.sei_coffee.modelos;


import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;


@Entity
@Table(name = "pedidos")
public class Pedido {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPedido;


    private LocalDate fecha;
    private String tipoEntrega; // LOCAL
    private String estado;      // PENDIENTE / PREPARADO / ENTREGADO
   
    // CAMPOS PARA EL FORMULARIO DE CHECKOUT
    private String nombreCliente;
    private String telefono;
    private String email;
    private String indicaciones;
    private String horaRecogida;


    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private Usuario usuario; // Puede ser null si el cliente no está registrado


    // CascadeType.ALL permite que al guardar el Pedido se guarden sus DetallePedido automáticamente
    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL)
    private List<DetallePedido> detalles;


    // Constructor vacío
    public Pedido() {
    }


    // Constructor completo
    public Pedido(Long idPedido, LocalDate fecha, String tipoEntrega, String estado,
                String nombreCliente, String telefono, String email, String indicaciones,
                String horaRecogida, Usuario usuario, List<DetallePedido> detalles) {
        this.idPedido = idPedido;
        this.fecha = fecha;
        this.tipoEntrega = tipoEntrega;
        this.estado = estado;
        this.nombreCliente = nombreCliente;
        this.telefono = telefono;
        this.email = email;
        this.indicaciones = indicaciones;
        this.horaRecogida = horaRecogida;
        this.usuario = usuario;
        this.detalles = detalles;
    }


    // --- GETTERS Y SETTERS ---


    public Long getIdPedido() {
        return idPedido;
    }


    public void setIdPedido(Long idPedido) {
        this.idPedido = idPedido;
    }


    public LocalDate getFecha() {
        return fecha;
    }


    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }


    public String getTipoEntrega() {
        return tipoEntrega;
    }


    public void setTipoEntrega(String tipoEntrega) {
        this.tipoEntrega = tipoEntrega;
    }


    public String getEstado() {
        return estado;
    }


    public void setEstado(String estado) {
        this.estado = estado;
    }


    public String getNombreCliente() {
        return nombreCliente;
    }


    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }


    public String getTelefono() {
        return telefono;
    }


    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }


    public String getEmail() {
        return email;
    }


    public void setEmail(String email) {
        this.email = email;
    }


    public String getIndicaciones() {
        return indicaciones;
    }


    public void setIndicaciones(String indicaciones) {
        this.indicaciones = indicaciones;
    }


    public String getHoraRecogida() {
        return horaRecogida;
    }


    public void setHoraRecogida(String horaRecogida) {
        this.horaRecogida = horaRecogida;
    }


    public Usuario getUsuario() {
        return usuario;
    }


    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }


    public List<DetallePedido> getDetalles() {
        return detalles;
    }


    public void setDetalles(List<DetallePedido> detalles) {
        this.detalles = detalles;
    }
}