package com.ericbo2.WebService_Uppgifter_Lektion_5.model;

public record CustomUser(
        int id,
        String username,
        String password,
        boolean isEnabled
) {
}
