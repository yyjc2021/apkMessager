package p000X;

/* loaded from: classes9.dex */
public final class MZN {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MZN) {
                MZN mzn = (MZN) obj;
                if (!C24750yX.areEqual(this.A00, mzn.A00) || !C24750yX.areEqual(this.A01, mzn.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, (AbstractC93734aB.A03(this.A00) + ((int) (0 >>> 32))) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CdsAnalyticsConfig(analyticsName=");
        sbA0k.append(this.A00);
        sbA0k.append(", featureId=");
        sbA0k.append(0L);
        sbA0k.append(", moduleClassNameOverride=");
        return AbstractC22360AkL.A0t(this.A01, sbA0k);
    }
}
