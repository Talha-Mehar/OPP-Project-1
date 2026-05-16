public class PoliceOfficer{
	private String name;
	private String rank;
	private int maxCriminals;
	private int numOfCriminals;
	private Criminal [] criminals;

	public PoliceOfficer(){
		name = " ";
		rank = " ";
		maxCriminals = 0;
		numOfCriminals = 0;
	}
	public PoliceOfficer(String name,String rank,int maxCriminals){
		this.name = name;
		this.rank = rank;
		this.maxCriminals = maxCriminals;
		this.numOfCriminals = 0;
		this.criminals = new Criminal[50];
	}
	public void setName(String name){
		this.name = name;
	}
	public void setRank(String rank){
		this.rank = rank;
	}
	public void setMaxCriminals(int maxCriminals){
		this.maxCriminals = maxCriminals;
	}
	public String getName(){
		return name;
	}
	public String getRank(){
		return rank;
	}
	public int getMaxCriminals(){
		return maxCriminals;
	}
	public void assignCriminal(Criminal c){
		criminals[numOfCriminals]=c;
		numOfCriminals++;
	}
	public boolean hasSpaceForMoreCriminals(){
		if (numOfCriminals<maxCriminals){
			System.out.println("Yes Has Space for more criminal add");
			return true;
		}else{
			System.out.println("No there is no Space for more criminal add");
			return false;
		}
	}
	public String[] getCriminalNames(){
	    String[] name = new String[numOfCriminals];
		for (int i=0;i<numOfCriminals;i++){
			name[i] = criminals[i].getName();
		}
		return name;
	}
	public boolean isAssignedToCriminal(Criminal c){
		for (int i=0;i<maxCriminals;i++){
			if ( criminals[i].equals(c)){
				System.out.println("Yes this criminal is assigned");
				return true;
			}
		}
				System.out.println("No  this criminal is nor assigned");
				return false;
	}
	public void displayOfficerDetails(){
		System.out.println("Name: "+getName());
		System.out.println("Rank: "+getRank());
		System.out.println("No Of Criminals: "+numOfCriminals);
	}
	  public int getNumCriminals() {
        return numOfCriminals;
    }
}