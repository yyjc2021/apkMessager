package p000X;

import java.io.Serializable;

/* renamed from: X.57K */
/* loaded from: classes4.dex */
public final class C57K implements Serializable {
    public static final long serialVersionUID = 1;
    public final String ntaEligibility;
    public final String ssoEligibility;

    public C57K(String str, String str2) {
        this.ssoEligibility = str;
        this.ntaEligibility = str2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C57K) {
                C57K c57k = (C57K) obj;
                if (!C24750yX.areEqual(this.ssoEligibility, c57k.ssoEligibility) || !C24750yX.areEqual(this.ntaEligibility, c57k.ntaEligibility)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.ntaEligibility, AbstractC93734aB.A03(this.ssoEligibility));
    }

    public String toString() {
        return AbstractC10760Rg.A0y("SsoSetting(ssoEligibility=", this.ssoEligibility, ", ntaEligibility=", this.ntaEligibility, ')');
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C57K() {
        String strA01 = C57J.A01(C0RG.A0C);
        this(strA01, strA01);
    }
}
