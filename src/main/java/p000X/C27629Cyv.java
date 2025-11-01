package p000X;

/* renamed from: X.Cyv */
/* loaded from: classes6.dex */
public final class C27629Cyv {
    public final Integer A00;
    public final String A01;

    public C27629Cyv(String str, Integer num) {
        C24750yX.A0G(num, 2);
        this.A01 = str;
        this.A00 = num;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C27629Cyv) {
                C27629Cyv c27629Cyv = (C27629Cyv) obj;
                if (!C24750yX.areEqual(this.A01, c27629Cyv.A01) || this.A00 != c27629Cyv.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = AbstractC93734aB.A03(this.A01);
        int iIntValue = this.A00.intValue();
        return iA03 + AbstractC22353AkE.A04(iIntValue != 0 ? "VIDEO" : "IMAGE", iIntValue);
    }

    public String toString() {
        return AbstractC10760Rg.A0y("EmbodimentMedia(url=", this.A01, AbstractC36434HSp.A00(13), this.A00.intValue() != 0 ? "VIDEO" : "IMAGE", ')');
    }
}
