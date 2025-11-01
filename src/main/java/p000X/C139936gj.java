package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6gj */
/* loaded from: classes4.dex */
public final class C139936gj extends C0JW implements InterfaceC118405he {
    public final boolean A00;
    public final boolean A01;
    public final int A02;

    @NeverInline
    public C139936gj(int i, boolean z, boolean z2) {
        this.A00 = z;
        this.A02 = i;
        this.A01 = z2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C139936gj) {
                C139936gj c139936gj = (C139936gj) obj;
                if (this.A00 != c139936gj.A00 || this.A02 != c139936gj.A02 || this.A01 != c139936gj.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((AbstractC93734aB.A06(this.A00) + this.A02) * 31, this.A01);
    }
}
