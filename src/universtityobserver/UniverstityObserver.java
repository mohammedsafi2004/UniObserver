/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package universtityobserver;

/**
 *
 * @author pc
 */
public class UniverstityObserver {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
     // إنشاء الكائنات
        FacilityDatabase facilityDatabase = new FacilityDatabase();
        UserDisplay user1 = new UserDisplay("أحمد");
        UserDisplay user2 = new UserDisplay("فاطمة");

        // تسجيل المراقبين
        facilityDatabase.registerObserver(user1);
        facilityDatabase.registerObserver(user2);

        // إضافة مرفق جديد
        facilityDatabase.addNewFacility("كلية الهندسة");

        // إزالة أحد المراقبين
        facilityDatabase.removeObserver(user1);

        // إضافة مرفق آخر
        facilityDatabase.addNewFacility("المكتبة المركزية");
    }
    
}
