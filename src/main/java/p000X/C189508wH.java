package p000X;

/* renamed from: X.8wH */
/* loaded from: classes5.dex */
public final class C189508wH extends C0JW {
    public final boolean A00;
    public final boolean A01;
    public final boolean A02;

    public C189508wH(boolean z, boolean z2, boolean z3) {
        this.A00 = z;
        this.A01 = z2;
        this.A02 = z3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C189508wH) {
                C189508wH c189508wH = (C189508wH) obj;
                if (this.A00 != c189508wH.A00 || this.A01 != c189508wH.A01 || this.A02 != c189508wH.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AbstractC93734aB.A06(this.A00), this.A01), this.A02);
    }

    public C189508wH() {
        this(false, false, false);
    }
}
