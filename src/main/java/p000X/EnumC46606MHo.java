package p000X;

/* renamed from: X.MHo, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public enum EnumC46606MHo {
    PAYMENT("Payment"),
    MESSENGER_COMMERCE("MessengerCommercePayment"),
    NMOR_TRANSFER("NmorPayment"),
    PEER_TO_PEER_SINGLE_SIDED_INCENTIVE("PeerToPeerSingleSidedIncentivePayment"),
    PEER_TO_PEER_TRANSFER("PeerToPeerTransfer"),
    MESSENGER_API_FEE_PAYMENT("MessengerApiFeePayment"),
    GIFT_CARD_REDEMPTION_PAYMENT("GiftCardRedemptionPayment"),
    GAME_PAYMENT("GamePayment"),
    EVENT_TICKETING_PAYMENT("EventTicketingPayment"),
    DONATION_PAYMENT("DonationPayment"),
    PEER_TO_PEER_PAYMENT_REQUEST("PeerToPeerPaymentRequest"),
    INCENTIVE_TRANSACTION("XFBPAYIncentiveTransaction"),
    UNKNOWN("Unknown");

    public final String mValue;

    EnumC46606MHo(String str) {
        this.mValue = str;
    }
}
