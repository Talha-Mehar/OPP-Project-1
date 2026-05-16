public class PoliceStation{
	private String name;
	private String address;
	private PoliceOfficer[] officers;
	private Criminal[] criminals;
	private int maxOfficers;
	private int maxCriminals;
	private int numOfOfficers;
	private int numOfCriminals;

	public PoliceStation(){
		name = " ";
		address = " ";
		maxOfficers = 0;
		maxCriminals = 0;
	}
	public PoliceStation(String name,String address,int maxOfficers,int maxCriminals){
		this.name = name;
		this.address = address;
		this.maxOfficers = maxOfficers;
		this.maxCriminals = maxCriminals;
	    officers = new PoliceOfficer[maxOfficers];
        criminals = new Criminal[maxCriminals];
        numOfOfficers = 0;
        numOfCriminals = 0;
	}
	public void setName(String name){
		this.name = name;
	}
	public void setAddress(String address){
		this.address = address;
	}
	public String getname(){
		return name;
	}
	public String getAddress(){
		return address;
	}
	public void addCriminal(Criminal c){
		criminals[numOfCriminals]=c;
		numOfCriminals++;
	}
	public void addOfficer(PoliceOfficer o){
		officers[numOfOfficers]=o;
		numOfOfficers++;
	}
     public PoliceOfficer getOfficerWithMostCriminals(){
        PoliceOfficer max = officers[0];
        for (int i = 1; i < numOfOfficers; i++) {
            if (officers[i].getNumCriminals() > max.getNumCriminals())
                max = officers[i];
        }
        return max;
    }
    public Criminal findCriminalByName(String name) {
        for (int i = 0; i < numOfCriminals; i++) {
            if (criminals[i].getName().equalsIgnoreCase(name))
                return criminals[i];
        }
        return null;
    } 
    public boolean isOverCapacity() {
        if (numOfOfficers > maxOfficers || numOfCriminals > maxCriminals) {
        	return true;
        }
        return false;
    }
    public void displayStationDetails() {
        System.out.println("Station: " + name);
        System.out.println("Address: " + address);
        System.out.println("Officers: " + numOfOfficers);
        System.out.println("Criminals: " + numOfCriminals);
    }
  }

