package com.eazybytes.accounts.constants;

public class AccountsConstants {

    private AccountsConstants(){
        //restrict instantiation

    }

    public static final String SAVINGS = "SAVINGS";
    public static final String ADDRESS = "123 MAIN STREET MUMBAI";
    public static final String STATUS201 = "201";
    public static final String MESSAGE201 = "Account created successfully";
    public static final String STATUS200 = "200";
    public static final String MESSAGE200 = "Request processed successfully";
    public static final String STATUS500 = "500";
    public static final String MESSAGE500 = "An error occurred. Please try again or contact dev team.";

    //
    public static final String CARDS_BASE_URL = "http://localhost:9000";
    public static final String CARDS_API_ENDPOINT = "/api/v1/cards";
    public static final String CARDS_CREATE_API_ENDPOINT = "/generateCard";
    public static final String CARDS_MICROSERVICES_NAME = "cards" ;

}
