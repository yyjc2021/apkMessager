package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.model.DeviceInfo;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.BkS */
/* loaded from: classes6.dex */
public final class C24727BkS extends C1H4 {
    public FbUserSession A00;
    public C26858Cki A01;
    public MigColorScheme A02;
    public Integer A03;
    public String A04;
    public String A05;
    public List A06;
    public boolean A07;

    /* JADX WARN: Removed duplicated region for block: B:87:0x00a9  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C58G c58gA2N;
        Integer num;
        C26T c26tA03;
        String string;
        String string2;
        List listA0p;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        String str = this.A05;
        if (str == null && this.A04 == null) {
            c58gA2N = null;
        } else {
            C58H c58hA0X = AbstractC22353AkE.A0X(c2h4A0V);
            C27789D4g c27789D4g = new C27789D4g();
            if (str == null) {
                str = "";
            }
            C24750yX.A0G(str, 0);
            c27789D4g.A06 = str;
            String str2 = this.A04;
            if (str2 != null && (num = this.A03) != null && this.A06.size() > num.intValue()) {
                c27789D4g.A04 = str2;
                c27789D4g.A01 = DFG.A00(this, 90);
            }
            c27789D4g.A03 = this.A02;
            c58hA0X.A2P(c27789D4g.A01());
            c58gA2N = c58hA0X.A2N();
        }
        c2h4A0V.A00(c58gA2N);
        if (this.A07) {
            C29Y c29y = C29X.A02;
            C29X c29xA0F = AbstractC22362AkN.A0F(null);
            C41681s6 c41681s6 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
            C22876At8 c22876At8A05 = C22877At9.A05(c2h4A0V2.A00);
            c22876At8A05.A2P(36.0f);
            c22876At8A05.A2Q(this.A02);
            AbstractC165617oR.A1F(c22876At8A05, EnumC45451zD.A03);
            C22876At8.A06(c2h4A0V2, c22876At8A05);
            c26tA03 = C2H5.A08(c41681s6, c2h4A0V2, c29xA0F);
        } else {
            List<DeviceInfo> list = this.A06;
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
            Integer num2 = this.A03;
            if (num2 != null && (listA0p = AbstractC12100Xa.A0p(list, num2.intValue())) != null) {
                list = listA0p;
            }
            ArrayList arrayListA1R = AnonymousClass177.A1R(list);
            for (DeviceInfo deviceInfo : list) {
                C41681s6 c41681s63 = c2h4A0V3.A00;
                C58H c58hA05 = C58G.A05(c41681s63);
                DAl dAlA01 = DAl.A01();
                dAlA01.A08(deviceInfo.A02);
                C273418w c273418wA00 = C273318u.A00(82127);
                String str3 = deviceInfo.A01;
                string = "";
                if (str3 == null) {
                    str3 = "";
                }
                Long l = deviceInfo.A00;
                if (l != null) {
                    string2 = ((D4I) C273418w.A0D(c273418wA00)).A01(c41681s63, l.longValue()).toString();
                    if (string2 == null) {
                        string2 = "";
                    }
                }
                int length = str3.length();
                if (length != 0 || string2.length() != 0) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(length != 0 ? str3 : "");
                    if (length > 0 && string2.length() > 0) {
                        sbA0k.append(" \u00b7 ");
                    }
                    if (string2.length() > 0) {
                        sbA0k.append(AbstractC480029j.A09(c2h4A0V3, string2, 2132022317));
                    }
                    string = sbA0k.toString();
                }
                dAlA01.A02 = AbstractC22743Aqr.A01(string, 2);
                MigColorScheme migColorScheme = this.A02;
                dAlA01.A07 = migColorScheme;
                EnumC34141dR enumC34141dR = EnumC34141dR.A2Q;
                Integer num3 = C0RG.A0N;
                C24750yX.A0G(migColorScheme, 0);
                dAlA01.A03 = AbstractC26536CfK.A00(enumC34141dR, EnumC44601xd.A09, EnumC45781zm.A0J, migColorScheme, num3, 0);
                AbstractC22359AkK.A1L(c2h4A0V3, dAlA01.A05(), c58hA05);
                AbstractC22352AkD.A1X(arrayListA1R);
            }
            c26tA03 = C2H5.A03(c41681s62, c2h4A0V3);
        }
        return AbstractC165617oR.A0H(c26tA03, c41681s6A0N, c2h4A0V);
    }
}
