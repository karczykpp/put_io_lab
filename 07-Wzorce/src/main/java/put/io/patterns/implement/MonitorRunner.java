package put.io.patterns.implement;

public class MonitorRunner {

    public static void main(String args[]){
        SystemMonitor monitor = new SystemMonitor();

        SystemMonitor.SystemStateObserver infObserver = new SystemMonitor.SystemInfoObserver();
        SystemMonitor.SystemStateObserver gcObserver = new SystemMonitor.SystemGarbageCollectorObserver();
        SystemMonitor.SystemStateObserver coolerObserver = new SystemMonitor.SystemCoolerObserver();
        SystemMonitor.SystemStateObserver usbObserver = new SystemMonitor.USBDeviceObserver();

        // Dodajemy ich do monitora
        monitor.addSystemObserver(infObserver);
        monitor.addSystemObserver(gcObserver);
        monitor.addSystemObserver(coolerObserver);
        monitor.addSystemObserver(usbObserver);

        while (true) {

            monitor.probe();

            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

}
