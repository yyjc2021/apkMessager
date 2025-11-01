package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.mapbox.mapboxsdk.BuildConfig;

/* loaded from: classes7.dex */
public final class GKD {
    public final C273418w A00 = C273518x.A00(66262);
    public final C273418w A04 = C273318u.A00(32928);
    public final C273418w A03 = AbstractC93734aB.A0b();
    public final C273418w A01 = AbstractC165607oQ.A0O();
    public final C273418w A02 = C273518x.A00(131142);

    private final String A00(C02P c02p, C27661Am c27661Am, String str) {
        String strA0Y;
        String strA0Y2;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (c02p == C02P.A0Q) {
            strA0Y = "Orca-Android";
        } else {
            String strName = c02p.name();
            if (strName == null || strName.length() == 0) {
                strA0Y = "";
            } else {
                String strA05 = AbstractC29281Ij.A05(strName);
                C24750yX.A0F(strA05);
                strA0Y = AbstractC18140lj.A0Y(AbstractC18140lj.A0Y(strA05, "/", "-"), ";", "-");
            }
        }
        sbA0k.append(" [");
        sbA0k.append(StringFormatUtil.formatStrLocaleSafe("%s/%s;", "FB_IAB", strA0Y));
        if (c27661Am != null) {
            if (BuildConfig.VERSION_NAME.length() == 0) {
                strA0Y2 = "";
            } else {
                String strA052 = AbstractC29281Ij.A05(BuildConfig.VERSION_NAME);
                C24750yX.A0F(strA052);
                strA0Y2 = AbstractC18140lj.A0Y(AbstractC18140lj.A0Y(strA052, "/", "-"), ";", "-");
            }
            sbA0k.append(StringFormatUtil.formatStrLocaleSafe("%s/%s;", "FBAV", strA0Y2));
        }
        if (str != null && str.length() != 0) {
            sbA0k.append(str);
        }
        sbA0k.append("]");
        return C24750yX.A03(sbA0k);
    }

    public final String A01(C02P c02p, C27661Am c27661Am, String str) {
        C24750yX.A0G(c02p, 1);
        if (!C18N.A1X(AbstractC93744aC.A0L(this.A03), 2342153586165481985L)) {
            return A00(c02p, c27661Am, str);
        }
        if (c02p == C02P.A0Q) {
            c02p = C02P.A0D;
        }
        return A00(c02p, c27661Am, "");
    }
}
