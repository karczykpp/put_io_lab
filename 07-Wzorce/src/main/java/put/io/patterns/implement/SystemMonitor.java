package put.io.patterns.implement;

import oshi.SystemInfo;
import oshi.hardware.HardwareAbstractionLayer;
import oshi.software.os.OperatingSystem;

import java.util.ArrayList;
import java.util.List;

public class SystemMonitor {

    private SystemInfo si;

    private HardwareAbstractionLayer hal;

    private OperatingSystem os;

    private SystemState lastSystemState = null;

    public interface SystemStateObserver{
        public void update(SystemMonitor monitor);
    }

    private List<SystemStateObserver> observers = new ArrayList<SystemStateObserver>();

    public void addSystemObserver(SystemStateObserver observer){
        this.observers.add(observer);
    }

    public void removeSystemObserver(SystemStateObserver observer){
        this.observers.remove(observer);
    }

    public void notifyObservers(){
        for(SystemStateObserver observer : this.observers){
            observer.update(this);
        }
    }



    public SystemMonitor(){
        si = new SystemInfo();
        hal = si.getHardware();
        os = si.getOperatingSystem();

    }

    public void probe(){

        // Get current state of the system resources
        double cpuLoad = hal.getProcessor().getSystemLoadAverage(1)[0];
        double cpuTemp = hal.getSensors().getCpuTemperature();
        double memory = hal.getMemory().getAvailable() / 1000000;
        int usbDevices = hal.getUsbDevices(false).size();



        lastSystemState = new SystemState(cpuLoad, cpuTemp, memory, usbDevices);


        // Run garbage collector when out of memory
        if (lastSystemState.getAvailableMemory() < 200.00){
            System.out.println("> Running garbage collector...");
        }

        // Increase CPU cooling if the temperature is to high
        if (lastSystemState.getCpuTemp() > 60.00){
            System.out.println("> Increasing cooling of the CPU...");
        }

        notifyObservers();
    }

    public SystemState getLastSystemState() {
        return lastSystemState;
    }

    public static class SystemCoolerObserver implements SystemMonitor.SystemStateObserver{
        @Override
        public void update(SystemMonitor monitor){
            SystemState state = monitor.getLastSystemState();
            if(state.getCpuTemp() > 60.0) {
                System.out.println("> Increasing cooling of the CPU");
            }
        }
    }

    public static class USBDeviceObserver implements SystemMonitor.SystemStateObserver{
        private int lastUsbDevices = 0;
        @Override
        public void update(SystemMonitor monitor){
            SystemState state = monitor.getLastSystemState();
            if(state.getUsbDevices() != lastUsbDevices){
                System.out.println(">USB decives count changed: " + state.getUsbDevices());
                lastUsbDevices  = state.getUsbDevices();
            }
        }
    }

    public static class SystemGarbageCollectorObserver implements SystemMonitor.SystemStateObserver{
        @Override
        public void update(SystemMonitor monitor){
            if(monitor.getLastSystemState().getAvailableMemory() < 200){
                System.out.println("Running garbage collector");
            }
        }
    }

    public static class SystemInfoObserver implements SystemStateObserver {
        @Override
        public void update(SystemMonitor monitor) {
            SystemState state = monitor.getLastSystemState();

            System.out.println("============================================");
            System.out.println(String.format("CPU Load: %2.2f%%", state.getCpu()));
            System.out.println(String.format("CPU temperature: %.2f C", state.getCpuTemp()));
            System.out.println(String.format("Available memory: %.2f MB", state.getAvailableMemory()));
            System.out.println(String.format("USB devices: %d", state.getUsbDevices()));
        }
    }
}
