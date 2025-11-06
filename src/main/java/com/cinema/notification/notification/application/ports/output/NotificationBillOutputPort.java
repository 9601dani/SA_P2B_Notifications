package com.cinema.notification.notification.application.ports.output;


import com.cinema.notification.notification.application.usecase.bill.BillData;

public interface NotificationBillOutputPort {
    void notifyBill(BillData billData);
}
