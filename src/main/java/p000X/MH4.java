package p000X;

/* loaded from: classes9.dex */
public enum MH4 {
    RESPONSE_CODE_UNSPECIFIED(-999),
    /* JADX INFO: Fake field, exist only in values array */
    SERVICE_TIMEOUT(-3),
    /* JADX INFO: Fake field, exist only in values array */
    FEATURE_NOT_SUPPORTED(-2),
    /* JADX INFO: Fake field, exist only in values array */
    SERVICE_DISCONNECTED(-1),
    /* JADX INFO: Fake field, exist only in values array */
    OK(0),
    /* JADX INFO: Fake field, exist only in values array */
    USER_CANCELED(1),
    /* JADX INFO: Fake field, exist only in values array */
    SERVICE_UNAVAILABLE(2),
    /* JADX INFO: Fake field, exist only in values array */
    BILLING_UNAVAILABLE(3),
    /* JADX INFO: Fake field, exist only in values array */
    ITEM_UNAVAILABLE(4),
    /* JADX INFO: Fake field, exist only in values array */
    DEVELOPER_ERROR(5),
    /* JADX INFO: Fake field, exist only in values array */
    ERROR(6),
    /* JADX INFO: Fake field, exist only in values array */
    ITEM_ALREADY_OWNED(7),
    /* JADX INFO: Fake field, exist only in values array */
    ITEM_NOT_OWNED(8),
    /* JADX INFO: Fake field, exist only in values array */
    EXPIRED_OFFER_TOKEN(11),
    /* JADX INFO: Fake field, exist only in values array */
    NETWORK_ERROR(12);

    public static final C50207OGp A00;
    public final int zzr;

    static {
        N2C n2c = new N2C();
        for (MH4 mh4 : values()) {
            n2c.A01(Integer.valueOf(mh4.zzr), mh4);
        }
        A00 = n2c.A00();
    }

    MH4(int i) {
        this.zzr = i;
    }

    public static MH4 A00(int i) {
        C50207OGp c50207OGp = A00;
        Integer numValueOf = Integer.valueOf(i);
        return !c50207OGp.containsKey(numValueOf) ? RESPONSE_CODE_UNSPECIFIED : (MH4) c50207OGp.get(numValueOf);
    }
}
