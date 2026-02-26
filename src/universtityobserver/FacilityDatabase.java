package universtityobserver;

import java.util.ArrayList;
import java.util.List;

public class FacilityDatabase implements Subject {
    private List<Observer> observers = new ArrayList<>();
    private String newFacility;

    public void addNewFacility(String facilityName) {
        this.newFacility = facilityName;
        notifyObservers();  // عند إضافة مرفق جديد، يتم إبلاغ المراقبين
    }

    public void registerObserver(Observer observer) {
        observers.add(observer);
    }

    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update("تم إضافة مرفق جديد: " + newFacility);  // إرسال التحديثات للمراقبين
        }
    }
}