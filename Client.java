package TPSOFIA;

public class Client {
public static void main(String[]args) {
	
	ProgramFactory p1= new ProgramFactory();
	p1.createProgramme(1).go();
	p1.createProgramme(2).go();
	p1.createProgramme(3).go();

	
	
}
}
