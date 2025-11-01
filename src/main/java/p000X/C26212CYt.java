package p000X;

/* renamed from: X.CYt, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26212CYt {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C26212CYt) {
                C26212CYt c26212CYt = (C26212CYt) obj;
                if (!C24750yX.areEqual(this.A00, c26212CYt.A00) || !C24750yX.areEqual(this.A01, c26212CYt.A01)) {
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
        return AbstractC10760Rg.A0y("GenerateRecoveryCodeAndVirtualDeviceIdResponse(recoveryCode=", this.A00, ", virtualDeviceId=", this.A01, ')');
    }
}
