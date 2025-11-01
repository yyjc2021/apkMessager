package p000X;

/* renamed from: X.5W2, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5W2 extends AbstractC187088rA {
    public final int A00;
    public final C7JN A01;
    public final CharSequence A02;
    public final String A03;
    public final boolean A04;
    public final InterfaceC21902AcM A05;

    public C5W2(C113905Vz c113905Vz) {
        String string;
        super(c113905Vz);
        this.A05 = C5W3.A0U;
        CharSequence charSequence = c113905Vz.A02;
        this.A02 = charSequence;
        this.A03 = (charSequence == null || (string = charSequence.toString()) == null) ? "" : string;
        this.A04 = c113905Vz.A03;
        this.A00 = c113905Vz.A00;
        this.A01 = c113905Vz.A01;
    }

    @Override // p000X.AbstractC187088rA
    public /* bridge */ /* synthetic */ AbstractC187598s8 A05() {
        return new C113905Vz(this);
    }

    @Override // p000X.AbstractC187088rA
    public boolean A06(Object obj) {
        C24750yX.A0G(obj, 0);
        return obj instanceof C5W2;
    }

    @Override // p000X.InterfaceC164647mX
    public InterfaceC21902AcM AzT() {
        return this.A05;
    }

    @Override // p000X.AbstractC187088rA
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C5W2) {
                C5W2 c5w2 = (C5W2) obj;
                if (!AbstractC18140lj.A0a(this.A02, c5w2.A02) || !C24750yX.areEqual(this.A01, c5w2.A01) || this.A04 != c5w2.A04 || this.A00 != c5w2.A00 || !super.equals(obj)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC187088rA
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        CharSequence charSequence = this.A02;
        int iHashCode2 = 0;
        if (charSequence != null) {
            try {
                iHashCode2 = charSequence.hashCode();
            } catch (NullPointerException unused) {
            }
        }
        int i = (iHashCode + iHashCode2) * 31;
        C7JN c7jn = this.A01;
        return ((((i + (c7jn != null ? c7jn.hashCode() : 0)) * 31) + AbstractC56782gY.A02(this.A04)) * 31) + this.A00;
    }

    @Override // p000X.AbstractC187088rA
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[TextMessage text=");
        AbstractC93764aE.A1C(sbA0k, "***");
        sbA0k.append(super.toString());
        return C18P.A0p(sbA0k);
    }
}
