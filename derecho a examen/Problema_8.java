class Problema_8{
	 public static void main (String args[]){
	double ahorro_acomulado = 0;
	for (int i = 1; i <= 12; i++){
		ahorro_acomulado = ahorro_acomulado + 500;
		double interes = ahorro_acomulado * 0.02;
		ahorro_acomulado = ahorro_acomulado + interes;
		System.out.printf("Mes %d: %.2f\n", i, ahorro_acomulado);
		System.out.println("  ");
	}
	System.out.println("Ahorro total: " + ahorro_acomulado);
	}
}