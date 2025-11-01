package p000X;

/* renamed from: X.AzN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23229AzN extends CP9 {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23229AzN) {
                C23229AzN c23229AzN = (C23229AzN) obj;
                if (!C24750yX.areEqual(this.A00, c23229AzN.A00) || !C24750yX.areEqual(this.A01, c23229AzN.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A03(this.A00) + C18P.A05(this.A01);
    }

    public String toString() {
        return AbstractC10760Rg.A0y("Success(recoveryCode=", this.A00, ", source=", this.A01, ')');
    }
}
