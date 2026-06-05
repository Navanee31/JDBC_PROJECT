package dao;
import beans.Customer;
public interface CustomerDao {
    int save(Customer customer);
    Customer findById(int id);
    Customer findByMobile(String mobile);
}
