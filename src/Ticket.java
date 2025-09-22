public class Ticket
{
    private static int counter = 1;
    private final int id;
    private final String title;
    private final String description;
    private String status;

    public Ticket(String title, String description)
    {
        this.id = counter++;
        this.title = title;
        this.description = description;
        this.status = "Open";
    }

    public int getId()
    {
        return id;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String newStatus)
    {
        this.status = newStatus;
    }

    @Override
    public String toString()
    {
        return "Ticket ID: " + id +
                "\nTitle: " + title +
                "\nDescription: " + description +
                "\nStatus: " + status + "\n";
    }
}
