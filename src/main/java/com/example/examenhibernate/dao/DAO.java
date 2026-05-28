package com.example.examenhibernate.dao;

import com.example.examenhibernate.entidades.Clientes;
import com.example.examenhibernate.entidades.Pedidos;
import com.example.examenhibernate.entidades.Productos;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;

public class DAO {

    private EntityManagerFactory emf;
    private EntityManager em;

    public DAO() {

        emf = Persistence.createEntityManagerFactory("default");
        em = emf.createEntityManager();

    }
    public Clientes buscarClientePorId(int id) {
        return em.find(Clientes.class, id);
    }
    public Productos buscarProductoPorId(int id) {
        return em.find(Productos.class, id);
    }
    public void insertarPedido(Pedidos pedido) {
        em.getTransaction().begin();

        try {
            em.persist(pedido);
            em.getTransaction().commit();
            System.out.println("Pedido insertado correctamente");

        } catch (Exception e) {
            em.getTransaction().rollback();
            System.out.println("Error al insertar pedido");

        }

    }

    public List<Pedidos> pedidosPorEstado(String estado) {
        return em.createQuery(
                        "FROM Pedidos WHERE estado = :estado",
                        Pedidos.class
                )
                .setParameter("estado", estado)
                .getResultList();
    }
    public void borrarProducto(int idProducto) {

        Productos producto = em.find(Productos.class, idProducto);

        if (producto == null) {
            System.out.println("Producto no encontrado");
            return;
        }

        em.getTransaction().begin();

        try {
            em.remove(producto);
            em.getTransaction().commit();
            System.out.println("Producto borrado correctamente");

        } catch (Exception e) {
            em.getTransaction().rollback();
            System.out.println("Error al borrar producto. Puede que tenga pedidos asociados.");
        }
    }
    public List<Pedidos> pedidosDeCliente(int idCliente) {
        return em.createQuery(
                        "FROM Pedidos WHERE idCliente = :id",
                        Pedidos.class
                )
                .setParameter("id", idCliente)
                .getResultList();

    }

    public List<Object[]> numeroPedidosPorCliente() {
        return em.createQuery(
                "SELECT idCliente, COUNT(*) " +
                        "FROM Pedidos " +
                        "GROUP BY idCliente",
                Object[].class
        ).getResultList();

    }
    public List<Object[]> totalGastadoClientes() {
        return em.createQuery(
                "SELECT p.idCliente, " +
                        "SUM(pr.precio * p.cantidad) " +
                        "FROM Pedidos p, Productos pr " +
                        "WHERE p.idProducto = pr.idProducto " +
                        "GROUP BY p.idCliente",
                Object[].class
        ).getResultList();

    }

    // MOSTRAR CLIENTES
    public List<Clientes> mostrarClientes() {
        return em.createQuery(
                "FROM Clientes",
                Clientes.class
        ).getResultList();

    }

    // MOSTRAR PRODUCTOS
    public List<Productos> mostrarProductos() {
        return em.createQuery(
                "FROM Productos",
                Productos.class
        ).getResultList();

    }

    // MOSTRAR PEDIDOS
    public List<Pedidos> mostrarPedidos() {
        return em.createQuery(
                "FROM Pedidos",
                Pedidos.class
        ).getResultList();

    }

    // INSERTAR CLIENTE
    public void insertarCliente(Clientes cliente) {
        em.getTransaction().begin();

        try {

            em.persist(cliente);

            em.getTransaction().commit();

            System.out.println("Cliente insertado correctamente");

        } catch (Exception e) {

            em.getTransaction().rollback();

            System.out.println("Error al insertar cliente");

        }

    }

}
