import java.util.ArrayList;

public class TicketSystem
{
    private final ArrayList <Ticket> tickets = new ArrayList<>();

    public void createTicket(String title, String description)
    {
        Ticket ticket = new Ticket(title, description);
        tickets.add(ticket);
        System.out.println("Ticket Successfully with ID: " + ticket.getId());
    }

    public void viewTickets()
    {
        if (tickets.isEmpty())
        {
            System.out.println("No Tickets Available.");
        }
        else
        {
            for (Ticket ticket : tickets)
            {
                System.out.println(ticket);
            }
        }
    }

    public void updateTicketStatus(int id, String newStatus)
    {
        for (Ticket ticket : tickets)
        {
            if (ticket.getId() == id)
            {
                ticket.setStatus(newStatus);
                System.out.println("Ticket " + id + "updated to status: " + newStatus);
            }
        }
        System.out.println("Ticket with ID " + id + "not found.");
    }
}
