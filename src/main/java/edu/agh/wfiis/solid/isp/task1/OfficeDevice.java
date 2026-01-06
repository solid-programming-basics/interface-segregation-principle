package edu.agh.wfiis.solid.isp.task1;

interface OfficeDevice {
    String action(String document,String nameOfAction);
    String[] deviceRolesNames();
}

