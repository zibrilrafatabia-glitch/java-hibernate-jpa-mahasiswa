import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class MainApp {
    public static void main(String[] args) {
        // Inisialisasi Hibernate
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Session session = factory.openSession();
        
        try {
            session.beginTransaction();

            // Membuat data baru (Ganti dengan Nama dan NIM kamu)
            Mahasiswa mhs = new Mahasiswa();
            mhs.setNama("M Zibril Tafa Tabia");
            mhs.setNim("I.2510056");

            // Simpan data
            session.save(mhs);
            session.getTransaction().commit();
            
            System.out.println("--- BERHASIL! Data Mahasiswa telah tersimpan ke database ---");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
            factory.close();
        }
    }
}