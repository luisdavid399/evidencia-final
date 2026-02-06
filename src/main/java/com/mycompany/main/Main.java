/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.main;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author ldhp1
 */
public class Main {
     static List<Medico>listaMedicos=new ArrayList<Medico>();
     static List<Pacientes>listaPacientes=new ArrayList<Pacientes>();
     static List<Citas>listaCitas=new ArrayList<Citas>();
    public static void main(String[] args) {
        String USUARIO_DEFAULT="david";
        String PASSWORD_DEFAULT="1234";
       
        Scanner entrada= new Scanner(System.in);
        Usuario usuario=new Usuario();
        int accion=0;
        
        System.out.print("introduce el usuario:");
        usuario.usuario=entrada.nextLine();
        System.out.print("introduce la contrasena:");
        usuario.password=entrada.nextLine();
        
        if(usuario.esDatosValidos(USUARIO_DEFAULT, PASSWORD_DEFAULT)){ 
            System.out.print("---bienvenido al consultorio---");
            while(accion!=7){
            System.out.print("\n-----------------");
            menu();   
            accion=entrada.nextInt();
            aplicarAcion(accion);
            }
            
        }else{
            System.out.print("error de credenciales");
        }    
    } 
    static void menu(){
            System.out.println("\n1.Dar de alta medico");
            System.out.println("2.Dar de alta pasiente");
            System.out.println("3.Crear cita");
            System.out.println("4.Mostrar medicos");
            System.out.println("5.Mostrar pasientes");
            System.out.println("6.Mostrar citas");
            System.out.print("7.Salir");
            System.out.print("\nSelecciona una opcion:");
        }
    static void aplicarAcion(int accion){
        switch(accion){
            case 1:
                darAltaMedico();
                break;
            case 2:darAltaPaciente();
                break;
            case 3: crearCita();
                break;
            case 4: mostrarMedicos();
                break;
            case 5: MostrarPacientes();
                break;
            case 6: mostrarCitas();
                break;
        }
        
    }
    static void darAltaMedico(){
        Scanner entrada=new Scanner(System.in);
        System.out.print("\n---Dar de alta medico---");
        Medico medico=new Medico();
        System.out.print("\nNombre:");
        medico.nombre=entrada.nextLine();
        System.out.print("Especialidad:");
        medico.especialidad=entrada.nextLine();
        listaMedicos.add(medico);
    }
    static void darAltaPaciente(){
        Scanner entrada=new Scanner(System.in);
        System.out.print("---Dar de alta pasiente---");
        Pacientes paciente=new Pacientes();
        System.out.print("\nNombre:");
        paciente.nombre=entrada.nextLine();
        System.out.print("Apellido:");
        paciente.apellidos=entrada.nextLine();
        System.out.print("Edad:");
        paciente.edad=entrada.nextInt();
        listaPacientes.add(paciente);
    }
    static void crearCita(){
        Scanner entrada=new Scanner(System.in);
         if (listaMedicos.isEmpty() || listaPacientes.isEmpty()) {
        System.out.println("No se puede crear cita. Debes registrar medicos y pacientes primero.");
        return;
    }
          System.out.println("\n--- CREAR CITA ---");
           System.out.println("\nLista de Medicos:");
    for (int i = 0; i < listaMedicos.size(); i++) {
        System.out.println((i + 1) + ". " + listaMedicos.get(i).nombre + " - " + listaMedicos.get(i).especialidad);
    }
    System.out.print("Selecciona el numero del medico: ");
    int medicoSeleccionado = entrada.nextInt();
    entrada.nextLine();
     System.out.println("\nLista de Pacientes:");
    for (int i = 0; i < listaPacientes.size(); i++) {
        System.out.println((i + 1) + ". " + listaPacientes.get(i).nombre + " " + listaPacientes.get(i).apellidos);
    }
    System.out.print("Selecciona el numero del paciente: ");
    int pacienteSeleccionado = entrada.nextInt();
    entrada.nextLine();
    System.out.print("Introduce la fecha (ejemplo 05/02/2026): ");
    String fecha = entrada.nextLine();

    System.out.print("Introduce la hora (ejemplo 10:30): ");
    String hora = entrada.nextLine();
    Citas cita = new Citas();
    cita.medico = listaMedicos.get(medicoSeleccionado - 1);
    cita.paciente = listaPacientes.get(pacienteSeleccionado - 1);
    cita.fecha = fecha;
    cita.hora = hora;

    listaCitas.add(cita);
    System.out.println("Cita registrada correctamente.");
   }
    
    static void mostrarMedicos(){
        System.out.print("---Mostrar medicos---");
        for(Medico medico: listaMedicos){
            System.out.print("\nNombre:"+ medico.nombre);
            System.out.print("\nEspeciolidad:"+medico.especialidad);
        }
    }
    static void MostrarPacientes(){
        System.out.print("---Mostrar pasientes--- ");
        for(Pacientes paciente: listaPacientes){
        System.out.print("\nNombre:" + paciente.nombre);
        System.out.print("\nApellido:" + paciente.apellidos);
        System.out.print("\nEdad:" + paciente.edad); 
        }
    }
    static void mostrarCitas(){
  
    if (listaCitas.isEmpty()) {
        System.out.println("No hay citas registradas.");
        return;
    }

    System.out.println("\n--- LISTA DE CITAS ---");
  

    for (Citas cita : listaCitas) {
        System.out.println("\nPaciente: " + cita.paciente.nombre + " " + cita.paciente.apellidos);
        System.out.println("Medico: " + cita.medico.nombre + " (" + cita.medico.especialidad + ")");
        System.out.println("Fecha: " + cita.fecha);
        System.out.println("Hora: " + cita.hora);
    }
    }
}
