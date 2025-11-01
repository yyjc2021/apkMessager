package p000X;

/* loaded from: classes9.dex */
public final class N35 {
    public final int A00;
    public final String A01;
    public final String A02;

    public N35(String str, int i, String str2) {
        this.A02 = str;
        this.A00 = i;
        this.A01 = str2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N35) {
                N35 n35 = (N35) obj;
                if (!C24750yX.areEqual(this.A02, n35.A02) || this.A00 != n35.A00 || !C24750yX.areEqual(this.A01, n35.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, (AbstractC93734aB.A03(this.A02) + this.A00) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ZeroBalanceDetectionHttpParams(url=");
        sbA0k.append(this.A02);
        sbA0k.append(", timeoutSeconds=");
        sbA0k.append(this.A00);
        sbA0k.append(", friendlyName=");
        return AbstractC22360AkL.A0t(this.A01, sbA0k);
    }
}
