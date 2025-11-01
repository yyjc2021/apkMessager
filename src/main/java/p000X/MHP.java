package p000X;

/* loaded from: classes9.dex */
public enum MHP {
    SUCCESS(0),
    FAIL(1),
    RETRY(2),
    UNKNOWN(3);

    public final int statusCode;

    MHP(int i) {
        this.statusCode = i;
    }
}
