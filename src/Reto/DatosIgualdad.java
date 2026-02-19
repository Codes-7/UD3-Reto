package Reto;

import java.util.Scanner;
import java.io.*;
import java.util.Arrays;


public class DatosIgualdad {

	public static void main(String[] args) throws IOException {
		
		//Selecciono el archivo y declaro el Scanner del fichero y leo la primera línea para que no se cargue.
		File file = new File ("./src/Datos/DatosIgualdad.csv");
		Scanner scFile = new Scanner (file);
		scFile.nextLine();
		
		//Declaro las variables
		String linea = "";
		int cont = 0;
		
		//Bucle que busca las líneas del fichero
		while (scFile.hasNext()) {
			linea = scFile.nextLine();
			cont++;
		}
		
		//IMPORTANTE cerrar el Scanner
		scFile.close();
		
		//Declaro los array y los defino su rango
		
		String [] arrayPais = new String [cont];
		String [] arrayUbicacion = new String [cont];
		double [] arrayTrabajo = new double [cont];
		double [] arrayDinero = new double [cont];
		double [] arrayConocimiento = new double [cont];
		double [] arrayTiempo = new double [cont];
		double [] arrayPoder = new double [cont];
		double [] arraySalud = new double [cont];
		
		//Cargamos datos
		cargarDatos(file, arrayPais, arrayUbicacion, arrayTrabajo, arrayDinero, arrayConocimiento, arrayTiempo,
				arrayPoder, arraySalud);

		//Visualizamos los datos de todos los array
		System.out.println("Estos son los datos del fichero: ");
		for (int i =  0 ; i < arrayPais.length ; i++) {
			System.out.println("Pais: " +arrayPais[i]);
			System.out.println("Ubicación: " +arrayUbicacion[i]);
			System.out.println("Trabajo: " +arrayTrabajo[i]);
			System.out.println("Dinero: " +arrayDinero[i]);
			System.out.println("Conocimiento: " +arrayConocimiento[i]);
			System.out.println("Tiempo: " +arrayTiempo[i]);
			System.out.println("Poder: " +arrayPoder[i]);
			System.out.println("Salud: " +arraySalud[i]);
			System.out.println("=========================");
			
			i++;
		}
		
		//Cargamos el menú
		menu(file, arrayPais, arrayUbicacion, arrayTrabajo, arrayDinero, arrayConocimiento, arrayTiempo,
				arrayPoder, arraySalud);
	
	} //Fin main
	
	public static void cargarDatos(File file, String[] arrayPais, String[] arrayUbicacion, double[] arrayTrabajo,
			double[] arrayDinero, double[] arrayConocimiento, double[] arrayTiempo, double[] arrayPoder,
			double[] arraySalud) throws IOException {
		
		//Abrimos el fichero y leemos la primera línea
		Scanner scFile = new Scanner (file);
		scFile.nextLine();
		
		//Declaramos las variables
		String linea = "";
		String [] campos;
		
		//En el bucle se cargan los datos en los ARRAY respetando su tipo de dato
		for (int i = 0 ; i < arrayPais.length ; i++) {
			
			linea = scFile.nextLine();
			
			campos = linea.split(";");
			
			arrayPais [i] = campos [0];
			arrayUbicacion [i] = campos [1];
			arrayTrabajo [i] = Double.parseDouble(campos [2]);
			arrayDinero[i] = Double.parseDouble(campos [3]);
			arrayConocimiento [i] = Double.parseDouble(campos [4]);
			arrayTiempo [i] = Double.parseDouble(campos [5]);
			arrayPoder [i] = Double.parseDouble(campos[6]);
			arraySalud [i] = Double.parseDouble(campos [7]);
			
		}
		//Cerramos fichero
		scFile.close();
	} //Fin cargarDatos
	
	public static void menu(File file, String[] arrayPais, String[] arrayUbicacion, double[] arrayTrabajo,
			double[] arrayDinero, double[] arrayConocimiento, double[] arrayTiempo, double[] arrayPoder,
			double[] arraySalud) throws IOException {
		
		//Como el usuario tiene que meter datos, se crea el Scanner desde teclado
		Scanner sc = new Scanner (System.in);
		
		//Se declaran la variable
		int selector = 0;
		
		do {
			//Mostramos el menú por pantalla
			System.out.println("-------Menú-------");
			System.out.println("1. Visualización de datos por ubicación");
			System.out.println("2. Media de datos parámetro DINERO");
			System.out.println("3. Países con valor superior a la media en parámetro TIEMPO");
			System.out.println("4. Modificar valores país");
			System.out.println("5. Guardar datos en fichero");
			System.out.println("6. Países con menor igualdad");
			System.out.println("7. Salir");
			
			System.out.println("Elije una opción: ");
			selector = sc.nextInt();
			sc.nextLine();
			
			//Dependiendo la elección del usuario, vamos al procedimiento que corresponda
			switch (selector) {
			case 1: visualizarUbicacion (sc, arrayPais, arrayUbicacion, arrayTrabajo, arrayDinero, arrayConocimiento, arrayTiempo,
					arrayPoder, arraySalud);
			break;
			case 2: mediaDinero (arrayDinero);
			break;
			case 3: mediaTiempo (arrayPais, arrayTiempo);
			break;
			case 4: modificarPais(sc, arrayPais, arrayUbicacion, arrayTrabajo, arrayDinero, arrayConocimiento, arrayTiempo, arrayPoder,
					arraySalud);
			break;
			case 5: guardarDatos (file, arrayPais, arrayUbicacion, arrayTrabajo, arrayDinero, arrayConocimiento, arrayTiempo,
					arrayPoder, arraySalud);
			break;
			case 6: menorIgualdad (arrayPais, arrayTrabajo, arrayDinero, arrayConocimiento, arrayTiempo, arrayPoder,
					arraySalud);
			break;
			case 7: System.out.println("Fin de la ejecución.");
			break;
			default: System.out.println("Error: La opción de menú introducida no existe.");
			}
			
		} while (selector > 0 && selector < 8);

		sc.close();


	} //Fin menú
	
	public static void visualizarUbicacion(Scanner sc, String[] arrayPais, String[] arrayUbicacion, double[] arrayTrabajo,
			double[] arrayDinero, double[] arrayConocimiento, double[] arrayTiempo, double[] arrayPoder,
			double[] arraySalud) throws IOException {
		
		//Declaramos variables
		String palabra;
		boolean existe = false;
		int cont = 0;
		
		//Pedimos el dato al usuario
		System.out.println ("Introduzca la ubicación cuyos datos quiere visualizar");
		palabra = sc.nextLine();
			
		//Buscamos si existen los datos con un bucle
		for (int i = 0 ; i < arrayUbicacion.length ; i++) {
			if (arrayUbicacion[i].equalsIgnoreCase(palabra)) {
				existe = true;
				cont = i;
				break;
			} 
		}
		
		//Si existe, mostramos en pantalla
		if (existe) {
			
			System.out.println ("Los datos son los siguientes: ");
			
			for (int i = 0 ; i < arrayUbicacion.length ; i++) {
				if (palabra.equalsIgnoreCase(arrayUbicacion[i])) {
					System.out.println("Pais: " + arrayPais [i]);
					System.out.println("Ubicación: " +arrayUbicacion[i]);
					System.out.println("Trabajo: " +arrayTrabajo[i]);
					System.out.println("Dinero: " +arrayDinero[i]);
					System.out.println("Conocimiento: " +arrayConocimiento[i]);
					System.out.println("Tiempo: " +arrayTiempo[i]);
					System.out.println("Poder: " +arrayPoder[i]);
					System.out.println("Salud: " +arraySalud[i]);
					System.out.println("=========================");
				} 
			} 
		}else {
			System.out.println("ERROR: Esa ubicación no existe.");
		}

	} //Fin visualizarUbicacion
	
	public static double calcularMedia (double [] array) {
		//Declaramos las variables
		int cont = 0;
		double suma = 0.0;
		double media = 0.0;
		
		
		for (int i = 0 ; i < array.length ; i++) {
			//Metemos en la variable suma, la suma de los valores que correspondan y ponemos un contador
			suma = suma + array [i];
			cont++;
		}
		
		//Calculamos la media dividiéndolo entre el contador
		media = suma / cont;
		
		//Devvolvemos el valor media
		return media;
	} //Fin calcularMedia
	
	public static void mediaDinero(double[] arrayDinero) {
		//Declaro variables
		double media;
		
		//Se llama a la función calcularMedia
		media = calcularMedia (arrayDinero);
		
		//Se muestra el mensaje
		System.out.println ("La media del parámetro DINERO para los " +arrayDinero.length+  " países es " +media);
		System.out.println("=========================");
	} //Fin mediaDinero
	
	public static void mediaTiempo(String[] arrayPais, double[] arrayTiempo) {
		//Declaramos variables
		double media;
		
		//Se llama a la función calcularMedia
		media = calcularMedia (arrayTiempo);
		
		//Se muestra el mensaje
		System.out.println ("La media del parámetro TIEMPO para los " +arrayPais.length+ " países es " +media);
		System.out.println("Los países cuyo valor del parámetro TIEMPO es superior a dicha media son: ");
		
		//Recorremos los datos para mostrar solo los que están por encima de la media
		for (int i = 0; i < arrayTiempo.length; i++) {
			if (arrayTiempo[i] > media) {
				System.out.println(arrayPais[i]+ " " +arrayTiempo[i]);
			}	
		}
		System.out.println("=========================");
	} //Fin mediaTiempo
	
	public static void modificarPais(Scanner sc, String[] arrayPais, String[] arrayUbicacion, double[] arrayTrabajo,
			double[] arrayDinero, double[] arrayConocimiento, double[] arrayTiempo, double[] arrayPoder,
			double[] arraySalud)  throws IOException {
		
		//Declaro variables
		String palabra = "";
		int cont = 0;
		boolean existe = false;
		int selector = 0;
		int cambio = 0;
		
		
		System.out.println("Introduce el pais que quieres modificar");
		palabra = sc.nextLine();

		//Muestro la elección por pantalla
		for (int i = 0; i < arrayPais.length; i++) {
			if (palabra.equalsIgnoreCase(arrayPais[i])) {
				
				System.out.println("Estos son los datos de "+arrayPais[i]+ ":");
				System.out.println("Pais: " +arrayPais[i]);
				System.out.println("Ubicación: " +arrayUbicacion[i]);
				System.out.println("Trabajo: " +arrayTrabajo[i]);
				System.out.println("Dinero: " +arrayDinero[i]);
				System.out.println("Conocimiento: " +arrayConocimiento[i]);
				System.out.println("Tiempo: " +arrayTiempo[i]);
				System.out.println("Poder: " +arrayPoder[i]);
				System.out.println("Salud: " +arraySalud[i]);
				System.out.println("=========================");
				existe = true;
				cont = i;
				break;
			}
		}
		
		//Hago las modificaciones
		if (existe) {
			do {
				System.out.println("Elije el dato que quieres modificar: ");
				
				System.out.println("-------Menú-------");
				System.out.println("1. TRABAJO");
				System.out.println("2. DINERO");
				System.out.println("3. CONOCIMIENTO");
				System.out.println("4. TIEMPO");
				System.out.println("5. PODER");
				System.out.println("6. SALUD");
				System.out.println("7. Salir");
				
				selector = sc.nextInt();
				sc.nextLine();
				
				//El usuario mete los nuevos valores y compruebo que están entre 0 y 100
				switch (selector) {
				case 1: System.out.println("Introduce el nuevo valor para TRABAJO: ");
				cambio = sc.nextInt();
				sc.nextLine();
				if (cambio >= 0 && cambio <= 100) {
					arrayTrabajo [cont] = cambio;
				} else {
					System.out.println("ERROR: el valor introducido no es válido.");
				}
				break;
				case 2: System.out.println("Introduce el nuevo valor para DINERO: ");
				cambio = sc.nextInt();
				sc.nextLine();
				if (cambio >= 0 && cambio <= 100) {
					arrayDinero [cont] = cambio;
				} else {
					System.out.println("ERROR: el valor introducido no es válido.");
				}
				break;
				case 3: System.out.println("Introduce el nuevo valor para CONOCIMIENTO: ");
				cambio = sc.nextInt();
				sc.nextLine();
				if (cambio >= 0 && cambio <= 100) {
					arrayConocimiento [cont] = cambio;
				} else {
					System.out.println("ERROR: el valor introducido no es válido.");
				}
				break;
				case 4: System.out.println("Introduce el nuevo valor para TIEMPO: ");
				cambio = sc.nextInt();
				sc.nextLine();
				if (cambio >= 0 && cambio <= 100) {
					arrayTiempo [cont] = cambio;
				} else {
					System.out.println("ERROR: el valor introducido no es válido.");
				}
				break;
				case 5: System.out.println("Introduce el nuevo valor para PODER: ");
				cambio = sc.nextInt();
				sc.nextLine();
				if (cambio >= 0 && cambio <= 100) {
					arrayPoder [cont] = cambio;
				} else {
					System.out.println("ERROR: el valor introducido no es válido.");
				}
				break;
				case 6: System.out.println("Introduce el nuevo valor para SALUD: ");
				cambio = sc.nextInt();
				sc.nextLine();
				if (cambio >= 0 && cambio <= 100) {
					arraySalud [cont] = cambio;
				} else {
					System.out.println("ERROR: el valor introducido no es válido.");
				}
				break;
				case 7: System.out.println("Estos son los nuevos valores para  "+arrayPais[cont]);
				System.out.println("========= MODIFICACIÓN ========= ");
				System.out.println("Trabajo: " +arrayTrabajo[cont]);
				System.out.println("Dinero: " +arrayDinero[cont]);
				System.out.println("Conocimiento: " +arrayConocimiento[cont]);
				System.out.println("Tiempo: " +arrayTiempo[cont]);
				System.out.println("Poder: " +arrayPoder[cont]);
				System.out.println("Salud: " +arraySalud[cont]);
				System.out.println("=========================");
				break;
				default: System.out.println("Esa eleccion no existe");
				
				}
				
			} while (selector > 0 && selector < 8);
			
		} else {
			System.out.println("ERROR: ese pais no existe. ");
		}
		
	} //Fin modificarPais
	
	public static void guardarDatos(File file, String[] arrayPais, String[] arrayUbicacion, double[] arrayTrabajo,
			double[] arrayDinero, double[] arrayConocimiento, double[] arrayTiempo, double[] arrayPoder,
			double[] arraySalud) {
		
		try {
			
			//Defino variable y se crea el objeto que escribe el fichero
			String titulo;
			PrintWriter pw = new PrintWriter (file);
			
			titulo = "Pais;Ubicacion;Trabajo;Dinero;Conocimiento;Tiempo;Poder;Salud";
			
			//Muestro el título por pantalla
			pw.println (titulo);
			
			//Se escribe en el fichero línea a línea
			for (int i = 0 ; i < arrayPais.length ; i++) {
				pw.println (arrayPais[i] + ";" +arrayUbicacion[i]+ ";" +arrayTrabajo[i]+  ";" +arrayDinero[i]+  ";" +arrayConocimiento[i]+  ";" +arrayTiempo[i]+  ";" +arrayPoder[i]+  ";" +arraySalud[i]);
			}
			
			
			pw.close();
			
			//Muestro mensaje de OK
			System.out.println("Los datos se han guardado correctamente en el fichero.");
			
		} catch (Exception e) {
			System.out.println("Error: Los datos no se han guardado en el fichero.");
		}
	} //Fin guardarDatos

	public static void menorIgualdad(String[] arrayPais, double[] arrayTrabajo, double[] arrayDinero,
			double[] arrayConocimiento, double[] arrayTiempo, double[] arrayPoder, double[] arraySalud) {
		
		double[] media = new double[arrayPais.length];
		
		String[] paisMenor = new String[3];
		
		//bucle que suma todos los valores de un pais y se divide entre 6 para sacar la media de cada pais
		for(int i=0; i < arrayPais.length; i++) {
			
			media [i] = (arrayTrabajo[i] + arrayDinero[i] + arrayConocimiento[i] + arrayTiempo[i] + arrayPoder[i] + arraySalud[i]) /6;
			
		}
		
		//Esta linea ordena de menor a mayor el Array "media[]"
		Arrays.sort(media);
		
		//Bucles que compara las primeras 3 posiciones de suma[i] con la suma de los valores de pada pais en "j"
		for(int i=0; i < 3; i++) {
			
			for(int j=0; j < arrayPais.length; j++) {
				if(media[i] == ((arrayTrabajo[j] + arrayDinero[j] + arrayConocimiento[j] + arrayTiempo[j] + arrayPoder[j] + arraySalud[j]) / 6 )) {
					
					paisMenor[i] = arrayPais[j];
				}
			}
		}
		
		//mensaje que se muestra por pantalla con la solucion
		System.out.println("=========================================================================================");
		System.out.println("Los tres países con menor igualdad son: " + paisMenor[0] + ", " + paisMenor[1] + ", " + paisMenor[2]);
	} //Fin menorIgualdad

	
}
