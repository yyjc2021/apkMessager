package p000X;

/* loaded from: classes10.dex */
public final class QN7 {
    public final long A00;
    public final long A01;

    public QN7(long j, long j2) {
        if (j2 == 0) {
            this.A01 = 0L;
            this.A00 = 1L;
        } else {
            this.A01 = j;
            this.A00 = j2;
        }
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A01);
        sbA0k.append("/");
        return AbstractC50863Ofy.A0u(sbA0k, this.A00);
    }
}
