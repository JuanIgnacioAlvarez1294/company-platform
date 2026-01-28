package com.companyplatform.user_service.dto;

public class UserStatsResponse {

    private long total;
    private long active;
    private long inactive;

    public UserStatsResponse(long total, long active, long inactive) {
        this.total = total;
        this.active = active;
        this.inactive = inactive;
    }

    public long getTotal() {
        return total;
    }

    public long getActive() {
        return active;
    }

    public long getInactive() {
        return inactive;
    }
}