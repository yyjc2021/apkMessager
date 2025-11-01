package p000X;

/* renamed from: X.5QL, reason: invalid class name */
/* loaded from: classes4.dex */
public enum C5QL {
    NONE(0, false),
    EARLIER_MESSAGE_FROM_THREAD_FAILED(1, false),
    PENDING_SEND_ON_STARTUP(2, false),
    MEDIA_UPLOAD_FAILED(3, false),
    MEDIA_UPLOAD_FAILED_NONRETRYABLE(4, true),
    PERMANENT_FAILURE(5, true),
    RETRYABLE_FAILURE(6, false),
    P2P_PAYMENT_FAILURE(7, true),
    P2P_PAYMENT_RISK_FAILURE(8, true),
    HTTP_4XX_ERROR(9, false),
    HTTP_5XX_ERROR(10, false),
    API_EXCEPTION(11, false),
    IO_EXCEPTION(12, false),
    SMS_SEND_FAILED(13, false),
    TINCAN_RETRYABLE(14, false),
    TINCAN_NONRETRYABLE(15, true),
    TINCAN_THREAD_PARTICIPANTS_CHANGED(16, false),
    MQTT_PRICING_RESET(17, false),
    OTHER(18, false),
    VULNERABLE_MESSAGE_FAILURE(19, true);

    public final String serializedString;
    public final boolean shouldNotBeRetried;

    C5QL(int i, boolean z) {
        this.serializedString = str;
        this.shouldNotBeRetried = z;
    }
}
