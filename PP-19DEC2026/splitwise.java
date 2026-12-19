import java.util.*;
/*

- Build: Splitwise Expense Splitter in ++/Java / Python supporting EQUAL, EXACT, and PERCENTAGE splits using the Strategy Pattern.
- Rule: No giant if/else blocks in main(). Adding a new split type later should only require adding a new class.

Example input : 
Test Case 1: EQUAL split
Enter Split Type: EQUAL
Enter Total Amount: 1200
Enter Number of Participants:4
Enter Participants:
Arun
Bala
Charan
David

Arun : 300.00
Bala : 300.00
Charan : 300.00
David : 300.00

Test Case 2: EXACT split
Enter Split Type: EXACT 
Enter Total Amount: 1200
Enter Number of Participants:4
Enter Participants:
Arun
Bala
Charan
David

Enter Split for Each Person: 
Arun : 300.00
Bala : 300.00
Charan : 300.00
David : 300.00

Test Case 3: PERCENTAGE split
Enter Split Type: PERCENTAGE
Enter Total Amount: 1200
Enter Number of Participants:4
Enter Participants:
Arun
Bala
Charan
David

Enter Split for Each Person (%) : 
Arun : 25.00
Bala : 25.00
Charan : 25.00
David : 25.00

*/


public class splitwise{

    static Scanner sc = new Scanner(System.in);
    
   static    enum splitType{
        EQUAL,
        EXACT,
        PERCENTAGE
    }

    private static class SplitStrategyGateway
    {
        public static SplitStrategy getSplitStrategy(splitType splitType)
        {
            switch (splitType)
            {
                case EQUAL:
                    return new EqualSplitStrategy();
                case EXACT:
                    return new ExactSplitStrategy();
                case PERCENTAGE:
                    return new PercentageSplitStrategy();
                default:
                    return null;
            }
        }
    }

    private interface SplitStrategy
    {
        void split(double totalAmount, Set<String> participants);
    }

    private static class EqualSplitStrategy implements SplitStrategy
    {
        @Override
        public void split(double totalAmount,Set<String> participants)
        {
            double equalAmount = totalAmount / participants.size();
            for(String participant : participants)
            {
                System.out.println(participant + " : " + String.format("%.2f", equalAmount));
            }
        }
    }

    private static class ExactSplitStrategy implements SplitStrategy
    {
        @Override
        public void split(double totalAmount,Set<String> participants)
        {
            System.out.println("Enter Split for Each Person: ");
            double totalSplitAmount = 0.0;
            for(String participant : participants)
            {
                System.out.print(participant + " : ");
                double amount = sc.nextDouble();
                System.out.println(participant + " : " + String.format("%.2f", amount));
                totalSplitAmount += amount;
            }

            if(totalSplitAmount != totalAmount)
            {
                System.out.println("Error: Total Split Amount (" + totalSplitAmount + ") does not match Total Amount (" + totalAmount + ")");
            }
        }
    }

    private static class PercentageSplitStrategy implements SplitStrategy
    {

         Map<String, Double> getPercentage(Set<String> participants)
        {
            Map<String, Double> percentageMap = new HashMap<>();
            System.out.println("Enter Split for Each Person (%) : ");
            Double totalPercentage = 0.0;
            for(String participant : participants)
            {
                System.out.print(participant + " : ");
                double percentage = sc.nextDouble();
                percentageMap.put(participant, percentage);
                totalPercentage += percentage;
            }
            if(totalPercentage != 100.0)
            {
                System.out.println("Error: Total Percentage (" + totalPercentage + ") does not equal 100%");
                return null;
            }

            return percentageMap;
             
        }
        @Override
        public void split(double totalAmount,Set<String> participants)
        {
            Map<String, Double> percentageMap = getPercentage(participants);
            if(percentageMap == null)
            {
                return;
            }
            for(Map.Entry<String, Double> entry : percentageMap.entrySet())
            {
                String participant = entry.getKey();
                double percentage = entry.getValue();
                double amount = (percentage / 100) * totalAmount;
                System.out.println(participant + " : " + String.format("%.2f", amount));
            }
        }         
    }



     
    public static void main(String[] args)
    {
        
        System.out.println("Enter Split Type: ");
        splitType splitType = splitType.valueOf(sc.nextLine().toUpperCase());
        System.out.println("Enter Total Amount: ");
        double totalAmount = sc.nextDouble();
        System.out.println("Enter Number of Participants: ");
        int numParticipants = sc.nextInt();


        sc.nextLine();
        Set<String> participants = new LinkedHashSet<>();
        System.out.println("Enter Participants: ");
        for(int i=0; i<numParticipants; i++)
        {
            String participant = sc.nextLine();
            participants.add(participant);
        }
       
        
        SplitStrategy strategy = SplitStrategyGateway.getSplitStrategy(splitType);

        if(strategy == null)
        {
            System.out.println("Invalid Split Type");
            return;
        }

        strategy.split(totalAmount, participants);
        
    }

}