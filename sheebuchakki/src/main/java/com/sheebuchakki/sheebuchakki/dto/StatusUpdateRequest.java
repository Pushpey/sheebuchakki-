package com.sheebuchakki.sheebuchakki.dto;

import com.sheebuchakki.sheebuchakki.enums.OrderStatus;
import lombok.Data;

@Data
public class StatusUpdateRequest {

    private OrderStatus status;
}
