package vn.rikkei.cinemabox.customer;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.rikkei.cinemabox.common.PageResponse;
import vn.rikkei.cinemabox.common.ResourceNotFoundException;
import vn.rikkei.cinemabox.common.ConflictException;

@Service
@Transactional(readOnly = true)
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public CustomerResponse getById(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy khách hàng id=" + id));
        return CustomerResponse.from(customer);
    }

    @Transactional
    public CustomerResponse create(CustomerRequest request) {
        if (customerRepository.existsByEmail(request.email())) {
            throw new ConflictException("Email đã tồn tại");
        }
        Customer customer = new Customer();
        customer.setFullName(request.fullName().trim());
        customer.setEmail(request.email());
        customer.setPhone(request.phone());
        customer.setMemberLevel(request.memberLevel() == null ? "STANDARD" : request.memberLevel());
        return CustomerResponse.from(customerRepository.save(customer));
    }

    public PageResponse<CustomerResponse> list(int page, int size, String memberLevel) {
        if (page < 0 || size < 1 || size > 25) {
            throw new IllegalArgumentException("page hoặc size không hợp lệ");
        }
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());
        Page<Customer> customerPage;
        if (memberLevel == null) {
            customerPage = customerRepository.findAll(pageable);
        } else {
            if (!memberLevel.equals("STANDARD") && !memberLevel.equals("GOLD")) {
                throw new IllegalArgumentException("memberLevel không hợp lệ");
            }
            customerPage = customerRepository.findByMemberLevel(memberLevel, pageable);
        }
        List<CustomerResponse> content = customerPage.getContent().stream()
                .map(CustomerResponse::from)
                .toList();
        return new PageResponse<>(content, customerPage.getNumber(), customerPage.getSize(),
                customerPage.getTotalElements(), customerPage.getTotalPages());
    }



}