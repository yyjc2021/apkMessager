package p000X;

/* renamed from: X.9Hc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C194879Hc extends C0JW {

    /* renamed from: $t */
    public final int f668$t;
    public final long A00;
    public final long A01;
    public final long A02;
    public final long A03;

    public C194879Hc(int i, long j, long j2, long j3, long j4) {
        this.f668$t = i;
        this.A03 = j;
        if (i != 0) {
            this.A01 = j2;
            this.A02 = j3;
        } else {
            this.A02 = j2;
            this.A01 = j3;
        }
        this.A00 = j4;
    }

    public boolean equals(Object obj) {
        C194879Hc c194879Hc;
        long j;
        long j2;
        if (this.f668$t != 0) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C194879Hc)) {
                return false;
            }
            c194879Hc = (C194879Hc) obj;
            if (c194879Hc.f668$t != 1 || this.A03 != c194879Hc.A03 || this.A01 != c194879Hc.A01) {
                return false;
            }
            j = this.A02;
            j2 = c194879Hc.A02;
        } else {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C194879Hc)) {
                return false;
            }
            c194879Hc = (C194879Hc) obj;
            if (c194879Hc.f668$t != 0 || this.A03 != c194879Hc.A03 || this.A02 != c194879Hc.A02) {
                return false;
            }
            j = this.A01;
            j2 = c194879Hc.A01;
        }
        return j == j2 && this.A00 == c194879Hc.A00;
    }

    public int hashCode() {
        int iA01;
        long j;
        int i = this.f668$t;
        long j2 = this.A03;
        int i2 = ((int) (j2 ^ (j2 >>> 32))) * 31;
        if (i != 0) {
            iA01 = AnonymousClass002.A01(this.A01, i2);
            j = this.A02;
        } else {
            iA01 = AnonymousClass002.A01(this.A02, i2);
            j = this.A01;
        }
        int iA012 = AnonymousClass002.A01(j, iA01);
        long j3 = this.A00;
        return iA012 + ((int) (j3 ^ (j3 >>> 32)));
    }

    public String toString() {
        String str;
        int i = this.f668$t;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (i != 0) {
            sbA0k.append("Interval(startTime=");
            sbA0k.append(this.A03);
            sbA0k.append(", endTime=");
            sbA0k.append(this.A01);
            sbA0k.append(", startMtime=");
            sbA0k.append(this.A02);
            str = ", endMtime=";
        } else {
            sbA0k.append("CurrentInterval(startTime=");
            sbA0k.append(this.A03);
            sbA0k.append(", startMtime=");
            sbA0k.append(this.A02);
            sbA0k.append(", lastActiveTime=");
            sbA0k.append(this.A01);
            str = ", lastActiveMTime=";
        }
        sbA0k.append(str);
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }
}
