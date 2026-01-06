package edu.agh.wfiis.solid.isp.task1;

class Scanner extends OfficeDevice implements Scanning  {
    @Override
    public String scan() {
        String scannedContent = "Scanned content from Scanner.";
        System.out.println("Scanning document...");
        return scannedContent;
    }

    @Override
    public void use(String document){
        scan();
    }

}

