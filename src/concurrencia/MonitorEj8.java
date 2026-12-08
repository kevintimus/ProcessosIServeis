package concurrencia;

public class MonitorEj8 {
    private int lectores;
    private boolean escritores;
    public synchronized void openReading() {
        while (!canRead())
            waiting();
        lectores++;
    }
    private boolean canRead() {
        if (escritores) return false;
        return true;
    }
    public synchronized void closeReading() {
        lectores--;
        notifyAll();
    }
    public synchronized void openWriting() {
        while (!canWrite())
            waiting();
        escritores = true;
    }
    private boolean canWrite() {
        if (escritores || lectores > 0) return false;
        return true;
    }
    public synchronized void closeWriting() {
        escritores = false;
        notifyAll();
    }

    private synchronized void waiting() {
        try {
            wait();
        } catch (InterruptedException ignored) {
        }
    }
}
