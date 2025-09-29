package org.example;

import org.example.entidades.*;
import org.example.repositorios.InMemoryRepository;

import java.time.LocalTime;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        InMemoryRepository<Empresa> empresaRepository = new InMemoryRepository<>();
        System.out.println(" *** -------------------------- ***");
        Pais argentina = Pais.builder().nombre("Argentina").
                build();


        Provincia mendoza = Provincia.builder()
                .id(1L)
                .nombre("Mendoza")
                .pais(argentina)
                .build();

        Localidad godoyCruz = Localidad.builder()
                .id(1L)
                .nombre("Godoy Cruz")
                .provincia(mendoza)
                .build();

        Domicilio d1 = Domicilio.builder()
                .id(1L)
                .calle("Paso de los andes")
                .numero(10)
                .cp(1000)
                .piso(5000)
                .nroDpto(1)
                .localidad(godoyCruz)
                .build();

        Localidad lujanDeCuyo = Localidad.builder()
                .id(2L)
                .nombre("La Plata")
                .provincia(mendoza)
                .build();

        Domicilio d2 = Domicilio.builder()
                .id(2L)
                .calle("Darragueira")
                .numero(200)
                .cp(5505)
                .piso(2)
                .nroDpto(2)
                .localidad(lujanDeCuyo)
                .build();


        Provincia santaFe = Provincia.builder()
                .id(2L)
                .nombre("Santa Fe")
                .pais(argentina)
                .build();

        Localidad santaFeCapital = Localidad.builder()
                .id(3L)
                .nombre("Santa Fe Capital")
                .provincia(santaFe)
                .build();

        Domicilio d3 = Domicilio.builder()
                .id(3L)
                .calle("Juramento")
                .numero(300)
                .cp(3000)
                .piso(3)
                .nroDpto(3)
                .localidad(santaFeCapital)
                .build();


        Localidad esperanza = Localidad.builder()
                .id(4L)
                .nombre("esperanza")
                .provincia(santaFe)
                .build();


        Domicilio d4 = Domicilio.builder()
                .id(4L)
                .calle("Urquiza")
                .numero(400)
                .cp(4000)
                .piso(4)
                .nroDpto(4)
                .localidad(esperanza)
                .build();

        Sucursal sucursal1 = Sucursal.builder()
                .id(1L)
                .nombre("Sucursal 1")
                .horarioApertura(LocalTime.of(9, 0))
                .horarioCierre(LocalTime.of(18, 0))
                .esCasaMatriz(true)
                .domicilio(d1)
                .build();

        Sucursal sucursal2 = Sucursal.builder()
                .id(2L)
                .nombre("Sucursal 2")
                .horarioApertura(LocalTime.of(9, 0))
                .horarioCierre(LocalTime.of(18, 0))
                .esCasaMatriz(false)
                .domicilio(d2)
                .build();


        Sucursal sucursal3 = Sucursal.builder()
                .id(3L)
                .nombre("Sucursal 3")
                .horarioApertura(LocalTime.of(9, 0))
                .horarioCierre(LocalTime.of(18, 0))
                .esCasaMatriz(true)
                .domicilio(d3)
                .build();

        Sucursal sucursal4 = Sucursal.builder()
                .id(4L)
                .nombre("Sucursal 4")
                .horarioApertura(LocalTime.of(9, 0))
                .horarioCierre(LocalTime.of(18, 0))
                .esCasaMatriz(false)
                .domicilio(d4)
                .build();

        Empresa empresa1 = Empresa.builder()
                .nombre("McDonals")
                .razonSocial("McD Sa")
                .cuil(123678901L)
                .sucursales(new HashSet<>(Set.of(sucursal1, sucursal2)))
                .build();

        Empresa empresa2 = Empresa.builder()
                .nombre("Mostaza")
                .razonSocial("Mostaza Sa")
                .cuil(22678901L)
                .sucursales(new HashSet<>(Set.of(sucursal3, sucursal4)))
                .build();

        sucursal1.setEmpresa(empresa1);
        sucursal2.setEmpresa(empresa1);
        sucursal3.setEmpresa(empresa2);
        sucursal4.setEmpresa(empresa2);

        empresaRepository.save(empresa1);
        empresaRepository.save(empresa2);

        System.out.println("Estas son todas las empresas: ");
        //armo una nueva lista de tipo empresa llamada todas las empresas
        //la cual va se carga con empresaRepository.findAll(); es decir con todas las empresas que cargue en empresaREpository
        List<Empresa> todasLasEmpresas = empresaRepository.findAll();
        todasLasEmpresas.forEach(System.out::println);

        //uso optional porque puede que no existan empresas con el id 1
        Optional<Empresa> empresaEncontrada = empresaRepository.findById(1L);
        empresaEncontrada.ifPresent(e -> System.out.println("Empresa encontrada por ID 1: " + e));

        List<Empresa> empresasPorNombre = empresaRepository.genericFindByField("nombre", "Empresa 1");
        System.out.println("Empresas con nombre 'Empresa 1':");
        empresasPorNombre.forEach(System.out::println);

        Empresa empresaActualizada = Empresa.builder()
                .id(1L)
                .nombre("McD actualizado")
                .razonSocial("Nueva Razon social McD")
                .cuil(123678901L)
                .sucursales(empresa1.getSucursales())
                .build();

        //creo un objeto actualizado y luedo hago un update con el id
        empresaRepository.genericUpdate(1L, empresaActualizada);
        Optional<Empresa> empresaVerificada = empresaRepository.findById(1L);
        empresaVerificada.ifPresent(e -> System.out.println("Empresa después de la actualización: " + e));

        empresaRepository.genericDelete(1L);
        Optional<Empresa> empresaEliminada = empresaRepository.findById(1L);
        if (empresaEliminada.isEmpty()) {
            System.out.println("La empresa con ID 1 ha sido eliminada.");
        }

        System.out.println("Todas las empresas después de la eliminación:");
        List<Empresa> empresasRestantes = empresaRepository.findAll();
        empresasRestantes.forEach(System.out::println);
        System.out.println("Mostrar las sucursales de una empresa determinada");
        Optional<Empresa> empresa = empresaRepository.findById(2L);
        if (empresa.isPresent()) {
            System.out.println("Sucursales de la empresa con ID " + ":");
            Set<Sucursal> sucursales = empresa.get().getSucursales();
            sucursales.forEach(System.out::println);
        } else {
            System.out.println("Empresa con ID " + " no encontrada.");
        }


    }
}
