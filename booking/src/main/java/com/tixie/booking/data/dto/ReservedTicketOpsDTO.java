package com.tixie.booking.data.dto;

import java.util.Arrays;

public class ReservedTicketOpsDTO {

    private int[] ticketIds;
    private int userId;

    public ReservedTicketOpsDTO(int[] ticketIds, int userId) {
        this.ticketIds = ticketIds;
        this.userId = userId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int[] getTicketIds() {
        return ticketIds;
    }

    public void setTicketIds(int[] ticketIds) {
        this.ticketIds = ticketIds;
    }

    @Override
    public String toString() {
        return "BookingRequestDTO{" +
                "ticketIds=" + Arrays.toString(ticketIds) +
                ", userId=" + userId +
                '}';
    }
}
