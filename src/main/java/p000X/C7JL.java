package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.7JL */
/* loaded from: classes4.dex */
public final class C7JL extends C0JW {
    public final int A00;
    public final int A01;
    public final String A02;

    @NeverInline
    public C7JL(int i, int i2, String str) {
        C24750yX.A0G(str, 3);
        this.A01 = i;
        this.A00 = i2;
        this.A02 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C7JL) {
                C7JL c7jl = (C7JL) obj;
                if (this.A01 != c7jl.A01 || this.A00 != c7jl.A00 || !C24750yX.areEqual(this.A02, c7jl.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A02, ((this.A01 * 31) + this.A00) * 31);
    }
}
