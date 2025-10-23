

public class BilleteraParque {
    private int tickets;
    private static boolean festivo = false;

    public BilleteraParque(){
        this.tickets = 0;
    }

    public BilleteraParque(int tickets){
        this.tickets = tickets;
    }

    public final int getTickets(){
        return tickets;
    }

    public final void setTickets(int tickets){
        this.tickets = tickets;
    }

    public static void setFestivo(){
        festivo = !festivo;;
    }
    public static boolean getFestivo() {
        return festivo;
    }

    public void agregarTickets(int tickets){
        if (tickets == 5) {
            this.tickets += 10;
        } else {
            this.tickets = tickets;
        }
    }

    public boolean removerTickets(int tickets){
        if (tickets < 0){
            return false;
        }
        if(this.tickets >= tickets){
            this.tickets -= tickets;
            return true;
        }
        return false;
    }
}