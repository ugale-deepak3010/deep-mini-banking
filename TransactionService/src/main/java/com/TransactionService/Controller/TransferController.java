package com.TransactionService.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


/*
Bhai, TransactionService port 8083 par bas itna chahiye:

Transfer API: fromAccountId, toAccountId, amount
OpenFeign se AccountService ko pehle debit, phir credit call
Same account aur zero/negative amount reject
Transaction save: dono account IDs, amount, time, status SUCCESS / FAILED
Credit fail ho to debit amount wapas credit karke compensation
Account ki transaction history
Swagger, Actuator aur success/failure tests

Kafka abhi nahi, wo NotificationService ke time add karenge.

*/

@RestController
@RequestMapping("api/v1/transfer/")
public class TransferController {

	
}
