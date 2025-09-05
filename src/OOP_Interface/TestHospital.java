package OOP_Interface;

public class TestHospital {

	public static void main(String[] args) {
		
		FortisHospital fh = new FortisHospital();
		fh.PhysioServices();
		fh.OncologyServices();
		fh.dentalSevices();
		fh.OncologyServices();
		fh.PediatricServices();
		fh.CardioServices();
		fh.ENTServices();
		
		fh.MedialTraining();
		fh.Optservices();
		
		fh.medicalRnD();// overrides child class method.
		// fh.medicalNews();// fetches parents class method as it is not overridden 
		Medical.medicalNews(); // static methods are called my class name
		
		fh.medicalrecords(); // overridden method will be executed here -- child class Fortis is done 
		
		fh.CovidVaccination();
		System.out.println(fh.MIN_FEE);
		System.out.println(FortisHospital.MIN_FEE);
		System.out.println(USMedical.MIN_FEE);
		// USMedical.MIN_FEE = 120; cannot be altered as Interface variables are also FINAL in nature
		
		USMedical.PrintBilling();
		FortisHospital.PrintBilling();
		
		System.out.println("--------------------------------------------------------");
		// TOP casting 
		USMedical us = new FortisHospital();
		us.OncologyServices();
		us.PhysioServices();
		us.dentalSevices();
		us.EmergencyServices();
		us.CovidVaccination();
		
		USMedical.PrintBilling(); // static method of interface can be accessed by interface name 
								  // same thing cannot be done by its class name in interface concept
		
		System.out.println("------------------------OOOOOOOOOOOOO--------------------------------");
		UKMedical ukm= (UKMedical)us; // INTERFACE TO INTERFACE CASTING
		ukm.OrthoServices();
		
		
		System.out.println("--------------------------------------------------------");
		UKMedical uk = new FortisHospital();
		uk.OrthoServices();
		uk.PediatricServices();
		uk.neuroSevices();
		uk.CovidVaccination();
		
		System.out.println("--------------------------------------------------------");
		IndianMedical in = new FortisHospital();
		in.CardioServices();
		in.ENTServices();
		in.EmergencyServices();
		in.CovidVaccination();
		
		System.out.println("------------------------OOOOOOOOOOOOO--------------------------------");

		
	}

}
