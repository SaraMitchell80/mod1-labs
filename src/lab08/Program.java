package lab08;

public class Program {

	public static void main(String[] args) {
		Manager mgr = new Manager("Dave", "Factory Manager");
		
		Employee worker1 = new Employee("Tom", "Packer");
		Employee worker2 = new Employee("Sara", "Assembler");
		
		SkilledWorker welder = new SkilledWorker("Sam", "Welder");
		welder.addSkill("MIG Welding");
		welder.addSkill("Safety");
		
		SkilledWorker teaMaker = new SkilledWorker("Penny", "Tea Maker");
		teaMaker.addSkill("Coffee stirrer");
		teaMaker.addSkill("Brew Master");

		mgr.addEmployee(worker1);
		mgr.addEmployee(worker2);
		mgr.addEmployee(welder);
		mgr.addEmployee(teaMaker);

		System.out.println(mgr.getInfo());

	}

}
