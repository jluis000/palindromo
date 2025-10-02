package org.generation;

public class Palindrome {
	public boolean isPalindrome(String text) {
		String texto = text.toLowerCase().replaceAll("\\s+", "");
	    int izquierda = 0;
	    int derecha = texto.length() - 1;

	    while (izquierda < derecha) {
	        if (texto.charAt(izquierda) != texto.charAt(derecha)) {
	            return false;
	        }
	        izquierda++;
	        derecha--;
	    }

	    return true;
	}
}
