package edu.agh.wfiis.solid.isp.task1;

class MultiFunctionOfficeDevice implements OfficeDevice {
  
    @Override
    public String action(String document, String nameOfAction) {
        
        if(nameOfAction.equals(roles[0]))
            copy(document);
        else if(nameOfAction.equals(roles[1]))
            fax(document);
        else if(nameOfAction.equals(roles[2]))
            print(document);
        else if(nameOfAction.equals(roles[3]))
            return scan();
        return "";
    }
    
    @Override
    public String[] deviceRolesNames()
    {
        return roles;
    }

    public void copy(String document) {
        System.out.println("MultiFunctionDevice copying: " + document);
    }


    public void fax(String document) {
        System.out.println("MultiFunctionDevice sending fax: " + document);
    }

    public void print(String document) {
        System.out.println("MultiFunctionDevice printing: " + document);
    }

    public String scan() {
        String scannedContent = "Scanned content from MultiFunctionDevice";
        System.out.println("MultiFunctionDevice scanning...");
        return scannedContent;
    }
    private String [] roles = {"copy","fax","print","scan"};
}



