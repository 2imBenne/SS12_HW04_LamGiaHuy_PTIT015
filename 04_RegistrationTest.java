package com.example.demo.service;

import com.example.demo.dto.RegisterRequestDTO;
import com.example.demo.entity.Customer;
import com.example.demo.repository.CustomerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CustomerServiceTest {

    @Mock
    private CustomerRepository customerRepository;

    @InjectMocks
    private CustomerService customerService;

    private RegisterRequestDTO validRequest;

    @BeforeEach
    void setUp() {
        validRequest = new RegisterRequestDTO();
        validRequest.setFullName("Nguyễn Văn A");
        validRequest.setEmail("nva@gmail.com");
        validRequest.setPhone("0912345678");
        validRequest.setCitizenId("001090123456");
    }

    @Test
    void testRegister_Success() {
        // Arrange
        when(customerRepository.existsByEmail(anyString())).thenReturn(false);
        when(customerRepository.existsByPhone(anyString())).thenReturn(false);
        when(customerRepository.existsByCitizenId(anyString())).thenReturn(false);

        Customer mockCustomer = new Customer();
        mockCustomer.setId(1L);
        mockCustomer.setFullName(validRequest.getFullName());
        
        when(customerRepository.save(any(Customer.class))).thenReturn(mockCustomer);

        // Act
        Customer result = customerService.registerCustomer(validRequest);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals(validRequest.getFullName(), result.getFullName());
        verify(customerRepository, times(1)).save(any(Customer.class));
    }

    @Test
    void testRegister_Fail_EmailAlreadyExists() {
        // Arrange
        when(customerRepository.existsByEmail(validRequest.getEmail())).thenReturn(true);

        // Act & Assert
        Exception exception = assertThrows(RuntimeException.class, () -> {
            customerService.registerCustomer(validRequest);
        });

        assertEquals("Email đã tồn tại trong hệ thống!", exception.getMessage());
        verify(customerRepository, never()).save(any(Customer.class));
    }

    @Test
    void testRegister_Fail_PhoneAlreadyExists() {
        // Arrange
        when(customerRepository.existsByEmail(anyString())).thenReturn(false);
        when(customerRepository.existsByPhone(validRequest.getPhone())).thenReturn(true);

        // Act & Assert
        Exception exception = assertThrows(RuntimeException.class, () -> {
            customerService.registerCustomer(validRequest);
        });

        assertEquals("Số điện thoại đã tồn tại trong hệ thống!", exception.getMessage());
        verify(customerRepository, never()).save(any(Customer.class));
    }

    @Test
    void testRegister_Fail_CitizenIdAlreadyExists() {
        // Arrange
        when(customerRepository.existsByEmail(anyString())).thenReturn(false);
        when(customerRepository.existsByPhone(anyString())).thenReturn(false);
        when(customerRepository.existsByCitizenId(validRequest.getCitizenId())).thenReturn(true);

        // Act & Assert
        Exception exception = assertThrows(RuntimeException.class, () -> {
            customerService.registerCustomer(validRequest);
        });

        assertEquals("Số CCCD đã tồn tại trong hệ thống!", exception.getMessage());
        verify(customerRepository, never()).save(any(Customer.class));
    }
}
