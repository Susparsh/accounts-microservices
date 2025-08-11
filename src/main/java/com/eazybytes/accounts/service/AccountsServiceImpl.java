package com.eazybytes.accounts.service;

import com.eazybytes.accounts.constants.AccountsConstants;
import com.eazybytes.accounts.dto.AccountsDto;
import com.eazybytes.accounts.dto.CustomerDto;
import com.eazybytes.accounts.dto.ResponseDto;
import com.eazybytes.accounts.entity.Accounts;
import com.eazybytes.accounts.entity.Customer;
import com.eazybytes.accounts.exceptions.CustomerAlreadyExistsException;
import com.eazybytes.accounts.exceptions.ResourceNotFoundException;
import com.eazybytes.accounts.mapper.AccountsMapper;
import com.eazybytes.accounts.mapper.CustomerMapper;
import com.eazybytes.accounts.repository.AccountsRepository;
import com.eazybytes.accounts.repository.CustomerRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
public class AccountsServiceImpl implements IAccountsService {

    @Autowired
    RestTemplate restTemplate;

    private AccountsRepository accountsRepository;
    private CustomerRepository customerRepository;

    @Override
    public void createAccount(CustomerDto customerDto){
        Customer customer = CustomerMapper.mapToCustomer(customerDto, new Customer());
        Optional<Customer> optionalCustomer = customerRepository.findByMobileNumber(customerDto.getMobileNumber());
        if(optionalCustomer.isPresent()){
            throw new CustomerAlreadyExistsException("Customer already registered with given mobile number : " + customerDto.getMobileNumber());
        //if this exception is thrown, it will never go to Controller now for handling
            // Instead it will directly go to the GlobalExceptionHandler class due to the interceptor concept
            //But if we wrap it in try/catch block, try/catch will handle it rather than GlobalExceptionHandler
        }

//        customer.setCreatedAt(LocalDateTime.now());
//        customer.setCreatedBy("Anonymous");                       //Managed by AuditAwareImpl class

        Customer savedCustomer = customerRepository.save(customer);
        Accounts newAccount = createNewAccount(savedCustomer, customerDto.getAccountsDto());
        accountsRepository.save(newAccount);
        if(customerDto.getAccountsDto().isCardRequired()){
            String url = AccountsConstants.CARDS_BASE_URL+AccountsConstants.CARDS_API_ENDPOINT+AccountsConstants.CARDS_CREATE_API_ENDPOINT;
            ResponseDto responseDto = restTemplate.getForEntity(url, ResponseDto.class).getBody();
            if(responseDto == null || !AccountsConstants.STATUS200.equals(responseDto.getStatusCode())){
                throw new RuntimeException("Error while creating card!");
            }
        }
//        return new ResponseDto(AccountsConstants.STATUS201, AccountsConstants.MESSAGE201);
    }

    @Override
    public CustomerDto fetchAccount(String mobileNumber) {
        Customer customer=  customerRepository.findByMobileNumber(mobileNumber).orElseThrow(
                () -> new ResourceNotFoundException("Customer", "mobileNumber", mobileNumber));
        System.out.println("Mobile Number in fetchAccount AAccountsServiceImpl : " + mobileNumber);
        System.out.println("Customer found with customerId: " + customer.getCustomerId());
//        if(optionalCustomer.isEmpty()){
//            throw new ResourceNotFoundException("Acc","No account registered with given mobile number : " + mobileNumber);
//        }

        Accounts accounts =  accountsRepository.findByCustomerId(customer.getCustomerId()).orElseThrow(
                () -> new ResourceNotFoundException("Account", "customerId", customer.getCustomerId().toString()));
        System.out.println("Customer found with customerId: " + customer.getCustomerId());

        CustomerDto customerDto = CustomerMapper.mapToCustomerDto(customer, new CustomerDto());
        customerDto.setAccountsDto(AccountsMapper.mapToAccountsDto(accounts, new AccountsDto()));
        return customerDto;
    }

    @Override
    public void updateAccount(CustomerDto customerDto) {
//        boolean isUpdated = false;

        AccountsDto accountsDto = customerDto.getAccountsDto();
        if(accountsDto!=null){
            Accounts accounts = accountsRepository.findById(accountsDto.getAccountNumber()).orElseThrow(
                    () -> new ResourceNotFoundException("Account", "AccountNumber", accountsDto.getAccountNumber().toString()));
            accountsRepository.save(AccountsMapper.mapToAccounts(accountsDto, accounts));


            Customer customer = customerRepository.findById(accounts.getCustomerId()).orElseThrow(
                    () -> new ResourceNotFoundException("Customer", "CustomerId", accounts.getCustomerId().toString())
            );

            customerRepository.save(CustomerMapper.mapToCustomer(customerDto, customer));
//            isUpdated = true;

        }

//        Customer customer=  customerRepository.findByMobileNumber(customerDto.getMobileNumber()).orElseThrow(
//                () -> new ResourceNotFoundException("Customer", "mobileNumber", customerDto.getMobileNumber()));
//
//
//
//        Accounts accounts =  accountsRepository.findByCustomerId(customer.getCustomerId()).orElseThrow(
//                () -> new ResourceNotFoundException("Account", "customerId", customer.getCustomerId().toString()));




//        return isUpdated;
    }


    private Accounts createNewAccount(Customer customer, AccountsDto accountsDto){
        Accounts newAccount = new Accounts();
        newAccount.setCustomerId(customer.getCustomerId());
        long randomAccNumber = 10000000000L + new Random().nextInt(900000000);
        newAccount.setAccountNumber(randomAccNumber);
//        newAccount.setAccountType(AccountsConstants.SAVINGS);
        newAccount.setAccountType(accountsDto.getAccountType());
//        newAccount.setBranchAddress(AccountsConstants.ADDRESS);
        newAccount.setBranchAddress(accountsDto.getBranchAddress());
//        newAccount.setCreatedAt(LocalDateTime.now());
//        newAccount.setCreatedBy("Anonymous");

        return newAccount;
    }


}
