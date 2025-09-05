package FunctionsConcept;

public class MethodConcept {

	public void test() {

	}


	public void name() {

	}

	public int calculateSalary(int basic,int bonus,int tax,boolean isBonusApplicable,int performanceBonus ) {

		int finalSalary = basic + bonus - tax;
		if(isBonusApplicable) {
			finalSalary =  finalSalary+performanceBonus;
		}
		return finalSalary;
	}


	public static void main(String[] args) {

		MethodConcept obj = new MethodConcept();
		int finalctc = obj.calculateSalary(1000, 500, 100, true, 300);
		System.out.println("your final ctc is " + finalctc);

	}

}
