package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.84g */
/* loaded from: classes5.dex */
public final class C1725984g extends C0JW implements InterfaceC118405he {
    public final EnumC78663l7 A00;
    public final String A01;
    public final String A02;

    @NeverInline
    public C1725984g(EnumC78663l7 enumC78663l7, String str, String str2) {
        this.A02 = str;
        this.A01 = str2;
        this.A00 = enumC78663l7;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1725984g) {
                C1725984g c1725984g = (C1725984g) obj;
                if (!C24750yX.areEqual(this.A02, c1725984g.A02) || !C24750yX.areEqual(this.A01, c1725984g.A01) || this.A00 != c1725984g.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC93734aB.A03(this.A02) + C18P.A05(this.A01)) * 31) + AbstractC93734aB.A02(this.A00);
    }
}
