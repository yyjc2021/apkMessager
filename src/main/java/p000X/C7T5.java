package p000X;

/* renamed from: X.7T5, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7T5 {
    public long A00;
    public long A01;
    public long A02;
    public C0Js A03;

    public final void A00() {
        long jNow = this.A03.now();
        long j = this.A01;
        long j2 = j >= 0 ? jNow - j : 0L;
        if (j2 > this.A02) {
            this.A00 += j2;
        }
        this.A01 = -1L;
    }
}
