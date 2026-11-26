package fp.dam.java;

import java.util.ArrayList;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {

	//Método m1
	public static ArrayList<String> m1(String s) {
		ArrayList<String> lista = new ArrayList<>();
		if (s == null || s.isEmpty()) {
			return lista;
		}
		int i = 0;
		while (i < s.length()) {
			int j = i;
			while (j < s.length() && s.charAt(j) == s.charAt(i)) {
				j++;
			}
			int longitud = j - i;
			if (longitud >= 2) {
				lista.add(s.substring(i, j));
			}
			i = j;
		}
		return lista;
	}



	//Método m2
	public static ArrayList<String> m2(String s) {
		ArrayList<String> lista = new ArrayList<>();
		if (s == null) {
			return lista;
		}
		Matcher m = Pattern.compile("(.)\\1+").matcher(s);
		while (m.find()) {
			lista.add(m.group());
		}
		return lista;
		}

		
		
	//Método m3a
	public static Integer m3a(int[][] matriz) {
		if (matriz == null || matriz.length < 3 || matriz[0].length < 3) {
			return null;
		}
		Integer max = null;
		int filas = matriz.length;
		int columnas = matriz[0].length;
	}

		
	//Método m3b
		public static int[][] m3b(int tipo) {
			int filas, columnas, totalMinas;
			if (tipo == 1) {
				filas = 8;
				columnas = 8;
				totalMinas = 10;
			}else if (tipo == 2) {
				filas = 16;
				columnas = 16;
				totalMinas = 40;
			}else if (tipo == 3) {
				filas = 16;
				columnas = 30;
				totalMinas = 99;
			} else {
				return null;
			}

			int[][] tablero = new int[filas][columnas];
			Random r = new Random();
			int minasColocadas = 0;
		}
}
		

		