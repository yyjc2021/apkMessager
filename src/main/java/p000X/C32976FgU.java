package p000X;

/* renamed from: X.FgU, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32976FgU {
    public BTR A00;
    public BTR A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C32976FgU) {
                C32976FgU c32976FgU = (C32976FgU) obj;
                if (!C24750yX.areEqual(this.A02, c32976FgU.A02) || !C24750yX.areEqual(this.A00, c32976FgU.A00) || !C24750yX.areEqual(this.A01, c32976FgU.A01) || !C24750yX.areEqual(this.A03, c32976FgU.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A03(this.A02)) * 31));
    }
}
