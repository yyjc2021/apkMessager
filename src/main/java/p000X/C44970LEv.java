package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.LEv, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44970LEv extends C0JW {
    public final BR1 A00;
    public final String A01;
    public final boolean A02;
    public final boolean A03;

    @NeverInline
    public C44970LEv(BR1 br1, String str, boolean z, boolean z2) {
        this.A01 = str;
        this.A00 = br1;
        this.A02 = z;
        this.A03 = z2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C44970LEv) {
                C44970LEv c44970LEv = (C44970LEv) obj;
                if (!C24750yX.areEqual(this.A01, c44970LEv.A01) || !C24750yX.areEqual(this.A00, c44970LEv.A00) || this.A02 != c44970LEv.A02 || this.A03 != c44970LEv.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(((C18P.A05(this.A01) * 31) + AbstractC93734aB.A02(this.A00)) * 31, this.A02), this.A03);
    }
}
