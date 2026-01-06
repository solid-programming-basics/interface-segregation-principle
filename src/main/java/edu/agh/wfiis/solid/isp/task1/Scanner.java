package edu.agh.wfiis.solid.isp.task1;

class Scanner implements OfficeDevice {
    
    @Override
    public String action(String document, String nameOfAction) {
       return scan();
    }

    public String scan() {
        String scannedContent = "Scanned content from Scanner.";
        System.out.println("Scanning document...");
        return scannedContent;
    }

    @Override
    public String[] deviceRolesNames()
    {
        return roles; 
    }
    private String [] roles = {"scan"};
}

