package model;

public class ConversorKmMillas {
	
	private static final double KM_A_MILLAS = 0.62;
	private static final double MILLAS_A_KM = 1.69;

	public double kmAMillas(double km){
		return km*KM_A_MILLAS;
	}
	
	public double MillasAKm(double millas) {
		return millas*MILLAS_A_KM;
	}
	
}
