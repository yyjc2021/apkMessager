package p000X;

/* loaded from: classes9.dex */
public final class LFl extends C0JW {

    /* renamed from: $t */
    public final int f2704$t = 1;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;
    public final String A05;
    public final boolean A06;

    public LFl(EnumC34141dR enumC34141dR, HTZ htz, InterfaceC44543KyP interfaceC44543KyP, String str, String str2, int i, boolean z) {
        this.A02 = htz;
        this.A01 = enumC34141dR;
        this.A05 = str;
        this.A03 = interfaceC44543KyP;
        this.A06 = z;
        this.A04 = str2;
        this.A00 = i;
    }

    public boolean equals(Object obj) {
        LFl lFl;
        if (this.f2704$t != 0) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LFl)) {
                return false;
            }
            lFl = (LFl) obj;
            if (lFl.f2704$t != 1 || !C24750yX.areEqual(this.A02, lFl.A02) || this.A01 != lFl.A01 || !C24750yX.areEqual(this.A05, lFl.A05) || !C24750yX.areEqual(this.A03, lFl.A03) || this.A06 != lFl.A06 || !C24750yX.areEqual(this.A04, lFl.A04)) {
                return false;
            }
        } else {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LFl)) {
                return false;
            }
            lFl = (LFl) obj;
            if (lFl.f2704$t != 0 || !C24750yX.areEqual(this.A02, lFl.A02) || !C24750yX.areEqual(this.A03, lFl.A03) || this.A01 != lFl.A01 || !C24750yX.areEqual(this.A05, lFl.A05) || !C24750yX.areEqual(this.A04, lFl.A04) || this.A06 != lFl.A06) {
                return false;
            }
        }
        return this.A00 == lFl.A00;
    }

    public int hashCode() {
        int iA00;
        int i = this.f2704$t;
        int iA06 = C18N.A06(this.A02);
        if (i != 0) {
            iA00 = AbstractC56782gY.A01((((((iA06 + AnonymousClass001.A00(this.A01)) * 31) + C18P.A05(this.A05)) * 31) + AnonymousClass001.A00(this.A03)) * 31, this.A06) + AbstractC93734aB.A04(this.A04);
        } else {
            iA00 = AbstractC93734aB.A00(AnonymousClass001.A04(this.A04, (((((iA06 + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A04(this.A05)) * 31), this.A06);
        }
        return (iA00 * 31) + this.A00;
    }

    public LFl(SY2 sy2, HTZ htz, InterfaceC44543KyP interfaceC44543KyP, String str, String str2, int i, boolean z) {
        this.A02 = htz;
        this.A03 = interfaceC44543KyP;
        this.A01 = sy2;
        this.A05 = str;
        this.A04 = str2;
        this.A06 = z;
        this.A00 = i;
    }
}
