package p000X;

/* loaded from: classes8.dex */
public final class J8O {
    public int A00;
    public int A01;
    public boolean A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (C24750yX.areEqual(getClass(), AbstractC93754aD.A0i(obj))) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.litho.widget.LineRangeComparator");
                J8O j8o = (J8O) obj;
                if ((this.A02 || j8o.A02) && (this.A01 != j8o.A01 || this.A00 != j8o.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(((this.A01 * 31) + this.A00) * 31, this.A02);
    }
}
