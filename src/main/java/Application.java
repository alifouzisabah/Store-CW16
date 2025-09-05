import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import model.Department;
import model.Employee;

public class Application {
    public static void main(String[] args) {
        EntityManagerFactory emf= Persistence.createEntityManagerFactory("postgresql-pu");
        EntityManager em=emf.createEntityManager();
        em.getTransaction().begin();
        Employee employee=new Employee();
        employee.setName("Ali");
        Department department=new Department();
        department.setName("IT1");
        em.persist(employee);
        em.persist(department);
        employee.setDepartment(department);
//        em.remove(employee);
        em.getTransaction().commit();
    }
}
