public class Criminal{
	private String name;
	private String crime;
	private int age;
	private PoliceOfficer assignedOfficer;

	public Criminal(){
		name = " ";
		crime = " ";
		age = 20;
		assignedOfficer = null;
	}
	public Criminal(String name,String crime,int age){
		this.name = name;
		this.crime = crime;
		this.age = age;
	}
	public void setName(String name){
		this.name = name;
	}
	public void setCrime(String crime){
		this.crime = crime;
	}
	public void setAge( int age){
		this.age = age;
	}
	public void setAssignedOfficer(PoliceOfficer officer){
		this.assignedOfficer = officer;
	}
	public String getName(){
		return name;
	}
	public String getCrime(){
		return crime;
	}
	public int getAge(){
		return age;
	}
    public PoliceOfficer getAssignedOfficer(){
		return assignedOfficer;
	}
	public void displayCriminalDetails(){
		System.out.println("Criminal Name: "+getName());
		System.out.println("Crime: "+getCrime());
		System.out.println("Criminal Age: "+getAge());
		if (assignedOfficer != null)
       System.out.println("Police Officer Name: " + assignedOfficer.getName());
       else
      System.out.println("Police Officer Name: None");
	}
	public void assignedOfficer(PoliceOfficer officer){
		this.assignedOfficer = officer;
	}
	public boolean isJuvenile(){
		if (age<18){
			System.out.println("Yes this criminal is Juvenile");
			return true;
		}else{
			System.out.println("No this criminal is Juvenile");
			return false;
		}
	}
	public boolean hasSeriousCrime(){
		if (crime.equalsIgnoreCase("murder") || crime.equalsIgnoreCase("terrorism")){
			System.out.println("Yes the Crime is Serious");
			return true;
		}else{
			System.out.println("No this Crime is Not Serious");
			return false;
		}
	}
	public String getAssignedOfficerName(){
    if (assignedOfficer == null)
        return "None";
    return assignedOfficer.getName();
 }
}