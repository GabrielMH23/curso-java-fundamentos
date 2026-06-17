class Empleado {
    public void trabajar() {
        System.out.println("El empleado esta haciendo sus tareas generales.");
    }
}

class Programador extends Empleado {
    @Override
    public void trabajar(){
        System.out.println("El programador está escribiendo código en Java.");
    }
}

class Gerente extends Empleado {
    @Override
    public void trabajar(){
        System.out.println("El gerente está planificando el próximo proyecto.");
    }
}

public class EmpleadoPolimorfismo {
    public static void main(String[] args){
        Programador unProgramador = new Programador();
        Gerente unGerente = new Gerente();

        unProgramador.trabajar();
        unGerente.trabajar();
    }
}
