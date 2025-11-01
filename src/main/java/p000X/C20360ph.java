package p000X;

/* renamed from: X.0ph, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C20360ph {
    public final long A00;
    public final long A01;
    public final long A02;
    public final boolean A03;
    public final boolean A04;

    public String toString() {
        String str;
        StringBuilder sbA0o = AnonymousClass001.A0o("[Rel And Abs Timestamp ");
        if (this.A04) {
            str = "was not set";
        } else {
            if (!this.A03) {
                sbA0o.append("was not valid with error code ");
                sbA0o.append(this.A01);
                return AnonymousClass001.A0e("]", sbA0o);
            }
            sbA0o.append("rel time ");
            sbA0o.append(this.A02);
            str = " ms";
            sbA0o.append(" ms");
            sbA0o.append(" and ");
            sbA0o.append("abs time ");
            sbA0o.append(this.A00);
        }
        sbA0o.append(str);
        return AnonymousClass001.A0e("]", sbA0o);
    }

    public C20360ph(long j, long j2) {
        this.A02 = j;
        this.A00 = j2;
        this.A01 = 0L;
        this.A03 = true;
        this.A04 = false;
    }

    public C20360ph(long j) {
        this.A02 = 0L;
        this.A00 = 0L;
        this.A01 = j;
        this.A03 = false;
        this.A04 = j == -758;
    }
}
