package com.cinema.notification.notification.application.ports.input;


import com.cinema.notification.notification.application.usecase.bill.BillData;

public interface NotificationBillInputPort {
    void notifyBill(BillData billData);
}
