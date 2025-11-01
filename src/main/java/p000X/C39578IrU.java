package p000X;

/* renamed from: X.IrU, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39578IrU extends J16 {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39578IrU) {
                C39578IrU c39578IrU = (C39578IrU) obj;
                if (!C24750yX.areEqual(this.A00, c39578IrU.A00) || !C24750yX.areEqual(this.A01, c39578IrU.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, AbstractC93734aB.A03(this.A00));
    }

    public String toString() {
        return AbstractC36439HSu.A0s("Success(prompt=", this.A00, ", response=", this.A01);
    }
}
