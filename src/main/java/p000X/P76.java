package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* loaded from: classes10.dex */
public final class P76 extends Pl3 {
    public EnumC39776Iuj A00;
    public Integer A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof P76) {
                P76 p76 = (P76) obj;
                if (this.A00 != p76.A00 || this.A01 != p76.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA06 = C18N.A06(this.A00);
        int iIntValue = this.A01.intValue();
        return iA06 + (1 != iIntValue ? "V2" : "V3").hashCode() + iIntValue;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Started(type=");
        sbA0k.append(this.A00);
        sbA0k.append(", linkswitchVersion=");
        Integer num = this.A01;
        return AbstractC22360AkL.A0t(num != null ? 1 - num.intValue() != 0 ? "V2" : "V3" : StrictModeDI.empty, sbA0k);
    }
}
