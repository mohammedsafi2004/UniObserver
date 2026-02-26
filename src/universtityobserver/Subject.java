package universtityobserver;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */

/**
 *
 * @author pc
 */
import java.util.List;

public interface Subject {
    void registerObserver(Observer observer);  // لتسجيل المراقبين
    void removeObserver(Observer observer);    // لإزالة المراقبين
    void notifyObservers();                    // لإبلاغ المراقبين بالتغييرات
}