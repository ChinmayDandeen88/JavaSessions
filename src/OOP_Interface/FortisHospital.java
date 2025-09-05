package OOP_Interface;

public class FortisHospital extends Medical implements USMedical,UKMedical,IndianMedical {

	@Override
	public void PhysioServices() {
		System.out.println("Fortis Hospital - PhysioServices US medical");
		
	}

	@Override
	public void OncologyServices() {
		System.out.println("Fortis Hospital - OncologyServices from US medical ");
		
	}

	@Override
	public void dentalSevices() {
		System.out.println("Fortis Hospital - dentalSevices US medical");
		
	}

	@Override
	public void OrthoServices() {
		System.out.println("Fortis Hospital - OrthoServices from UK medical ");
		
	}

	@Override
	public void PediatricServices() {
		System.out.println("Fortis Hospital - PediatricServices from UK medical ");
		
	}

	@Override
	public void neuroSevices() {
		System.out.println("Fortis Hospital - neuroSevices from UK medical ");
		
	}

	@Override
	public void ENTServices() {
		System.out.println("Fortis Hospital - neuroSevices from Indian medical ");
		
	}

	@Override
	public void CardioServices() {
		System.out.println("Fortis Hospital - neuroSevices from Indian medical ");
	}
	
	// Individual method 
	public void MedialTraining() {
		System.out.println("Fortis Hospital - Individual- MedicalTraining ");
	}
	public void Optservices() {
		System.out.println("Fortis Hospital - Individual- Optservices");
	}

	
	@Override
	public void EmergencyServices() {
		System.out.println("Fortis Hospital EmergencyServices");
	}
	
	@Override
	public void medicalRnD() {
		System.out.println("Fortis Hospital's Medical R&D....");
	}

	@Override
	public void CovidVaccination() {
		System.out.println("covid vaccination from Fortis Hospital...");	
	}
	
	// @Override should not be written here.
	public static void PrintBilling() { // static method US billing cannot be over riding in other class
		System.out.println("Fortis hospital of billing...");
	}
	
	@Override // "default" methods are overriden in child class with public keyword - method overriding
	public void medicalrecords() {
		System.out.println("Fortis Hospital medical records....");
	}

}
