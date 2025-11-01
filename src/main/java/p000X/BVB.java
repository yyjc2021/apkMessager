package p000X;

import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class BVB extends C0JW implements E6P {
    public final E6P A00;
    public final String A01;
    public final boolean A02;
    public final boolean A03;

    @NeverInline
    public BVB(E6P e6p, String str, boolean z, boolean z2) {
        C24750yX.A0G(e6p, 3);
        this.A01 = str;
        this.A02 = z;
        this.A00 = e6p;
        this.A03 = z2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BVB) {
                BVB bvb = (BVB) obj;
                if (!C24750yX.areEqual(this.A01, bvb.A01) || this.A02 != bvb.A02 || !C24750yX.areEqual(this.A00, bvb.A00) || this.A03 != bvb.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass002.A03(this.A00, AbstractC56782gY.A01(AbstractC93734aB.A03(this.A01), this.A02)), this.A03);
    }
}
