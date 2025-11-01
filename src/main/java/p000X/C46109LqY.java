package p000X;

/* renamed from: X.LqY */
/* loaded from: classes9.dex */
public final class C46109LqY extends C0JW {

    /* renamed from: $t */
    public final int f2759$t = 0;
    public final long A00;
    public final String A01;

    public C46109LqY(String str, long j) {
        C24750yX.A0G(str, 1);
        this.A01 = str;
        this.A00 = j;
    }

    public boolean equals(Object obj) {
        if (this.f2759$t != 0) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C46109LqY)) {
                return false;
            }
            C46109LqY c46109LqY = (C46109LqY) obj;
            return c46109LqY.f2759$t == 1 && C24750yX.areEqual(this.A01, c46109LqY.A01) && this.A00 == c46109LqY.A00;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C46109LqY)) {
            return false;
        }
        C46109LqY c46109LqY2 = (C46109LqY) obj;
        return c46109LqY2.f2759$t == 0 && this.A00 == c46109LqY2.A00 && C24750yX.areEqual(this.A01, c46109LqY2.A01);
    }

    public int hashCode() {
        int iA00;
        int iHashCode;
        if (this.f2759$t != 0) {
            iA00 = AbstractC93734aB.A03(this.A01);
            iHashCode = C18O.A00(this.A00);
        } else {
            iA00 = C18O.A00(this.A00) * 31;
            iHashCode = this.A01.hashCode();
        }
        return iA00 + iHashCode;
    }

    public C46109LqY(long j, String str) {
        this.A00 = j;
        this.A01 = str;
    }
}
