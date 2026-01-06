package edu.agh.wfiis.solid.isp.task1;

class Printer extends OfficeDevice implements Printing {

    @Override
    public void use(String document){
        print(document);
    }
    @Override
    public void print(String document) {
        System.out.println("Printer printing: " + document);
    }



}

