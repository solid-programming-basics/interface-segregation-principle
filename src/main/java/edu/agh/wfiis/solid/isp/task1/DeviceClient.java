package edu.agh.wfiis.solid.isp.task1;

import java.util.List;

class DeviceClient {

    private static final List<OfficeDevice> DEVICES = List.of(
            new Printer(),
            new Scanner(),
            new MultiFunctionOfficeDevice()
    );

    void useDevices(){
        for (OfficeDevice device : DEVICES) {
            System.out.println("Using device: " + device.getClass().getSimpleName());

            device.use("Document");

            System.out.println("----------------------");
        }
    }
    public static void main(String[] args) {
        var client = new DeviceClient();
        client.useDevices();
    }
}