package com.coolguys.order_manager.utility;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class OrderPathUtilities {

    public static final String ORDERS_PATH = "/api/v1/orders";

    public static final String ORDER_PATH = "/{id}";

    public static final String CREATE_ORDER_PATH = "/create";

    public static final String USER_ORDERS_PATH = "/user/{userId}";
}
