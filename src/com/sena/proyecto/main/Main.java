package com.sena.proyecto.main;

import com.sena.proyecto.dao.UsuarioDAOImpl;
import com.sena.proyecto.model.Usuario;

public class Main {
    public static void main(String[] args) {
        UsuarioDAOImpl dao = new UsuarioDAOImpl();
        System.out.println("=== MODULO DE PANTALLA E INGRESO DE USUARIO ===");

        Usuario nuevo = new Usuario("Carlos Mendoza", "carlos@example.com", "CLIENTE", "ACTIVO");
        if (dao.registrarUsuario(nuevo)) {
            System.out.println("Usuario registrado exitosamente.");
        }

        System.out.println("\n--- Lista de Usuarios Registrados ---");
        dao.listarUsuarios().forEach(u -> 
            System.out.println("ID: " + u.getIdUsuario() + " | Nombre: " + u.getNombre() + " | Correo: " + u.getCorreo() + " | Tipo: " + u.getTipoUsuario() + " | Estado: " + u.getEstado())
        );

        System.out.println("\n--- Verificacion de Ingreso ---");
        Usuario buscado = dao.buscarPorCorreo("carlos@example.com");
        if (buscado != null) {
            System.out.println("Ingreso autorizado para: " + buscado.getNombre() + " (" + buscado.getTipoUsuario() + ")");
        }

        Usuario editar = new Usuario(1, "Carlos A. Mendoza", "carlos.mendoza@sena.edu.co", "ADMINISTRADOR", "ACTIVO");
        if (dao.actualizarUsuario(editar)) {
            System.out.println("\nDatos del usuario actualizados.");
        }
    }
}
