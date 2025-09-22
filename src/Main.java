import java.util.Scanner;

class TicketRaisingSystem
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        TicketSystem ticketSystem = new TicketSystem();
        int choice;

        do
        {
            System.out.println("\n====== Ticket Raising System ======");
            System.out.println("1. Raise a Ticket");
            System.out.println("2. View All Ticket");
            System.out.println("3. Update Ticket Status");
            System.out.println("4. Exit");

            System.out.print("Enter your Choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice)
            {
                case 1:
                    System.out.print("Enter Ticket Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter Ticket Description: ");
                    String desc = scanner.nextLine();
                    ticketSystem.createTicket(title, desc);
                    break;

                case 2:
                    ticketSystem.viewTickets();
                    break;

                case 3:
                    System.out.print("Enter Ticket ID to Update: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter new Status (Open/In Progress/Closed): ");
                    String status = scanner.nextLine();
                    ticketSystem.updateTicketStatus(id, status);
                    break;

                case 4:
                    System.out.println("Bye, Exiting...");
                    break;

                default:
                    System.out.println("Invalid Choice, Please Try Again.");
            }
        }
        while (choice != 4);
    }
}