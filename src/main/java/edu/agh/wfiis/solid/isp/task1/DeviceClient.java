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
            String[] nameOfAction = device.deviceRolesNames();
            for(int i=0;i<nameOfAction.length;i++)
            {
                String document = "Document to "+nameOfAction[i];
                String result = device.action(document,nameOfAction[i]);
                
                if(!result.isEmpty())
                    System.out.println("Scanned content: " + result);
            }

            System.out.println("----------------------");
        }
    }
    public static void main(String[] args) {
        var client = new DeviceClient();
        client.useDevices();
    }
}