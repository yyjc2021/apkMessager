package p000X;

/* loaded from: classes9.dex */
public final class MZT {
    public String A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MZT) {
                MZT mzt = (MZT) obj;
                if (!C24750yX.areEqual(this.A01, mzt.A01) || !C24750yX.areEqual(this.A02, mzt.A02) || !C24750yX.areEqual(this.A00, mzt.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A00, AnonymousClass001.A04(this.A02, AbstractC93734aB.A03(this.A01)));
    }

    public String toString() {
        return AbstractC10760Rg.A14("MfaCredentialInfo(externalUserId=", this.A01, ", externalUserName=", this.A02, ", credentialId=", this.A00, ')');
    }
}
