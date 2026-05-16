public class Investigation{
	private String date;
	private String time;
	private Criminal criminal;
	private PoliceOfficer officer;

	public Investigation(){
		date = " ";
		time = " ";
	}
	public Investigation(Criminal criminal,PoliceOfficer officer,String date,String time){
		this.date = date;
		this.time = time;
		this.criminal = criminal;
		this.officer = officer;
	}
	public void setDate(String date){
		this.date = date;
	}
	public void setTime(String time){
		this.time = time;
	}
	public String getDate(){
		return date;
	}
	public String getTime(){
		return time;
	}
	public boolean isOfficerValidForCriminal() {
    return officer.isAssignedToCriminal(criminal);
  }
  public boolean isScheduledInEvening(){
  	if (time.compareTo("17:00") > 0){
        return true;
    }
    return false;
  }
  public String getInvestigationSummary() {
        return "Investigation of " + criminal.getName() + " by " + officer.getName();
    }
    public void displayInvestigationDetails() {
        System.out.println("Criminal: " + criminal.getName());
        System.out.println("Officer: " + officer.getName());
        System.out.println("Date: " + date);
        System.out.println("Time: " + time);
    }
}