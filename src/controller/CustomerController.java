package controller;

import model.Customer;

import java.util.ArrayList;
import java.util.List;

/**
 * Lop CustomerController - quan ly danh sach Customer (add/edit/remove/search).
 */
public class CustomerController {

    private List<Customer> customerList;

    public CustomerController() {
        this.customerList = new ArrayList<>();
    }

    public List<Customer> getCustomerList() {
        return customerList;
    }

    /**
     * Them moi khach hang vao danh sach.
     */
    public boolean addCustomer(Customer customer) {
        if (customer == null) {
            return false;
        }
    
        if (searchCustomerById(customer.getId()) != null) {
            System.out.println("Customer co id=" + customer.getId() + " da ton tai.");
            return false;
        }
        customerList.add(customer);
        return true;
    }

    /**
     * Sua thong tin khach hang
     */
    public boolean editCustomer(int id, String name, String email, String phoneNo,
                                 String username, String address, String cardNo) {
        Customer c = searchCustomerById(id);
        if (c == null) {
            System.out.println("Khong tim thay customer co id=" + id);
            return false;
        }
        if (name != null && !name.isEmpty()) c.setName(name);
        if (email != null && !email.isEmpty()) c.setEmail(email);
        if (phoneNo != null && !phoneNo.isEmpty()) c.setPhoneNo(phoneNo);
        if (username != null && !username.isEmpty()) c.setUsername(username);
        if (address != null && !address.isEmpty()) c.setAddress(address);
        if (cardNo != null && !cardNo.isEmpty()) c.setCardNo(cardNo);
        return true;
    }

    /**
     * Xoa khach hang theo id.
     */
    public boolean removeCustomer(int id) {
        Customer c = searchCustomerById(id);
        if (c == null) {
            System.out.println("Khong tim thay customer co id=" + id);
            return false;
        }
        customerList.remove(c);
        return true;
    }

    /**
     * Tim khach hang theo id, tra ve null neu khong co.
     */
    public Customer searchCustomerById(int id) {
        for (Customer c : customerList) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    /**
     * Tim khach hang theo ten (khong phan biet hoa thuong, tim gan dung).
     */
    public List<Customer> searchCustomerByName(String name) {
        List<Customer> result = new ArrayList<>();
        if (name == null) {
            return result;
        }
        for (Customer c : customerList) {
            if (c.getName() != null && c.getName().toLowerCase().contains(name.toLowerCase())) {
                result.add(c);
            }
        }
        return result;
    }

    public void printAllCustomers() {
        if (customerList.isEmpty()) {
            System.out.println("Danh sach khach hang dang rong.");
            return;
        }
        for (Customer c : customerList) {
            System.out.println(c);
        }
    }
}
