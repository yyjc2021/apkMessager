package p000X;

import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.invitelink.join.model.GroupInviteLinkData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;

/* renamed from: X.Evn */
/* loaded from: classes7.dex */
public final class C31921Evn extends C1H4 {
    public FbUserSession A00;
    public C273418w A01;
    public GroupInviteLinkData A02;
    public HQA A03;
    public MigColorScheme A04;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:86:0x018e  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA03;
        String strA0t;
        C1GB c1gbA2N;
        C1GB c1gbA032;
        C1GB c1gbA033;
        int i;
        boolean z;
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C36201HJd.A00);
        C179708cY c179708cY = (C179708cY) C272118f.A01(68129);
        C29Y c29y = C29X.A02;
        long jA05 = C18O.A05(EnumC45451zD.A04);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        C29X c29xA0W = AbstractC22362AkN.A0W(null, AbstractC165607oQ.A0s(C0RG.A06, 0, C18O.A05(enumC45451zD)), 0, jA05);
        Integer num = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(C61672qw.A00(c29xA0W, num, 67.0f, 0), num, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A04;
        c2h4A00.A00(new C31966EwW(fbUserSession, c45761zkA0K, new C35031GjO(this, 4), new C35033GjQ(c2h4A00, this, 1), migColorScheme, true));
        GroupInviteLinkData groupInviteLinkData = this.A02;
        ECL.A0J(c45761zkA0K, c2h4A00, groupInviteLinkData, migColorScheme);
        int i2 = groupInviteLinkData.A00;
        C41681s6 c41681s62 = c2h4A00.A00;
        C2HE c2heA05 = C2H9.A05(c41681s62, 0);
        c2heA05.A2q(AbstractC22360AkL.A0r(AbstractC165607oQ.A09(c41681s62), i2, R.plurals._name_removed__res_0x7f12003e));
        c2heA05.A2Z();
        C29V c29v = C29V.A0B;
        c2heA05.A2n(c29v);
        EnumC45451zD enumC45451zDA0P = AbstractC22356AkH.A0P(migColorScheme, c2heA05);
        AbstractC93744aC.A1E(c2heA05, enumC45451zDA0P);
        AbstractC93744aC.A1H(c2h4A00, c2heA05);
        String str = groupInviteLinkData.A08;
        if (str == null || str.length() == 0) {
            c1gbA03 = C2H5.A03(c41681s62, C1GB.A00(c41681s62));
        } else {
            C2HE c2heA0f = AbstractC22353AkE.A0f(c41681s62, str, 0);
            c2heA0f.A2Z();
            c2heA0f.A2n(c29v);
            c2heA0f.A2p(migColorScheme);
            c2heA0f.A2Q();
            c1gbA03 = c2heA0f.A2N();
        }
        c2h4A00.A00(c1gbA03);
        long j = groupInviteLinkData.A01;
        String str2 = groupInviteLinkData.A0B;
        if (j == 0 && str2 == null) {
            c1gbA2N = C2H5.A0F(c41681s62, C1GB.A00(c41681s62), AbstractC22363AkO.A0K(null, enumC45451zDA0P, 0));
        } else {
            if (j == 0) {
                strA0t = str2;
            } else {
                long j2 = j * 1000;
                C0M4 c0m4 = this.A01.A00;
                strA0t = AbstractC22356AkH.A0t(c2h4A00, ((C78543ks) c0m4.get()).A0U(C0RG.A0K, j2), ((C78543ks) c0m4.get()).A0U(C0RG.A00, j2), 2132023334);
                if (str2 != null) {
                    strA0t = AbstractC22356AkH.A0t(c2h4A00, strA0t, str2, 2132023333);
                }
            }
            C2HE c2heA0f2 = AbstractC22353AkE.A0f(c41681s62, strA0t, 0);
            c2heA0f2.A2b();
            ECH.A1S(migColorScheme, c2heA0f2);
            AbstractC93744aC.A1E(c2heA0f2, enumC45451zDA0P);
            c1gbA2N = c2heA0f2.A2N();
        }
        c2h4A00.A00(c1gbA2N);
        String str3 = groupInviteLinkData.A0A;
        if (str3 == null || str3.length() == 0) {
            c1gbA032 = C2H5.A03(c41681s62, C1GB.A00(c41681s62));
        } else {
            C2HE c2heA0f3 = AbstractC22353AkE.A0f(c41681s62, str3, 0);
            c2heA0f3.A2Z();
            ECH.A1S(migColorScheme, c2heA0f3);
            c1gbA032 = c2heA0f3.A2N();
        }
        c2h4A00.A00(c1gbA032);
        AbstractC22362AkN.A1O(c41681s62, c2h4A00, C61672qw.A00(null, num, 1.0f, 1));
        String str4 = groupInviteLinkData.A0C;
        boolean z2 = groupInviteLinkData.A0J;
        if (str4 == null || str4.length() == 0) {
            c1gbA033 = C2H5.A03(c41681s62, C1GB.A00(c41681s62));
        } else {
            C2HE c2heA052 = C2H9.A05(c41681s62, 0);
            String str5 = str4;
            if (z2) {
                String strA08 = AbstractC480029j.A08(c2h4A00, 2132023335);
                String strA0M = AbstractC10760Rg.A0M(AbstractC480029j.A08(c2h4A00, 2132023347), ' ');
                String strA0M2 = AbstractC10760Rg.A0M(str4, ' ');
                int iA06 = AbstractC22358AkJ.A06(strA0M);
                int length = strA08.length();
                SpannableString spannableString = new SpannableString(AbstractC10760Rg.A0k(strA0M2, strA0M, strA08));
                EOH eoh = new EOH(c2h4A00, this, 1);
                int iA062 = AbstractC22358AkJ.A06(strA0M2) + iA06;
                spannableString.setSpan(eoh, iA062, length + iA062, 33);
                str5 = spannableString;
            }
            c2heA052.A2q(str5);
            c2heA052.A2W();
            c2heA052.A2n(c29v);
            c2heA052.A2p(migColorScheme);
            c2heA052.A2Q();
            AbstractC93744aC.A1E(c2heA052, enumC45451zDA0P);
            if (z2) {
                c2heA052.A2s(true);
            }
            c1gbA033 = c2heA052.A2N();
        }
        c2h4A00.A00(c1gbA033);
        String str6 = groupInviteLinkData.A0E;
        C24750yX.A0C(str6);
        boolean z3 = groupInviteLinkData.A0N;
        boolean z4 = groupInviteLinkData.A0M;
        boolean z5 = groupInviteLinkData.A0I;
        HQA hqa = this.A03;
        if (z4) {
            i = 2132023332;
        } else {
            i = 2132023316;
            if (z3) {
                i = 2132023337;
            }
        }
        String strA082 = AbstractC480029j.A08(c2h4A00, i);
        if (AbstractC165627oS.A1Y(c2jgA00) || z4) {
            z = false;
        } else {
            z = true;
            if (!z5) {
            }
        }
        C26T c26tA0Y = AbstractC165607oQ.A0Y(new C25098BqR(AbstractC22363AkO.A0I(null, enumC45451zD, 0), c29v, new Gw7(c2jgA00, hqa, str6, 2), EnumC94054aj.A02, migColorScheme, strA082, null, null, null, z), c41681s6, c2h4A00, c29xA00);
        C179708cY.A00(c179708cY).markerEnd(947009982, (short) 2);
        return c26tA0Y;
    }
}
