package org.example.model;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class SystemConfig {
    
    @Value("Chi nhanh Ha Noi")
    private String branchName;
    
    @Value("08:00")
    private String openingHour;
    
    public String getBranchName() {
        return branchName;
    }
    
    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }
    
    public String getOpeningHour() {
        return openingHour;
    }
    
    public void setOpeningHour(String openingHour) {
        this.openingHour = openingHour;
    }
    
    public void displayConfig() {
        System.out.println("Thong tin cau hinh he thong");
        System.out.println("Ten chi nhanh: " + branchName);
        System.out.println("Gio mo cua: " + openingHour);
    }
}
