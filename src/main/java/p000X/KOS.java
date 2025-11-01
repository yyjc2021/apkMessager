package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.List;

/* loaded from: classes8.dex */
public final class KOS implements InterfaceC44187KsV {
    public Integer A00;
    public String A01;
    public String A02;
    public List A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KOS) {
                KOS kos = (KOS) obj;
                if (!C24750yX.areEqual(this.A02, kos.A02) || !C24750yX.areEqual(this.A01, kos.A01) || !C24750yX.areEqual(this.A03, kos.A03) || this.A00 != kos.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA04 = 0;
        int iA03 = AnonymousClass002.A03(this.A03, (AbstractC93734aB.A03(this.A02) + C18P.A05(this.A01)) * 31);
        Integer num = this.A00;
        if (num != null) {
            int iIntValue = num.intValue();
            switch (iIntValue) {
                case 1:
                    str = "FETCHED";
                    break;
                case 2:
                    str = "FAILED";
                    break;
                default:
                    str = "FETCHING";
                    break;
            }
            iA04 = AbstractC22353AkE.A04(str, iIntValue);
        }
        return iA03 + iA04;
    }

    public String toString() {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MapWidgetParams(staticMapUrl=");
        sbA0k.append(this.A02);
        sbA0k.append(", darkThemeStaticMapUrl=");
        sbA0k.append(this.A01);
        sbA0k.append(", places=");
        sbA0k.append(this.A03);
        sbA0k.append(", mapQueryStatus=");
        Integer num = this.A00;
        if (num != null) {
            switch (num.intValue()) {
                case 1:
                    str = "FETCHED";
                    break;
                case 2:
                    str = "FAILED";
                    break;
                default:
                    str = "FETCHING";
                    break;
            }
        } else {
            str = StrictModeDI.empty;
        }
        return AbstractC22360AkL.A0t(str, sbA0k);
    }
}
