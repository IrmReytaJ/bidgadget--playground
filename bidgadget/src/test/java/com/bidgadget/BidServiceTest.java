package com.bidgadget;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BidServiceTest {

    BidService service = new BidService();

    @Test
    void testAcceptedNormal() {
        String result = service.calculateBidStatus(
                30000,
                25000,
                100,
                8
        );

        assertEquals("ACCEPTED_NORMAL", result);
    }

    @Test
    void testRejectedTooLow() {
        String result = service.calculateBidStatus(
                20000,
                25000,
                100,
                8
        );

        assertEquals("REJECTED_BID_TOO_LOW", result);
    }

    @Test
    void testInvalidAmount() {
        String result = service.calculateBidStatus(
                -100,
                25000,
                100,
                8
        );

        assertEquals("REJECTED_INVALID_AMOUNT", result);
    }

    @Test
    void testSuspiciousActivity() {
        String result = service.calculateBidStatus(
                50000,
                25000,
                100,
                2
        );

        assertEquals("REJECTED_SUSPICIOUS_ACTIVITY", result);
    }

    @Test
    void testPendingReview() {
        String result = service.calculateBidStatus(
                35000,
                25000,
                100,
                2
        );

        assertEquals("ACCEPTED_PENDING_MANUAL_REVIEW", result);
    }

    @Test
    void testAuctionClosed() {
        String result = service.calculateBidStatus(
                40000,
                25000,
                0,
                8
        );

        assertEquals("REJECTED_AUCTION_CLOSED", result);
    }

    // 🔄 7. Time extension scenario
    @Test
    void testTimeExtended() {
        String result = service.calculateBidStatus(
                30000,
                25000,
                50,
                8
        );

        assertEquals("ACCEPTED_AND_TIME_EXTENDED", result);
    }
}