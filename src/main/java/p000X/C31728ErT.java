package p000X;

/* renamed from: X.ErT, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31728ErT extends C0JW {
    public double A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31728ErT) {
                C31728ErT c31728ErT = (C31728ErT) obj;
                if (!C24750yX.areEqual(this.A01, c31728ErT.A01) || Double.compare(this.A00, c31728ErT.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A03(this.A01) + AbstractC123145qx.A00(this.A00);
    }
}
