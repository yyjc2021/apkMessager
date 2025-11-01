package p000X;

import java.util.List;

/* renamed from: X.RhB */
/* loaded from: classes10.dex */
public final class C55395RhB extends RZE {
    public static final List A02;
    public static final List A03;
    public int A00;
    public int A01;

    static {
        Integer numA10 = AbstractC93734aB.A10();
        Integer numA0m = AbstractC36436HSr.A0m();
        Integer numA0s = AbstractC22354AkF.A0s();
        A02 = AbstractC16250gj.A1H(numA10, numA10, numA10, numA10, numA10, numA10, numA10, numA10, numA10);
        A03 = AbstractC16250gj.A1H(numA0s, numA0m, numA10, numA0s, numA0m, numA10, numA0s, numA0m, numA10);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C55395RhB)) {
            return false;
        }
        C55395RhB c55395RhB = (C55395RhB) obj;
        return this.A01 == c55395RhB.A01 && this.A00 == c55395RhB.A00;
    }

    public int hashCode() {
        return (this.A01 * 31) + this.A00;
    }
}
