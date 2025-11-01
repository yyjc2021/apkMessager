package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9IR, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9IR extends C0JW implements InterfaceC118405he {

    /* renamed from: $t */
    public final int f684$t;
    public final int A00;
    public final String A01;

    @NeverInline
    public C9IR(String str) {
        this.f684$t = 1;
        this.f684$t = 1;
        this.A01 = str;
        this.A00 = 1;
    }

    public boolean equals(Object obj) {
        if (this.f684$t != 0) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C9IR)) {
                return false;
            }
            C9IR c9ir = (C9IR) obj;
            return c9ir.f684$t == 1 && C24750yX.areEqual(this.A01, c9ir.A01) && this.A00 == c9ir.A00;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9IR)) {
            return false;
        }
        C9IR c9ir2 = (C9IR) obj;
        return c9ir2.f684$t == 0 && this.A00 == c9ir2.A00 && C24750yX.areEqual(this.A01, c9ir2.A01);
    }

    public int hashCode() {
        int iA03;
        int iA05;
        if (this.f684$t != 0) {
            iA03 = AbstractC93734aB.A03(this.A01);
            iA05 = this.A00;
        } else {
            iA03 = this.A00 * 31;
            iA05 = C18P.A05(this.A01);
        }
        return iA03 + iA05;
    }

    public C9IR(int i, String str) {
        this.f684$t = 0;
        this.A00 = i;
        this.A01 = str;
    }
}
