public class Test{
    public static void main(String[] args) {

        PoliceStation station = new PoliceStation("Central Police Station", "Gujranwala", 5, 10);

        PoliceOfficer officer1 = new PoliceOfficer("Ali", "Inspector", 3);
        PoliceOfficer officer2 = new PoliceOfficer("Sara", "Sub-Inspector", 3);

        Criminal criminal1 = new Criminal("Ahmed", "theft", 17);
        Criminal criminal2 = new Criminal("Bilal", "murder", 25);
        Criminal criminal3 = new Criminal("Umar", "robbery", 20);
        Criminal criminal4 = new Criminal("Zara", "terrorism", 22);

        officer1.assignCriminal(criminal1); 
        officer1.assignCriminal(criminal2); 
        officer2.assignCriminal(criminal3); 
        officer2.assignCriminal(criminal4);

        station.addOfficer(officer1);
        station.addOfficer(officer2);

        station.addCriminal(criminal1);
        station.addCriminal(criminal2);
        station.addCriminal(criminal3);
        station.addCriminal(criminal4);

        System.out.println("**** Officer Details ****");
        officer1.displayOfficerDetails();
        officer2.displayOfficerDetails();

        System.out.println("**** Criminal Details ****");
        criminal1.displayCriminalDetails();
        criminal2.displayCriminalDetails();
        criminal3.displayCriminalDetails();
        criminal4.displayCriminalDetails();

        // Display Police Station summary
        System.out.println("\n===== Police Station Summary =====");
        station.displayStationDetails();

        // 7️⃣ Perform checks
        System.out.println("\n===== Checks =====");
        System.out.println(criminal1.getName() + " is juvenile? " + criminal1.isJuvenile());
        System.out.println(criminal2.getName() + " has serious crime? " + criminal2.hasSeriousCrime());

        PoliceOfficer maxOfficer = station.getOfficerWithMostCriminals();
        System.out.println("Officer with most criminals: " + maxOfficer.getName());

        System.out.println("Station over capacity? " + station.isOverCapacity());

        Investigation investigation1 = new Investigation(criminal1, officer1, "2026-02-11", "16:00");
        Investigation investigation2 = new Investigation(criminal2, officer2, "2026-02-11", "18:30"); 

        System.out.println("******Investigation 1******");
        System.out.println("Is officer valid " + investigation1.isOfficerValidForCriminal());
        System.out.println("Scheduled in evening " + investigation1.isScheduledInEvening());
        System.out.println("Summary: " + investigation1.getInvestigationSummary());
        investigation1.displayInvestigationDetails();

        System.out.println("******Investigation 2******");
        System.out.println("Is officer valid? " + investigation2.isOfficerValidForCriminal() );
        System.out.println("Scheduled in evening? " + investigation2.isScheduledInEvening());
        System.out.println("Summary: " + investigation2.getInvestigationSummary());
        investigation2.displayInvestigationDetails();

    }
}
