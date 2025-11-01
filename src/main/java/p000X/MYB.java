package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.mapbox.mapboxsdk.BuildConfig;
import java.util.regex.Pattern;

/* loaded from: classes9.dex */
public final class MYB {
    public MKT A00;
    public C48216Mw7 A01;
    public C273418w A02;
    public String A03;
    public String A04;
    public Pattern A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    public String A00() {
        String strA0Y;
        String strA0Y2;
        if (this.A06) {
            return this.A04;
        }
        if (this.A08) {
            return this.A03;
        }
        Object objA0D = C273418w.A0D(this.A02);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if ("FB4A".length() == 0) {
            strA0Y = "";
        } else {
            String strA05 = AbstractC29281Ij.A05("FB4A");
            C24750yX.A0F(strA05);
            strA0Y = AbstractC18140lj.A0Y(AbstractC18140lj.A0Y(strA05, "/", "-"), ";", "-");
        }
        sbA0k.append(" [");
        sbA0k.append(StringFormatUtil.formatStrLocaleSafe("%s/%s;", "FB_IAB", strA0Y));
        if (objA0D != null) {
            if (BuildConfig.VERSION_NAME.length() == 0) {
                strA0Y2 = "";
            } else {
                String strA052 = AbstractC29281Ij.A05(BuildConfig.VERSION_NAME);
                C24750yX.A0F(strA052);
                strA0Y2 = AbstractC18140lj.A0Y(AbstractC18140lj.A0Y(strA052, "/", "-"), ";", "-");
            }
            sbA0k.append(StringFormatUtil.formatStrLocaleSafe("%s/%s;", "FBAV", strA0Y2));
        }
        if (this.A07) {
            sbA0k.append("IABMV/1;");
        }
        sbA0k.append("]");
        MKT mkt = this.A00;
        if (mkt != null) {
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            sbA0k2.append(" FBNV/");
            sbA0k2.append(Long.valueOf(mkt.mValue));
            AnonymousClass001.A1H(sbA0k, sbA0k2);
        }
        return AbstractC10760Rg.A0b(AbstractC93744aC.A0r(this.A03), AbstractC93744aC.A0r(C24750yX.A03(sbA0k)), ' ');
    }
}
