package p000X;

import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class BST extends C0JW {
    public final int A00;
    public final int A01;
    public final E6D A02;
    public final String A03;
    public final InterfaceC60216UDy A04;
    public final boolean A05;
    public final boolean A06;

    @NeverInline
    public BST(E6D e6d, String str, InterfaceC60216UDy interfaceC60216UDy, int i, int i2, boolean z, boolean z2) {
        this.A02 = e6d;
        this.A04 = interfaceC60216UDy;
        this.A00 = i;
        this.A05 = z;
        this.A03 = str;
        this.A01 = i2;
        this.A06 = z2;
    }

    public static Integer A00(C0WF c0wf) {
        return Integer.valueOf(((BST) c0wf.getValue()).A00);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BST) {
                BST bst = (BST) obj;
                if (!C24750yX.areEqual(this.A02, bst.A02) || !C24750yX.areEqual(this.A04, bst.A04) || this.A00 != bst.A00 || this.A05 != bst.A05 || !C24750yX.areEqual(this.A03, bst.A03) || this.A01 != bst.A01 || this.A06 != bst.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((((AbstractC56782gY.A01((AnonymousClass002.A03(this.A04, C18N.A06(this.A02)) + this.A00) * 31, this.A05) + C18P.A05(this.A03)) * 31) + this.A01) * 31, this.A06);
    }

    public BST() {
        this(DKE.A00, null, U5H.A01, 0, 0, false, false);
    }
}
