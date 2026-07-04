package net.idriss.bank_service;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

import java.util.Date;
import java.util.List;

@WebService(serviceName = "BankWS")
public class BankAccountService {
    @WebMethod(operationName = "ConversionEuroToDH")
    public double convertToDH(@WebParam(name = "montant") double ammount) {
        return ammount * 11;
    }

    @WebMethod
    public Account getAccount(int code){
        return new Account(code, 43000, new Date());
    }

    @WebMethod
    public List<Account> getAccounts(int code){
        return List.of(
            new Account(1, 43000, new Date()),
            new Account(2, 10000, new Date()),
            new Account(3, 20000, new Date())
        );
    }
}
