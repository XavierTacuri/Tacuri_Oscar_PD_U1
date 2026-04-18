/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ups.edu.main;

import java.util.List;
import java.util.Scanner;

import ups.edu.entities.Categoria;
import ups.edu.entities.Producto;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import ups.edu.controllers.ProductoJpaController;

/**
 *
 * @author Xavier Tacuri
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("ups.edu_Tacuri_Oscar_PD_U1_jar_1.0-SNAPSHOTPU");
        ProductoJpaController productoController = new ProductoJpaController(emf);

        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n===== MENU OPTICA =====");
            System.out.println("1. Crear producto");
            System.out.println("2. Listar productos");
            System.out.println("3. Buscar producto");
            System.out.println("4. Actualizar producto");
            System.out.println("5. Eliminar producto");
            System.out.println("6. Salir");
            System.out.print("Seleccione: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                // CREATE
                case 1:
                    try {
                        Producto p = new Producto();
                        Categoria c = new Categoria();

                        System.out.print("ID Producto: ");
                        p.setIdPr(sc.nextInt());
                        sc.nextLine();

                        System.out.print("Marca: ");
                        p.setMarcaPr(sc.nextLine());

                        System.out.print("Modelo: ");
                        p.setModeloPr(sc.nextLine());

                        System.out.print("Cantidad: ");
                        p.setCantidadPr(sc.nextInt());

                        System.out.print("Precio: ");
                        p.setPrecioPr(sc.nextBigDecimal());
                        sc.nextLine();

                        System.out.print("Color: ");
                        p.setColorPr(sc.nextLine());

                        System.out.print("Material: ");
                        p.setMaterialPr(sc.nextLine());

                        System.out.print("ID Categoria: ");
                        c.setIdCat(sc.nextInt());
                        sc.nextLine();

                        p.setIdCat(c);

                        productoController.create(p);
                        System.out.println("✅ Producto creado");

                    } catch (Exception e) {
                        System.out.println("❌ Error: " + e.getMessage());
                    }
                    break;

                // READ (LISTAR)
                case 2:
                    List<Producto> lista = productoController.findProductoEntities();

                    if (lista.isEmpty()) {
                        System.out.println("No hay productos");
                    } else {
                        for (Producto p : lista) {
                            
                            System.out.println("\n--- PRODUCTO ---");
                            
                            System.out.println("ID: " + p.getIdPr());
                            if (p.getIdCat() != null) {
                                System.out.println("Categoria : " + p.getIdCat().getNombreCat());
                            }
                            System.out.println("Marca: " + p.getMarcaPr());
                            System.out.println("Modelo: " + p.getModeloPr());
                            System.out.println("Cantidad: " + p.getCantidadPr());
                            System.out.println("Precio: " + p.getPrecioPr());
                            System.out.println("Color: " + p.getColorPr());
                            System.out.println("Material: " + p.getMaterialPr());

                            
                        }
                    }
                    break;

                // READ (BUSCAR)
                case 3:
                    System.out.print("Ingrese ID: ");
                    int idBuscar = sc.nextInt();
                    sc.nextLine();

                    Producto encontrado = productoController.findProducto(idBuscar);

                    if (encontrado != null) {
                        System.out.println("Producto encontrado:");
                        System.out.println("Marca: " + encontrado.getMarcaPr());
                        System.out.println("Modelo: " + encontrado.getModeloPr());
                    } else {
                        System.out.println("❌ No existe");
                    }
                    break;

                // UPDATE
                case 4:
                    try {
                        System.out.print("ID a actualizar: ");
                        int idAct = sc.nextInt();
                        sc.nextLine();

                        Producto p = productoController.findProducto(idAct);

                        if (p != null) {
                            System.out.print("Nuevo precio: ");
                            p.setPrecioPr(sc.nextBigDecimal());

                            System.out.print("Nueva cantidad: ");
                            p.setCantidadPr(sc.nextInt());
                            sc.nextLine();

                            productoController.edit(p);
                            System.out.println("✅ Actualizado");
                        } else {
                            System.out.println("❌ No encontrado");
                        }

                    } catch (Exception e) {
                        System.out.println("❌ Error: " + e.getMessage());
                    }
                    break;

                // DELETE
                case 5:
                    try {
                        System.out.print("ID a eliminar: ");
                        int idDel = sc.nextInt();
                        sc.nextLine();

                        productoController.destroy(idDel);
                        System.out.println("🗑 Eliminado");

                    } catch (Exception e) {
                        System.out.println("❌ Error: " + e.getMessage());
                    }
                    break;

                case 6:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("❌ Opción inválida");
            }

        } while (opcion != 6);

        emf.close();
        sc.close();
    }
}
