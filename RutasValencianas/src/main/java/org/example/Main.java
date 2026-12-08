package org.example;

import jakarta.persistence.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class Main {
    public static void main(String[] args) {


        Path path = Paths.get("/bd");
        try {
            Files.createDirectories(path);
        } catch (IOException e) {
            throw new RuntimeException(e);
            //Lo he metido en un try-catch, no sé si querrías que se lanzase en el void main, que luego en el último requisito de calidad lo pone
        }

        try {
            EntityManagerFactory emf = Persistence.createEntityManagerFactory("excursion-unit");
            EntityManager em = emf.createEntityManager();
            EntityTransaction tx = em.getTransaction();


            //Insertar valores
            enTransaccion(em , () -> {
                Excursion excursion1 = new Excursion("Albufera", 4, 35.0, "fácil", new PuntoEncuentro("Puerto de Catarroja, 1", "Valencia", "46001"));
                Excursion excursion2 = new Excursion("Sierra Calderona", 6, 55.0, "media", new PuntoEncuentro("Plaza Mayor, 2", "Serra", "46118"));
                Excursion excursion3 = new Excursion("Montgo", 5, 70.0, "media", new PuntoEncuentro("Calle del Parque, 3", "Denia", "03700"));
                Excursion excursion4 = new Excursion("Ruta de la plata", 2, 20.0, "fácil", new PuntoEncuentro("Paseo Marítimo, 4", "Valencia", "46011"));

                em.persist(excursion1);
                em.persist(excursion2);
                em.persist(excursion3);
                em.persist(excursion4);


            });

            em.clear();

            //Buscamos la entidad excursion Albufera
            enTransaccion(em , () -> {
                TypedQuery<Long> query = em.createQuery("SELECT e.id FROM Excursion e WHERE e.nombre = 'Albufera'", Long.class);

                //Lo de mostrar la id lo habia hecho aqui abajo pero como tenía que hacer después un em.clear(), pues lo he dejado arriba cuando he persistido las entidades excursion
                Excursion buscarExcursion = em.find(Excursion.class, query.getSingleResult());

                if (buscarExcursion == null) {
                    throw new IllegalArgumentException("El excursion existe en el sistema");
                }

                System.out.println("\nMostrando el ID asociado a la excursión Albufera: " + buscarExcursion.getId());



                buscarExcursion.setPrecio(40.0);

                em.merge(buscarExcursion);
            });

            //Volvemos a buscar y mostramos el nuevo precio
            enTransaccion(em , () -> {
                TypedQuery<Long> query = em.createQuery("SELECT e.id FROM Excursion e WHERE e.nombre = 'Albufera'", Long.class);

                Excursion buscarExcursion = em.find(Excursion.class, query.getSingleResult());

                if (buscarExcursion == null) {
                    throw new IllegalArgumentException("La excursion existe en el sistema");
                }
                System.out.println("\nNuevo precio de la excursión de Albufera: " + buscarExcursion.getPrecio()+"\n");


            });

            enTransaccion(em , () -> {String titulo = "Excursiones ordenadas por precio descendente";

                String sql = "SELECT e FROM Excursion e ORDER BY e.precio DESC";

                List<Excursion> exPrecioDesc = em.createQuery(sql, Excursion.class).getResultList();

                mostrar(titulo, exPrecioDesc);

                // Voy a hacerlo directamnente con la Query que he visto que si no, no voy a poder hacer no de los parámetros nombrados.

//            List<Excursion> excursions = em.createQuery("SELECT e FROM Excursion e", Excursion.class).getResultList();
//
//            excursions.stream()
//                    .sorted(Comparator.comparingDouble(e -> e.getPrecio()))
//                    .forEach(System.out::println);

                String titulo2 = "Excursiones con precio mayor o igual a 50 €";

                String sql2 = "SELECT e FROM Excursion e WHERE e.precio >= :precioMinimo";

                List<Excursion> exPrecio50 = em.createQuery(sql2, Excursion.class)
                        .setParameter("precioMinimo", 50.0)
                        .getResultList();

                mostrar(titulo2, exPrecio50);


//            excursions.stream()
//                    .filter(e -> e.getPrecio() >= 50)
//                    .forEach(System.out::println);

                String titulo3 = "Excursiones cuyo punto de encuentro esté en Valencia, ordenadas por nombre";

                String sql3 = "SELECT e FROM Excursion e WHERE e.puntoEncuentro.localidad = :localidad ORDER BY e.nombre ASC";

                List<Excursion> excursionValencia = em.createQuery(sql3, Excursion.class)
                        .setParameter("localidad", "Valencia")
                        .getResultList();

                mostrar(titulo3, excursionValencia);
            });

            em.close();
            emf.close();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    private static void mostrar(String titulo, List<Excursion> excursiones) {
        System.out.printf("=== %s (%d resultados) ===%n", titulo, excursiones.size());
        excursiones.forEach(e -> System.out.printf("\t- %s%n", e));
        //He necesitado ayuda para poder hacer lo del printf
    }

    //Esto lo he tenido que ir aprendiendo sobre la marcha porque no tenía ni idea de que se podía hacer así, me refiero a la parte del Runnable
    //Lo de encapsular la transaccion en un metodo auxiliar ya lo habia hecho antes
    private static void enTransaccion(EntityManager em, Runnable rn){
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            //Aquí dentro irá toda la parte de la operación / bloque de código
            rn.run();
            //Se utiliza con un lambda, () -> { bloque codigo }); como el Unit de kotlin
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
                throw new RuntimeException(e);
            }
        }
    }
}