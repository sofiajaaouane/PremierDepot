package TPSOFIA;

public class ProgramFactory  {
public ProgramFactory() {
	
}
public static ProgrammeInterface createProgramme(int a) {
	if(a==1) {
	return new Programme1();
		
	}
	else if(a==2) {
		return new  Programme2();
			
		}
	else {
		return new  Programme3();
			
		}
	
}







}
