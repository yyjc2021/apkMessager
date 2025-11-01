package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class N1g {
    public static final N1g A01;
    public String A00;

    static {
        N1g n1g = new N1g();
        n1g.A00 = "";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = n1g;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof N1g) && C24750yX.areEqual(this.A00, ((N1g) obj).A00));
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A00, (527 + ((int) (0 >>> 32))) * 31);
    }
}
