package edu.agh.wfiis.solid.isp.task1;

class Printer implements OfficeDevice {
   
    public void print(String document) {
        System.out.println("Printer printing: " + document);
    }
    @Override
    public String action(String document,String nameOfAction) {
        print(document);
        return "";
    }
    @Override
    public String[] deviceRolesNames()
    {   
        return roles;
    }
    private String [] roles = {"print"};
}

