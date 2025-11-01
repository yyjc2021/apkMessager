package p000X;

/* renamed from: X.4kF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C99184kF {
    public final long A00;
    public final long A01;
    public final String A02;

    public C99184kF(long j, long j2, String str) {
        if (j < 0) {
            throw AnonymousClass001.A0L("minDelayMs < 0");
        }
        if (j2 < 0) {
            throw AnonymousClass001.A0L("maxDelayMs < 0");
        }
        if (j > j2) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0j("minDelay=", "; maxDelay=", j, j2));
        }
        this.A01 = j;
        this.A00 = j2;
        this.A02 = str;
    }
}
