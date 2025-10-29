import java.util.Scanner;

public class Ejemplo1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Ingrese segundos desde medianoche: ");
        int segs = sc.nextInt();

        
        Reloj r1 = new Reloj(segs);
        System.out.println("Reloj inicial: " + r1);

        // Tick 10 veces
        for(int i = 1; i <= 10; i++) {
            r1.tick();
            System.out.println("Tick " + i + ": " + r1);
        }

        
        Reloj r2 = new Reloj(5000);
        Reloj diff = r1.restaReloj(r2);
        System.out.println("Diferencia entre r1 y r2: " + diff);

        sc.close();
    }
}


class Reloj {
    private int hours, minutes, seconds;

   
    public Reloj() { this(12, 0, 0); }

   
    public Reloj(int h, int m, int s) {
        hours = h; minutes = m; seconds = s;
    }

   
    public Reloj(int totalSeconds) { setReloj(totalSeconds); }

 
    public void setReloj(int totalSeconds) {
        totalSeconds = totalSeconds % (24*3600);
        hours = totalSeconds / 3600;
        minutes = (totalSeconds % 3600) / 60;
        seconds = totalSeconds % 60;
    }

    
    public int getHours() { return hours; }
    public int getMinutes() { return minutes; }
    public int getSeconds() { return seconds; }

    
    public void setHours(int h) { hours = h; }
    public void setMinutes(int m) { minutes = m; }
    public void setSeconds(int s) { seconds = s; }

    
    public void tick() { setReloj(toSeconds()+1); }
    public void tickDecrement() { setReloj(toSeconds()-1); }

    
    public void addReloj(Reloj otro) { setReloj(toSeconds() + otro.toSeconds()); }
    public Reloj restaReloj(Reloj otro) { return new Reloj(toSeconds() - otro.toSeconds()); }

    
    private int toSeconds() { return hours*3600 + minutes*60 + seconds; }

    
    public String toString() {
        return String.format("[%02d:%02d:%02d]", hours, minutes, seconds);
    }
}