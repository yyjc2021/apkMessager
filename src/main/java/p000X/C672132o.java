package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.32o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C672132o extends C0JW {
    public final String A00;
    public final boolean A01;
    public final boolean A02;

    @NeverInline
    public C672132o(String str, boolean z, boolean z2) {
        this.A01 = z;
        this.A02 = z2;
        this.A00 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C672132o) {
                C672132o c672132o = (C672132o) obj;
                if (this.A01 != c672132o.A01 || this.A02 != c672132o.A02 || !C24750yX.areEqual(this.A00, c672132o.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(AbstractC56782gY.A02(this.A01) * 31, this.A02) + C18P.A05(this.A00);
    }
}
