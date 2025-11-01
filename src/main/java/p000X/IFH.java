package p000X;

/* loaded from: classes8.dex */
public final class IFH extends C0JW {

    /* renamed from: $t */
    public final int f2247$t = 0;
    public final long A00;
    public final long A01;
    public final Object A02;

    public IFH(EnumC39834Ivf enumC39834Ivf, long j, long j2) {
        this.A02 = enumC39834Ivf;
        this.A01 = j;
        this.A00 = j2;
    }

    public boolean equals(Object obj) {
        switch (this.f2247$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof IFH)) {
                    return false;
                }
                IFH ifh = (IFH) obj;
                return ifh.f2247$t == 0 && C24750yX.areEqual(this.A02, ifh.A02) && this.A01 == ifh.A01 && this.A00 == ifh.A00;
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof IFH)) {
                    return false;
                }
                IFH ifh2 = (IFH) obj;
                return ifh2.f2247$t == 1 && this.A01 == ifh2.A01 && this.A00 == ifh2.A00 && C24750yX.areEqual(this.A02, ifh2.A02);
            default:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof IFH)) {
                    return false;
                }
                IFH ifh3 = (IFH) obj;
                return ifh3.f2247$t == 2 && this.A02 == ifh3.A02 && this.A01 == ifh3.A01 && this.A00 == ifh3.A00;
        }
    }

    public int hashCode() {
        int iA01;
        int iA00;
        if (1 - this.f2247$t != 0) {
            iA01 = AnonymousClass002.A01(this.A01, C18N.A06(this.A02));
            long j = this.A00;
            iA00 = (int) (j ^ (j >>> 32));
        } else {
            iA01 = AnonymousClass002.A01(this.A00, AnonymousClass002.A00(this.A01));
            iA00 = AnonymousClass001.A00(this.A02);
        }
        return iA01 + iA00;
    }

    public String toString() {
        if (2 - this.f2247$t != 0) {
            return super.toString();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MDCoreSyncStateWithTimestamp(state=");
        sbA0k.append(this.A02);
        sbA0k.append(", previousTimestamp=");
        sbA0k.append(this.A01);
        sbA0k.append(", eventTimestampMs=");
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }

    public IFH(Long l, long j, long j2) {
        this.A01 = j;
        this.A00 = j2;
        this.A02 = l;
    }

    public IFH(C49302Fg c49302Fg, long j, long j2) {
        this.A02 = c49302Fg;
        this.A01 = j;
        this.A00 = j2;
    }
}
