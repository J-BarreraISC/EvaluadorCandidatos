/*
 * TICKET: EVALUADOR TÉCNICO DE CANDIDATOS (CICLO FOR)
 *
 * OBJETIVO:
 * Procesar un lote definido de candidatos técnicos mediante un ciclo for,
 * integrando validaciones defensivas con while, operaciones de bits,
 * métodos de String, funciones de la clase Math y formateo numérico.
 *
 * LIBRERÍAS REQUERIDAS:
 * - java.util.Scanner
 * - java.text.DecimalFormat
 * (Math pertenece a java.lang y se usa directo sin import).
 *
 * -------------------------------------------------------------------------
 * MÓDULO 1: CONFIGURACIÓN Y ENRUTAMIENTO POR BITS (String, while, Bits)
 * -------------------------------------------------------------------------
 * 1. Constantes del sistema (final):
 *    - PUNTAJE_MAXIMO = 100.0 (double)
 *    - NOTA_MINIMA_APROBACION = 70.0 (double)
 *    - NOTA_EXCELENCIA = 90.0 (double)
 * 2. Solicita el código del reclutador (String):
 *    - Límpialo con .trim() y conviértelo a mayúsculas con .toUpperCase().
 *    - Usa un ciclo while para exigir que no quede vacío (.isEmpty()).
 * 3. Solicita el ID numérico del lote (int idLote):
 *    - Aplica una operación AND a nivel de bits (idLote & 1) para verificar
 *      su bit menos significativo: si el resultado es 0 (par), asigna el
 *      servidor "NODO-PAR-A"; si es 1 (impar), asigna "NODO-IMPAR-B".
 * 4. Solicita la cantidad de candidatos a evaluar (int totalCandidatos):
 *    - Usa un ciclo while defensivo para exigir que sea mayor a 0.
 *
 * -------------------------------------------------------------------------
 * MÓDULO 2: EVALUACIÓN ITERATIVA DEL LOTE (for, while anidado, Math)
 * -------------------------------------------------------------------------
 * 1. Inicializa acumuladores y rastreadores antes del ciclo:
 *    - double sumaNotas = 0.0;
 *    - int aprobados = 0, excelencia = 0;
 *    - double notaMayor = -1.0, notaMenor = 101.0;
 * 2. Ejecuta un ciclo for desde i = 1 hasta i <= totalCandidatos:
 *    - Solicita el nombre del candidato #i (limpia espacios con .trim()
 *      y cuida el salto de línea pendiente en el Scanner).
 *    - Solicita su calificación (double nota). Usa un ciclo while interno
 *      para impedir que avance si la nota es menor a 0 o mayor a PUNTAJE_MAXIMO.
 *    - Acumula la nota en sumaNotas.
 *    - Actualiza notaMayor usando Math.max(notaMayor, nota) y notaMenor
 *      usando Math.min(notaMenor, nota).
 *    - Evalúa con if - else if - else:
 *      * Si nota >= NOTA_EXCELENCIA: suma a aprobados y a excelencia;
 *        imprime estatus "[CANDIDATO DESTACADO]".
 *      * Si nota >= NOTA_MINIMA_APROBACION: suma a aprobados;
 *        imprime estatus "[APROBADO]".
 *      * De lo contrario: imprime estatus "[NO APTO]".
 *
 * -------------------------------------------------------------------------
 * MÓDULO 3: REPORTE DE AUDITORÍA FINAL (DecimalFormat, Math.round)
 * -------------------------------------------------------------------------
 * - Calcula el promedio general y el porcentaje de aprobación.
 * - Muestra con DecimalFormat ("0.00"):
 *   * Código del reclutador y nodo asignado por bits.
 *   * Total evaluados, aprobados, reprobados y candidatos con excelencia.
 *   * Nota más alta y nota más baja del lote.
 *   * Promedio exacto, promedio redondeado (usando Math.round) y tasa de
 *     aprobación (%).
 * - Cierra tu Scanner y recuérdate agregar el .gitignore para archivos .class.
 *
 * COMPILAR: javac -encoding UTF-8 EvaluadorCandidatos.java
 * EJECUTAR: java "-Dfile.encoding=UTF-8" EvaluadorCandidatos
 */

import java.util.Scanner;
import java.util.NoSuchElementException;
import java.text.DecimalFormat;

public class EvaluadorCandidatos {

  public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);

    try {
       
    // MÓDULO 1: CONFIGURACIÓN Y ENRUTAMIENTO POR BITS (String, while, Bits)

    final double PUNTAJE_MAXIMO = 100.0;
    final double NOTA_MINIMA_APROBACION = 70.0;
    final double NOTA_EXCELENCIA = 90.0;

    System.out.println("");
    System.out.println("========================================================================================================================");
    System.out.println("\t\t\t\t\tSISTEMA DE EVALUACIÓN DE CANDIDATOS                ");
    System.out.println("========================================================================================================================");
    System.out.println("\n\tMÓDULO 1. CONFIGURACIÓN DEL LOTE\n");

    System.out.print("\n - Ingrese su código de reclutador: ");
    String codigoReclutador = entrada.nextLine().trim().toUpperCase();

    System.out.println("");

    while (codigoReclutador.isEmpty()) {
      System.out.print("ERROR: El código no puede quedar vacío. Digite su código de reclutador: ");
      codigoReclutador = entrada.nextLine().trim().toUpperCase();
    }    

    int idLote = 0;

    while (idLote <= 0) {
      System.out.print(" - Digite su ID numérico del lote: ");
      if (entrada.hasNextInt()) {
	idLote = entrada.nextInt();
        entrada.nextLine();
	if (idLote <= 0) {
	  System.out.println("\n\t[ERROR] - El ID debe ser mayor a cero.\n");
	}
      }  else {
	   System.out.println("\n\t[ERROR] - No se permiten letras ni símbolos, solo números enteros positivos.\n");
           entrada.nextLine();
	}
    }

    int operacionBits = (idLote & 1);
    String nodoAsignado = "";

    if (operacionBits == 0) {
      nodoAsignado = "NODO-PAR-A";
    } else {
        nodoAsignado = "NODO-IMPAR-B";
    }

    System.out.println("\n\tServidor ---> " + operacionBits + " asignado a " + nodoAsignado);
       
    int totalCandidatos = 0;
 
    while (totalCandidatos <= 0) {
      System.out.print("\n - Cantidad de candidatos a evaluar: ");
      if (entrada.hasNextInt()) {
       totalCandidatos = entrada.nextInt();
        entrada.nextLine();
        if (totalCandidatos <= 0) {
          System.out.println("\n\t[ERROR] - Debe evaluar al menos a un candidato.\n");
 	} 
      } else {
	    System.out.println("\n\t[ERROR] - No se permiten letras ni símbolos, solo números enteros positivos.\n");
	    entrada.nextLine();
        }
    }

    System.out.println("\n========================================================================================================================");

    // MÓDULO 2: EVALUACIÓN ITERATIVA DEL LOTE (for, while anidado, Math)

    System.out.println("\n\tMÓDULO 2. EVALUACIÓN DE CANDIDATOS\n");

    double sumaNotas = 0.0, notaMayor = -1.0, notaMenor = 101.0;
    int aprobados = 0, excelencia = 0; 

    for (int i = 1; i <= totalCandidatos; i++) {
      System.out.print("\nIngrese el nombre del candidato " + i + ": ");
      String nombreCandidato = entrada.nextLine().trim();

      while(nombreCandidato.isEmpty()) {
	System.out.print("\n\t[Error] - El nombre no puede queda Vacío. Ingrese el nombre:");
        nombreCandidato = entrada.nextLine().trim();
      }

      double nota = -1.0;

      while(nota < 0 || nota > PUNTAJE_MAXIMO) {
	System.out.print("Ingrese la calificación de " + nombreCandidato + ": ");
	if (entrada.hasNextDouble()) {
	  nota = entrada.nextDouble();
	  entrada.nextLine();
	  if (nota < 0 || nota > PUNTAJE_MAXIMO) {
	    System.out.println("\n\t[Error] - La nota debe estar entre 0 y " + PUNTAJE_MAXIMO + ".\n");
	  }
	} else {
	    System.out.println("\n\t[Error] - Solo se permiten números.\n");
	    entrada.nextLine();
	  }
	} // while

      sumaNotas += nota;
      notaMayor = Math.max(notaMayor,nota);
      notaMenor = Math.min(notaMenor,nota);

      if (nota >= NOTA_EXCELENCIA) { 
	aprobados++;
        excelencia++;
        System.out.println("\tEstatus: [CANDIDATO DESTACADO]\n");
      } else if (nota >= NOTA_MINIMA_APROBACION){
	  aprobados++;
	  System.out.println("\tEstatus: [APROBADO]");
      } else {
	System.out.println("\tEstatus: [NO APTO]");
      }

    } // for


System.out.println("\n========================================================================================================================");

    } catch (NoSuchElementException e) {
        System.out.println("\n\n\t[SISTEMA] - Ejecución cancelada por el usuario.\n");
    } finally {
      entrada.close();
    }

  }
}