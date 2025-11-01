package p000X;

/* loaded from: classes11.dex */
public enum SYX implements U78 {
    REASON_UNKNOWN(0),
    MESSAGE_TOO_OLD(1),
    CACHE_FULL(2),
    PAYLOAD_TOO_BIG(3),
    MAX_RETRIES_REACHED(4),
    INVALID_PAYLOD(5),
    SERVER_ERROR(6);

    public final int number_;

    SYX(int i) {
        this.number_ = i;
    }
}
