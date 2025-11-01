package p000X;

/* renamed from: X.99A, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C99A extends C0JW {
    public final EnumC198309Yl A00;
    public final boolean A01;
    public final String A02;

    public C99A(EnumC198309Yl enumC198309Yl, String str, boolean z) {
        this.A02 = str;
        this.A01 = z;
        this.A00 = enumC198309Yl;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C99A) {
                C99A c99a = (C99A) obj;
                if (!C24750yX.areEqual(this.A02, c99a.A02) || this.A01 != c99a.A01 || this.A00 != c99a.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AbstractC56782gY.A01(C18P.A05(this.A02) * 31, this.A01));
    }
}
