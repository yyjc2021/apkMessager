package p000X;

import android.content.Context;
import android.net.Uri;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.invitelink.join.model.GroupInviteLinkData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import java.util.concurrent.TimeUnit;

/* renamed from: X.EvP */
/* loaded from: classes7.dex */
public final class C31898EvP extends C1H4 {
    public FbUserSession A00;
    public C33768FvP A01;
    public GroupInviteLinkData A02;
    public MigColorScheme A03;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0295  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C2GG c2gg;
        C1GB c1gbA03;
        boolean z;
        int i;
        Object[] objArr;
        String string;
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, HJL.A00);
        C29Y c29y = C29X.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        long jA05 = C18O.A05(enumC45451zD);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A03;
        C29X c29xA0W = AbstractC22362AkN.A0W(null, AbstractC165607oQ.A0s(C0RG.A06, 0, C18O.A05(enumC45451zD2)), 0, jA05);
        Integer num = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(C61672qw.A00(c29xA0W, num, 100.0f, 0), num, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        MigColorScheme migColorScheme = this.A03;
        GroupInviteLinkData groupInviteLinkData = this.A02;
        String str = groupInviteLinkData.A0E;
        C24750yX.A0C(str);
        C41681s6 c41681s62 = c2h4A00.A00;
        C2H4 c2h4A002 = C1GB.A00(c41681s62);
        C2GG c2ggA05 = C2GF.A05(c2h4A002.A00);
        c2ggA05.A2S(c45761zkA0K.A00());
        c2ggA05.A0p(32.0f);
        c2ggA05.A0a(32.0f);
        c2ggA05.A2P(migColorScheme.B7S());
        c2ggA05.A2L(AbstractC480029j.A08(c2h4A002, 2132023320));
        AbstractC165617oR.A1L(c2ggA05, new C22370AkW(this, 8));
        c2ggA05.A0D();
        c2h4A002.A00(c2ggA05.A00);
        int i2 = 2132023317;
        String strA08 = AbstractC480029j.A08(c2h4A002, 2132023317);
        C29T c29t = C29T.A0D;
        C29V c29v = C29V.A09;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        C29X c29xA0M = AbstractC22361AkM.A0M(C61672qw.A00(null, C0RG.A00, 100.0f, 0), AbstractC165607oQ.A0s(C0RG.A02, 0, Double.doubleToRawLongBits(32.0d)), num, 1.0f, 1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A002.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA0M, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        c2h4A00.A00(C2H5.A0T(c41681s62, c2h4A002));
        Uri uri = groupInviteLinkData.A03;
        if (uri != null) {
            C57392hg c57392hgA05 = C56852gf.A05(c41681s62);
            c57392hgA05.A2Q(new C53292Zf(0.0f, 0.0f, 5.0f, 0.0f, 0.0f, 0, 140, 0, 0, 0));
            c57392hgA05.A2R(migColorScheme);
            c57392hgA05.A2P(uri);
            c2gg = c57392hgA05;
        } else {
            C2GG c2ggA052 = C2GF.A05(c41681s62);
            AbstractC165617oR.A16(c2ggA052, EnumC34131dQ.A0R, c45761zkA0K);
            c2gg = c2ggA052;
        }
        c2gg.A0s(56.0f);
        c2gg.A0p(140.0f);
        c2gg.A0a(140.0f);
        c2gg.A0G();
        C1GB c1gbA2N = c2gg.A2N();
        C24750yX.A0C(c1gbA2N);
        c2h4A00.A00(c1gbA2N);
        String str2 = groupInviteLinkData.A0G;
        C24750yX.A0C(str2);
        C29T c29t2 = C29T.A08;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(24.0d);
        Integer num2 = C0RG.A0A;
        c2h4A00.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61682qx.A00(null, num2, 0, jDoubleToRawLongBits), null, enumC49722Gy, c29v, null, c29t2, migColorScheme, null, str2, null, null, 1.0f, Float.MAX_VALUE, 2, true, false, true, false, false, false, false));
        int i3 = groupInviteLinkData.A00;
        Context context = c41681s62.A0C;
        String strA0r = AbstractC22360AkL.A0r(context.getResources(), i3, R.plurals._name_removed__res_0x7f12003c);
        C29T c29t3 = C29T.A02;
        C29V c29v2 = C29V.A0B;
        EnumC45451zD enumC45451zD3 = EnumC45451zD.A05;
        C29X c29xA0c = AbstractC22362AkN.A0c(null, enumC45451zD3, num2, 0);
        TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
        c2h4A00.A00(new C2H1(alignment, truncateAt2, interfaceC90634Ku, null, c29xA0c, null, enumC49722Gy, c29v2, null, c29t3, migColorScheme, null, strA0r, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        String str3 = groupInviteLinkData.A08;
        c2h4A00.A00((str3 == null || str3.length() == 0) ? C2H5.A03(c41681s62, C1GB.A00(c41681s62)) : new C2H1(alignment, truncateAt2, interfaceC90634Ku, null, AbstractC22362AkN.A0c(null, enumC45451zD3, num2, 0), null, enumC49722Gy, c29v, null, c29t3, migColorScheme, null, str3, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        long days = groupInviteLinkData.A02;
        if (days > 0) {
            if (days == 0) {
                string = context.getString(2132023328);
            } else {
                if (days < TimeUnit.SECONDS.toSeconds(60L)) {
                    i = 2132023329;
                    objArr = new Object[1];
                } else if (days < TimeUnit.MINUTES.toSeconds(60L)) {
                    i = 2132023327;
                    objArr = new Object[1];
                    days = TimeUnit.SECONDS.toMinutes(days);
                } else if (days < TimeUnit.HOURS.toSeconds(24L)) {
                    i = 2132023326;
                    objArr = new Object[1];
                    days = TimeUnit.SECONDS.toHours(days);
                } else {
                    i = 2132023325;
                    objArr = new Object[1];
                    days = TimeUnit.SECONDS.toDays(days);
                }
                objArr[0] = Long.valueOf(days);
                string = context.getString(i, objArr);
            }
            C24750yX.A0C(string);
            c1gbA03 = new C2H1(alignment, truncateAt2, interfaceC90634Ku, null, AbstractC22362AkN.A0c(null, enumC45451zD3, num2, 0), null, enumC49722Gy, c29v, null, c29t3, migColorScheme, null, string, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false);
        } else {
            c1gbA03 = C2H5.A03(c41681s62, C1GB.A00(c41681s62));
        }
        c2h4A00.A00(c1gbA03);
        AbstractC22362AkN.A1O(c41681s62, c2h4A00, C61672qw.A00(null, num, 1.0f, 1));
        String str4 = groupInviteLinkData.A0C;
        c2h4A00.A00((str4 == null || str4.length() == 0) ? C2H5.A03(c41681s62, C1GB.A00(c41681s62)) : new C2H1(alignment, truncateAt2, interfaceC90634Ku, null, AbstractC22362AkN.A0c(null, enumC45451zD3, num2, 0), null, enumC49722Gy, c29v2, null, C29T.A04, migColorScheme, null, str4, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        boolean z2 = groupInviteLinkData.A0N;
        boolean z3 = groupInviteLinkData.A0M;
        boolean z4 = groupInviteLinkData.A0I;
        C33768FvP c33768FvP = this.A01;
        if (z3) {
            i2 = 2132023332;
        } else if (z2) {
            i2 = 2132023337;
        }
        String strA082 = AbstractC480029j.A08(c2h4A00, i2);
        if (AbstractC165627oS.A1Y(c2jgA00) || z3) {
            z = false;
        } else {
            z = true;
            if (!z4) {
            }
        }
        Gw7 gw7 = new Gw7(c2jgA00, c33768FvP, str, 0);
        C29X c29xA0T = AbstractC165637oT.A0T(null, C0RG.A0F, Boolean.valueOf((AbstractC165627oS.A1Y(c2jgA00) || z3 || !z4) ? false : true));
        long jA052 = C18O.A05(EnumC45451zD.A07);
        Integer num3 = C0RG.A0H;
        C29X c29xA002 = C61682qx.A00(c29xA0T, num3, 0, jA052);
        EnumC94054aj enumC94054aj = EnumC94054aj.A02;
        c2h4A00.A00(new C25098BqR(c29xA002, c29v2, gw7, enumC94054aj, migColorScheme, strA082, null, null, null, z));
        return AbstractC165607oQ.A0Y(new C25040BpV(new C49332Fj(new C22370AkW(this, 8)), C61682qx.A00(C61682qx.A00(null, C0RG.A0G, 0, C18O.A05(enumC45451zD2)), num3, 0, C18O.A05(enumC45451zD)), enumC94054aj, migColorScheme, AbstractC480029j.A08(c2h4A00, 2132023320), null, true), c41681s6, c2h4A00, c29xA00);
    }
}
