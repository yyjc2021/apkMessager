package p000X;

/* renamed from: X.70k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1509170k implements InterfaceC21900AcK {
    public final C87V A00;

    @Deprecated
    public final InterfaceC164647mX A01;
    public final CharSequence A02;
    public final CharSequence A03;
    public final boolean A04;
    public final boolean A05;

    public C1509170k(C87V c87v, InterfaceC164647mX interfaceC164647mX, CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        this.A00 = c87v;
        this.A05 = z;
        this.A04 = z2;
        this.A01 = interfaceC164647mX;
        this.A02 = charSequence;
        this.A03 = charSequence2;
        if (!C24750yX.areEqual(c87v != null ? c87v.A00 : null, interfaceC164647mX)) {
            throw C18N.A0k();
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1509170k) {
                C1509170k c1509170k = (C1509170k) obj;
                if (!C24750yX.areEqual(this.A00, c1509170k.A00) || this.A05 != c1509170k.A05 || this.A04 != c1509170k.A04 || !C24750yX.areEqual(this.A01, c1509170k.A01) || !C24750yX.areEqual(this.A02, c1509170k.A02) || !C24750yX.areEqual(this.A03, c1509170k.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A02(C2N6.A02(C2N6.A03(this.A00), this.A05), this.A04))));
    }
}
