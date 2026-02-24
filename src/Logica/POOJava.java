package Logica;

public class POOJava {

    public static void main(String[] args) {
        Alumno alu1 = new Alumno();
        Alumno alu2 = new Alumno(20, "Juan", "Perez");
        
        System.out.println("La id del alumno 2 es: "+ alu2.getId());
        System.out.println("El nombre es: " + alu2.getNombre());
        System.out.println("El apellido es: " + alu2.getApellido());
        
        alu1.setId(8);
        alu1.setNombre("Martin");
        alu1.setApellido("Gonzalez");
        
        System.out.println("----------------");
        System.out.println("El id del alumno 1 es: "+ alu1.getId());
        System.out.println("El nombre es: " + alu1.getNombre());
        System.out.println("El apellido es: " + alu1.getApellido());
        
        alu2.setId(35);
        System.out.println("----------------");
        System.out.println("La id del alumno 2 es: "+ alu2.getId());
        System.out.println("El nombre es: " + alu2.getNombre());
        System.out.println("El apellido es: " + alu2.getApellido());
        
        
    }
    
}
