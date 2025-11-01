package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes9.dex */
public final class LBY extends MNF {
    public final Integer A00;
    public final String A01;
    public final String A02;

    @NeverInline
    public LBY(String str, Integer num, String str2) {
        this.A01 = str;
        this.A02 = str2;
        this.A00 = num;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LBY) {
                LBY lby = (LBY) obj;
                if (!C24750yX.areEqual(this.A01, lby.A01) || !C24750yX.areEqual(this.A02, lby.A02) || this.A00 != lby.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = AnonymousClass001.A04(this.A02, AbstractC93734aB.A03(this.A01));
        int iIntValue = this.A00.intValue();
        return iA04 + (1 != iIntValue ? "NORMAL" : "SECURE").hashCode() + iIntValue;
    }

    public String toString() {
        String str = this.A01;
        String str2 = this.A02;
        Integer num = this.A00;
        return AbstractC10760Rg.A14("BloksPrepackagedData(checksum=", str, ", publicCdnUrl=", str2, ", contentSecurityType=", num != null ? 1 - num.intValue() != 0 ? "NORMAL" : "SECURE" : StrictModeDI.empty, ')');
    }
}
