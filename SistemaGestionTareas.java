package avanceproyectoestructuragaelgarcia;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

// Clase para representar una Tarea
class Tarea {
    private String descripcion;
    private String departamento;
    private String tipo; // Urgente, Programada, Departamento

    public Tarea(String descripcion, String departamento, String tipo) {
        this.descripcion = descripcion;
        this.departamento = departamento;
        this.tipo = tipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getDepartamento() {
        return departamento;
    }

    public String getTipo() {
        return tipo;
    }
    
    /** Asigna un valor de prioridad (más bajo = más urgente) */
    public int getPrioridad() {
        switch (tipo) {
            case "Urgente": return 1;
            case "Programada": return 2;
            case "Departamento": return 3;
            default: return 4;
        }
    }

    @Override
    public String toString() {
        return "[" + tipo + "][" + departamento + "] " + descripcion;
    }
}

// Clase principal del sistema de gestión
public class SistemaGestionTareas {

    // Estructuras de datos
    private Stack<Tarea> tareasUrgentes; // Pila (LIFO)
    private Queue<Tarea> tareasProgramadas; // Cola (FIFO)
    private ListaLigada<Tarea> tareasDepartamento; // Lista (Acceso aleatorio)
    private BufferedReader reader;

    public SistemaGestionTareas() {
        this.tareasUrgentes = new Stack<>();
        this.tareasProgramadas = new Queue<>();
        this.tareasDepartamento = new ListaLigada<>();
        this.reader = new BufferedReader(new InputStreamReader(System.in));
    }

    public void inicializarTareas() {
        System.out.println("Cargando tareas de ejemplo...");

        // 5 TAREAS URGENTES (STACK - LIFO: El último en entrar es el primero en salir/atender)
        this.tareasUrgentes.push(new Tarea("Revisión de contrato legal pendiente", "RRHH", "Urgente"));
        this.tareasUrgentes.push(new Tarea("Reemplazar servidor de la base de datos", "IT", "Urgente"));
        this.tareasUrgentes.push(new Tarea("Apagar y reiniciar el sistema de pagos", "Finanzas", "Urgente"));
        this.tareasUrgentes.push(new Tarea("Llamar al cliente García (Problema crítico)", "Ventas", "Urgente"));
        this.tareasUrgentes.push(new Tarea("Arreglar error en página de inicio (Hotfix)", "IT", "Urgente"));


        // 5 TAREAS PROGRAMADAS (QUEUE - FIFO: El primero en entrar es el primero en salir/atender)
        this.tareasProgramadas.enqueue(new Tarea("Reunión semanal de planificación", "Gerencia", "Programada"));
        this.tareasProgramadas.enqueue(new Tarea("Backup de datos mensuales", "IT", "Programada"));
        this.tareasProgramadas.enqueue(new Tarea("Pagar facturas de proveedores", "Finanzas", "Programada"));
        this.tareasProgramadas.enqueue(new Tarea("Enviar informe de ventas trimestral", "Ventas", "Programada"));
        this.tareasProgramadas.enqueue(new Tarea("Revisión de rendimiento (Anual)", "RRHH", "Programada"));


        // 5 TAREAS DE DEPARTAMENTO (LISTALIGADA - Acceso Aleatorio/Consulta)
        this.tareasDepartamento.add(new Tarea("Actualizar catálogo de productos", "Ventas", "Departamento"));
        this.tareasDepartamento.add(new Tarea("Instalar nuevo software en PCs", "IT", "Departamento"));
        this.tareasDepartamento.add(new Tarea("Contratación de 3 nuevos puestos", "RRHH", "Departamento"));
        this.tareasDepartamento.add(new Tarea("Auditoría de gastos (Consultar historial)", "Finanzas", "Departamento"));
        this.tareasDepartamento.add(new Tarea("Análisis de mercado de la competencia", "Gerencia", "Departamento"));
        
        System.out.println("Carga de tareas de ejemplo completada. Total: 15.");
    }
    
    // --- Métodos de Gestión ---
    
    private String leerLinea(String prompt) {
        System.out.print(prompt);
        try {
            return reader.readLine();
        } catch (IOException e) {
            System.out.println("Error de entrada/salida: " + e.getMessage());
            return ""; 
        }
    }
    
    public void agregarTarea() {
        System.out.println("\n--- Agregar Tarea ---");
        String descripcion = leerLinea("Descripción de la tarea: ");
        String departamento = leerLinea("Departamento (Ej: Ventas, IT, RRHH): ");
        System.out.println("Seleccione el tipo de tarea:");
        System.out.println("1. Urgente (Pila - LIFO)");
        System.out.println("2. Programada (Cola - FIFO)");
        System.out.println("3. Departamento (Lista - Acceso Aleatorio)");
        String opcion = leerLinea("Opción: ");

        Tarea nuevaTarea = null;
        switch (opcion) {
            case "1" -> {
                nuevaTarea = new Tarea(descripcion, departamento, "Urgente");
                tareasUrgentes.push(nuevaTarea);
                System.out.println("✅ Tarea Urgente agregada.");
            }
            case "2" -> {
                nuevaTarea = new Tarea(descripcion, departamento, "Programada");
                tareasProgramadas.enqueue(nuevaTarea);
                System.out.println("✅ Tarea Programada agregada.");
            }
            case "3" -> {
                nuevaTarea = new Tarea(descripcion, departamento, "Departamento");
                tareasDepartamento.add(nuevaTarea);
                System.out.println("✅ Tarea de Departamento agregada.");
            }
            default -> System.out.println("❌ Opción no válida. Tarea no agregada.");
        }
    }

    /** Muestra todas las tareas pendientes, ordenadas por prioridad (sin Comparator ni Insertion Sort). */
    public void verTodasLasTareas() {
        System.out.println("\n--- 📋 Todas las Tareas Pendientes (Ordenación Manual) ---");
        
        // Usamos tres listas temporales para la ordenación por distribución
        ListaLigada<Tarea> urgentesOrdenadas = new ListaLigada<>();
        ListaLigada<Tarea> programadasOrdenadas = new ListaLigada<>();
        ListaLigada<Tarea> departamentoOrdenadas = new ListaLigada<>();

        if (tareasUrgentes.isEmpty() && tareasProgramadas.isEmpty() && tareasDepartamento.isEmpty()) {
            System.out.println("No hay tareas pendientes en el sistema.");
            return;
        }

        // --- 1. Iteración y Distribución Manual (Alternativa a for-each) ---
        
        // Stack (Urgentes)
        for (int i = 0; i < tareasUrgentes.getSize(); i++) {
            // Nota: getDatabyPosition(i) es O(n) para tu ListaLigada
            if (tareasUrgentes.getDatabyPosition(i) == null){
                break;
            }
            urgentesOrdenadas.add((Tarea) tareasUrgentes.getDatabyPosition(i)); 
        }

        // Queue (Programadas)
        for (int i = 0; i < tareasProgramadas.getSize(); i++) {
            if (tareasProgramadas.getDatabyPosition(i) == null){
                break;
            }
            programadasOrdenadas.add((Tarea) tareasProgramadas.getDatabyPosition(i));
        }

        // ListaLigada (Departamento)
        for (int i = 0; i < tareasDepartamento.getSize(); i++) {
            if (tareasDepartamento.getDatabyPosition(i) == null){
                break;
            }
            departamentoOrdenadas.add((Tarea) tareasDepartamento.getDatabyPosition(i));
        }
        
        // --- 2. Ordenación Secundaria (Por Departamento) ---
        // Aplicamos Insertion Sort solo a las listas temporales
        
        // Ordenar Urgentes por Departamento
        ordenarPorDepartamento(urgentesOrdenadas);
        
        // Ordenar Programadas por Departamento
        ordenarPorDepartamento(programadasOrdenadas);
        
        // Ordenar Departamento por Departamento
        ordenarPorDepartamento(departamentoOrdenadas);
        
        // --- 3. Consolidación Final ---
        System.out.println("Tareas ordenadas (Prioridad: Urgente -> Programada -> Departamento):");
        int contador = 1;
        
        // Imprimir Urgentes
        for (int i = 0; i < urgentesOrdenadas.getSize(); i++) {
            if(urgentesOrdenadas.getDatabyPosition(i) == null){
                break;
            }
            System.out.println(contador++ + ". " + urgentesOrdenadas.getDatabyPosition(i));
        }
        
        // Imprimir Programadas
        for (int i = 0; i < programadasOrdenadas.getSize(); i++) {
            if(programadasOrdenadas.getDatabyPosition(i) == null){
                break;
            }
            System.out.println(contador++ + ". " + programadasOrdenadas.getDatabyPosition(i));
        }
        
        // Imprimir Departamento
        for (int i = 0; i < departamentoOrdenadas.getSize(); i++) {
            if(departamentoOrdenadas.getDatabyPosition(i) == null){
                break;
            }
            System.out.println(contador++ + ". " + departamentoOrdenadas.getDatabyPosition(i));
        }
    }
    
    private void ordenarPorDepartamento(ListaLigada<Tarea> lista) {
        if (lista.getSize() < 2) return;
        
        for (int i = 0; i < lista.getSize() - 1; i++) {
            for (int j = 0; j < lista.getSize() - 1 - i; j++) {
                Tarea tareaA = (Tarea) lista.getDatabyPosition(j);
                Tarea tareaB = (Tarea) lista.getDatabyPosition(j + 1);
                
                // Si la Tarea A es alfabéticamente MAYOR que la Tarea B, intercambiamos.
                if(tareaB == null){
                    break;
                }
                if (tareaA.getDepartamento().compareTo(tareaB.getDepartamento()) > 0) {
                    lista.setDatabyPosition(j, tareaB);
                    lista.setDatabyPosition(j + 1, tareaA);
                }
            }
        }
    }


    public void verTareasPorEstructura() {
        System.out.println("\n--- Ver Tareas por Estructura ---");
        System.out.println("1. Tareas Urgentes (Pila)");
        System.out.println("2. Tareas Programadas (Cola)");
        System.out.println("3. Tareas por Departamento (Lista/LinkedList)");
        String opcion = leerLinea("Opción: ");

        switch (opcion) {
            case "1" -> {
                System.out.println("\n--- Tareas Urgentes (Pila) ---");
                if (tareasUrgentes.isEmpty()) {
                    System.out.println("La pila de tareas urgentes está vacía.");
                } else {
                    tareasUrgentes.display();
                }
            }
            case "2" -> {
                System.out.println("\n--- Tareas Programadas (Cola) ---");
                if (tareasProgramadas.isEmpty()) {
                    System.out.println("La cola de tareas programadas está vacía.");
                } else {
                    tareasProgramadas.display();
                }
            }
            case "3" -> {
                System.out.println("\n--- Tareas por Departamento (Lista) ---");
                String filtroDepto = leerLinea("Filtro por Departamento (dejar vacío para ver todas): ").trim();
                
                // Usamos una ListaLigada para las filtradas
                ListaLigada<Tarea> filtradas = new ListaLigada<>();
                
                // Iteración Manual para ListaLigada
                for (int i = 0; i < tareasDepartamento.getSize(); i++) {
                    Tarea t = (Tarea) tareasDepartamento.getDatabyPosition(i);
                    if(t == null){
                        break;
                    }
                    if (filtroDepto.isEmpty() || t.getDepartamento().equalsIgnoreCase(filtroDepto)) {
                        filtradas.add(t);
                    }
                }

                if (filtradas.isEmpty()) {
                    System.out.println("No hay tareas de departamento" + (filtroDepto.isEmpty() ? "." : " para " + filtroDepto + "."));
                } else {
                    filtradas.display();
                }
            }
            default -> System.out.println("❌ Opción no válida.");
        }
    }

    public void eliminarTarea() {
        System.out.println("\n--- Eliminar/Completar Tarea ---");
        System.out.println("Seleccione la estructura para eliminar la tarea:");
        System.out.println("1. Urgente (Completar la más reciente - POP)");
        System.out.println("2. Programada (Completar la más antigua - POLL)");
        System.out.println("3. Departamento (Eliminar por índice en la lista)");
        String opcion = leerLinea("Opción: ");
        Object tareaCompletada = null; // Usamos Object aquí para que coincida con el retorno de pop/dequeue

        switch (opcion) {
            case "1" -> {
                if (tareasUrgentes.isEmpty()) {
                    System.out.println("La pila de tareas urgentes está vacía.");
                    return;
                }
                tareaCompletada = tareasUrgentes.pop();
                System.out.println("✅ Tarea Urgente completada (POP): " + ((Tarea)tareaCompletada).getDescripcion());
            }
            case "2" -> {
                if (tareasProgramadas.isEmpty()) {
                    System.out.println("La cola de tareas programadas está vacía.");
                    return;
                }
                tareaCompletada = tareasProgramadas.dequeue(); 
                System.out.println("✅ Tarea Programada completada (DEQUEUE): " + ((Tarea)tareaCompletada).getDescripcion());
            }
            case "3" -> {
                if (tareasDepartamento.isEmpty()) {
                    System.out.println("La lista de tareas de departamento está vacía.");
                    return;
                }
                tareasDepartamento.display();
                String inputIndice = leerLinea("Ingrese el número de la tarea de departamento a eliminar: ");
                try {
                    int indice = Integer.parseInt(inputIndice);
                    if (indice > 0 && indice <= tareasDepartamento.getSize()) {
                        // Usamos deleteByPosition de tu ListaLigada
                        tareaCompletada = tareasDepartamento.deleteByPosition(indice - 1);
                        System.out.println("✅ Tarea de Departamento eliminada: " + ((Tarea)tareaCompletada).getDescripcion());
                    } else {
                        System.out.println("❌ Índice no válido.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("❌ Entrada no válida. Debe ingresar un número.");
                }
            }
            default -> System.out.println("❌ Opción no válida.");
        }
    }

    public void mostrarMenu() {
        String opcion;
        do {
            System.out.println("\n=============================================");
            System.out.println("🚀 Sistema de Gestión de Tareas");
            System.out.println("=============================================");
            System.out.println("1. Agregar Tarea");
            System.out.println("2. Ver Tareas por Estructura");
            System.out.println("3. Eliminar/Completar Tarea");
            System.out.println("4. Ver TODAS las Tareas");
            System.out.println("5. Salir");
            System.out.println("---------------------------------------------");
            opcion = leerLinea("Seleccione una opción: ");

            switch (opcion) {
                case "1": agregarTarea(); break;
                case "2": verTareasPorEstructura(); break;
                case "3": eliminarTarea(); break;
                case "4": verTodasLasTareas(); break;
                case "5": System.out.println("Saliendo del sistema. ¡Adiós!"); break;
                default: System.out.println("Opción no válida. Intente de nuevo.");
            }
        } while (!opcion.equals("5"));
    }
}