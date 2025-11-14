package com.documentacion;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;


@Slf4j
@SpringBootApplication
public class DocumentacionApplication {

    public static void main(String[] args) {

        SpringApplication.run(DocumentacionApplication.class, args);

    }

    @Bean
    public CommandLineRunner demo(){

        return args -> {

            seccionCargatosFuncional();
            seccionStremaIteracionFuncional();
            seccionStreamForEachFuncional();
            seccionStreamParallelFuncional();
            seccionFilterMapOperacionFuncional();
        };
    }

    private void seccionFilterMapOperacionFuncional() {
        log.info("manejo de operaciones con filter y map");
        List<Producto> productoList = cargaInicialProductos();

        List<Producto> productosActivos = productoList.stream()
                .filter(Producto::isActivo)
                .filter(producto -> producto.getStock() > 10)
                .toList();

        Set<String> productosNombreMayuscula = productoList.parallelStream()
                .map(Producto::getNombre)
                .map(String::toUpperCase)
                .collect(Collectors.toSet());

        List<List<String>> productoscopnSubLista =  productoList.stream()
                .limit(5)
                .map(producto -> Arrays.asList(producto.getNombre().split(" ")))
                .collect(Collectors.toList());


        Stream<String> productoscopnSubListaFlapMap = productoList.stream()
                .limit(5)
                .map(producto -> producto.getNombre().split(" "))
                .flatMap(Arrays::stream);



    }

    private void seccionStreamParallelFuncional() {
        log.info("manejo de datos lista con stream y parallel");

        List<Producto> productoList = cargaInicialProductos();

        long iniciosecuencial = System.currentTimeMillis();
        long productossecuencial =  productoList.stream()
                .filter(producto -> producto.getPrecio().compareTo(BigDecimal.valueOf(50))>0)
                .count();
        long finsecuencial = System.currentTimeMillis() - iniciosecuencial;
        log.info("tiempo en operacion secuencial cuantos {}",productossecuencial);
        log.info("tiempo en operacion secuencial con un hilo stream {}",finsecuencial);

        long inicioparallel = System.currentTimeMillis();
        long productosparallel =  productoList.parallelStream()
                .filter(producto -> producto.getPrecio().compareTo(BigDecimal.valueOf(50))>0)
                .count();
        long finparallel = System.currentTimeMillis() - inicioparallel;
        log.info("tiempo en operacion secuencial cuantos {}",productosparallel);
        log.info("tiempo en operacion secuencial con multi hilo stream {}",finparallel);
    }

    private void seccionStreamForEachFuncional() {
        log.info("manejo de datos lista con stream y foreach");

        List<Producto> productoList = cargaInicialProductos();

        // Foreach
       productoList.stream()
                .limit(3)
                .forEach(producto -> log.info("productos con foreach  -> {}",producto.getNombre()));


        //Agrupado de datos con stream
        List<String> productoStream  = productoList.stream()
                .map(Producto::getCategoria)
                .distinct()
                .toList();
        log.info("productos con categorias agrupada  stream  -> {}",productoStream);

    }

    private void seccionStremaIteracionFuncional() {
        log.info("manejo de datos lista");

        List<Producto> productoList = cargaInicialProductos();
        // Forma Tradicional -> Imperativa
        List<String> nombreProductos = new ArrayList<>();
        for(Producto producto : productoList){
            if(producto.getPrecio().compareTo(BigDecimal.valueOf(100)) > 0){
                nombreProductos.add(producto.getNombre());
            }
        }
        log.info("Productos precio > 100 imperativo usando for {}",nombreProductos);


        // Forma Funcional  ->  Declarativa
        List<String> nombreProductoStream = productoList.stream()
                .filter(producto -> BigDecimal.valueOf(100).compareTo(producto.getPrecio()) > 0)
                .map(Producto::getNombre)
                //.map(producto -> producto.getNombre())
                .collect(Collectors.toList());

        log.info("Productos stream precio > 100 declarativo usando stream {}",nombreProductoStream);


    }

    private void seccionCargatosFuncional() {

        // Forma Tradicional -> mutable
        Producto productouno = new Producto();
        productouno.setId(1L);
        productouno.setCategoria("");
        productouno.setActivo(true);
        productouno.setFechaIngreso(LocalDate.now());
        productouno.setPrecio(BigDecimal.valueOf(120000.00));
        productouno.setCategoria("");
        productouno.setNombre("");

        // Forma Funciona -> inmutable
        Producto productdos = Producto.builder()
                .id(1L)
                .activo(true)
                .categoria("")
                .nombre("")
                .fechaIngreso(LocalDate.now())
                .precio(BigDecimal.valueOf(120000.00))
                .build();


        log.info("Objeto Mutable {}",productouno);
        log.info("Objeto Inmutable {}", productdos);
        List<Producto> productoList = cargaInicialProductos();
        log.info("Productos Cargados {}",productoList.size());


    }


    private List<Producto>  cargaInicialProductos(){

    //        // Forma Tradicional -> mutable
    //        List<Producto> productoList = new ArrayList<>();
    //        productoList.add(new Producto(1L,"gafas","",BigDecimal.valueOf(12000.00),1,LocalDate.now(),true));
    //        productoList.add(new Producto(1L,"cepillo","",BigDecimal.valueOf(12000.00),1,LocalDate.now(),true));
    //        productoList.add(new Producto(1L,"cafe","",BigDecimal.valueOf(12000.00),1,LocalDate.now(),true));
    //        productoList.add(new Producto(1L,"zapato","",BigDecimal.valueOf(12000.00),1,LocalDate.now(),true));
    //        productoList.add(new Producto(1L,"balon","",BigDecimal.valueOf(12000.00),1,LocalDate.now(),true));
    //        return productoList;
    //
    //        return Arrays.asList(
    //                new Producto(1L,"gafas","",BigDecimal.valueOf(12000.00),1,LocalDate.now(),true),
    //                new Producto(1L,"cepillo","",BigDecimal.valueOf(12000.00),1,LocalDate.now(),true),
    //                new Producto(1L,"cafe","",BigDecimal.valueOf(12000.00),1,LocalDate.now(),true));
    //
    //            return Arrays.asList(
    //                    Producto.builder().id(1L).nombre("").categoria("").fechaIngreso(LocalDate.now()).activo(true).stock(1).precio(BigDecimal.valueOf(1230000.00)).build(),
    //                    Producto.builder().id(1L).nombre("").categoria("").fechaIngreso(LocalDate.now()).activo(true).stock(1).precio(BigDecimal.valueOf(1230000.00)).build(),
    //                    Producto.builder().id(1L).nombre("").categoria("").fechaIngreso(LocalDate.now()).activo(true).stock(1).precio(BigDecimal.valueOf(1230000.00)).build()
    //            );
    //
    //
    //         // Forma Tradicional -> inmutable
    //        return Stream.of(Producto.builder().id(1L).nombre("").categoria("").fechaIngreso(LocalDate.now()).activo(true).stock(1).precio(BigDecimal.valueOf(1230000.00)).build(),
    //                Producto.builder().id(1L).nombre("").categoria("").fechaIngreso(LocalDate.now()).activo(true).stock(1).precio(BigDecimal.valueOf(1230000.00)).build(),
    //                Producto.builder().id(1L).nombre("").categoria("").fechaIngreso(LocalDate.now()).activo(true).stock(1).precio(BigDecimal.valueOf(1230000.00)).build()).collect(Collectors.toList()); // jdk 8
    //        return Stream.of(Producto.builder().id(1L).nombre("").categoria("").fechaIngreso(LocalDate.now()).activo(true).stock(1).precio(BigDecimal.valueOf(1230000.00)).build(),
    //                Producto.builder().id(1L).nombre("").categoria("").fechaIngreso(LocalDate.now()).activo(true).stock(1).precio(BigDecimal.valueOf(1230000.00)).build(),
    //                Producto.builder().id(1L).nombre("").categoria("").fechaIngreso(LocalDate.now()).activo(true).stock(1).precio(BigDecimal.valueOf(1230000.00)).build()).toList(); // jdk 16 +

        return Stream.of(

                Producto.builder().id(1L).nombre("Laptop HP").categoria("Electrónica")
                        .precio(BigDecimal.valueOf(1200.00)).stock(5).fechaIngreso(LocalDate.now().minusDays(10)).activo(true).build(),
                Producto.builder().id(2L).nombre("Mouse Logitech").categoria("Accesorios")
                        .precio(BigDecimal.valueOf(25.50)).stock(50).fechaIngreso(LocalDate.now().minusDays(5)).activo(true).build(),
                Producto.builder().id(3L).nombre("Teclado Mecánico").categoria("Accesorios")
                        .precio(BigDecimal.valueOf(89.99)).stock(30).fechaIngreso(LocalDate.now().minusDays(15)).activo(true).build(),
                Producto.builder().id(4L).nombre("Monitor Samsung 27").categoria("Electrónica")
                        .precio(BigDecimal.valueOf(320.00)).stock(12).fechaIngreso(LocalDate.now().minusDays(20)).activo(true).build(),
                Producto.builder().id(5L).nombre("Smartphone Xiaomi").categoria("Electrónica")
                        .precio(BigDecimal.valueOf(450.00)).stock(8).fechaIngreso(LocalDate.now().minusDays(3)).activo(true).build(),


                Producto.builder().id(6L).nombre("Camiseta Nike").categoria("Ropa")
                        .precio(BigDecimal.valueOf(35.00)).stock(100).fechaIngreso(LocalDate.now().minusDays(30)).activo(true).build(),
                Producto.builder().id(7L).nombre("Pantalón Adidas").categoria("Ropa")
                        .precio(BigDecimal.valueOf(55.00)).stock(75).fechaIngreso(LocalDate.now().minusDays(25)).activo(true).build(),
                Producto.builder().id(8L).nombre("Zapatos Puma").categoria("Ropa")
                        .precio(BigDecimal.valueOf(120.00)).stock(40).fechaIngreso(LocalDate.now().minusDays(12)).activo(true).build(),


                Producto.builder().id(9L).nombre("Balón de Fútbol").categoria("Deportes")
                        .precio(BigDecimal.valueOf(25.00)).stock(60).fechaIngreso(LocalDate.now().minusDays(18)).activo(true).build(),
                Producto.builder().id(10L).nombre("Raqueta de Tenis").categoria("Deportes")
                        .precio(BigDecimal.valueOf(180.00)).stock(15).fechaIngreso(LocalDate.now().minusDays(8)).activo(true).build(),
                Producto.builder().id(11L).nombre("Bicicleta Mountain Bike").categoria("Deportes")
                        .precio(BigDecimal.valueOf(650.00)).stock(5).fechaIngreso(LocalDate.now().minusDays(40)).activo(true).build(),


                Producto.builder().id(12L).nombre("Cafetera Oster").categoria("Hogar")
                        .precio(BigDecimal.valueOf(75.00)).stock(25).fechaIngreso(LocalDate.now().minusDays(22)).activo(true).build(),
                Producto.builder().id(13L).nombre("Licuadora Philips").categoria("Hogar")
                        .precio(BigDecimal.valueOf(95.00)).stock(18).fechaIngreso(LocalDate.now().minusDays(14)).activo(true).build(),
                Producto.builder().id(14L).nombre("Aspiradora Xiaomi").categoria("Hogar")
                        .precio(BigDecimal.valueOf(220.00)).stock(10).fechaIngreso(LocalDate.now().minusDays(7)).activo(true).build(),


                Producto.builder().id(15L).nombre("Clean Code").categoria("Libros")
                        .precio(BigDecimal.valueOf(45.00)).stock(50).fechaIngreso(LocalDate.now().minusDays(60)).activo(true).build(),
                Producto.builder().id(16L).nombre("Effective Java").categoria("Libros")
                        .precio(BigDecimal.valueOf(52.00)).stock(35).fechaIngreso(LocalDate.now().minusDays(55)).activo(true).build(),
                Producto.builder().id(17L).nombre("Design Patterns").categoria("Libros")
                        .precio(BigDecimal.valueOf(48.00)).stock(28).fechaIngreso(LocalDate.now().minusDays(45)).activo(true).build(),


                Producto.builder().id(18L).nombre("Tablet descontinuada").categoria("Electrónica")
                        .precio(BigDecimal.valueOf(150.00)).stock(0).fechaIngreso(LocalDate.now().minusDays(200)).activo(false).build(),
                Producto.builder().id(19L).nombre("Auriculares Bluetooth").categoria("Accesorios")
                        .precio(BigDecimal.valueOf(65.00)).stock(3).fechaIngreso(LocalDate.now().minusDays(9)).activo(true).build(),
                Producto.builder().id(20L).nombre("Smartwatch").categoria("Electrónica")
                        .precio(BigDecimal.valueOf(280.00)).stock(7).fechaIngreso(LocalDate.now().minusDays(4)).activo(true).build())
                .toList();





    }

}
