package p000X;

import android.content.res.Resources;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.invitelink.join.model.GroupInviteLinkData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;

/* renamed from: X.EvV */
/* loaded from: classes7.dex */
public final class C31904EvV extends C1H4 {
    public FbUserSession A00;
    public GroupInviteLinkData A01;
    public C34023G0q A02;
    public MigColorScheme A03;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01ca  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C2GG c2gg;
        C2H9 c2h9A2N;
        C2H9 c2h9A2N2;
        C2H9 c2h9A2N3;
        boolean z;
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C36200HJc.A00);
        C179708cY c179708cY = (C179708cY) C272118f.A01(68129);
        C29Y c29y = C29X.A02;
        long jA05 = C18O.A05(EnumC45451zD.A06);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        C29X c29xA0W = AbstractC22362AkN.A0W(null, AbstractC165607oQ.A0s(C0RG.A06, 0, C18O.A05(enumC45451zD)), 0, jA05);
        Integer num = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(C61672qw.A00(c29xA0W, num, 67.0f, 0), num, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        GroupInviteLinkData groupInviteLinkData = this.A01;
        Uri uri = groupInviteLinkData.A03;
        C41681s6 c41681s62 = c2h4A00.A00;
        if (uri != null) {
            C57392hg c57392hgA05 = C56852gf.A05(c41681s62);
            c57392hgA05.A2Q(new C53292Zf(0.0f, 0.0f, 5.0f, 0.0f, 0.0f, 0, 60, 0, 0, 0));
            c57392hgA05.A2R(this.A03);
            c57392hgA05.A2P(uri);
            c2gg = c57392hgA05;
        } else {
            C2GG c2ggA05 = C2GF.A05(c41681s62);
            AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A0R, c45761zkA0K);
            c2gg = c2ggA05;
        }
        c2gg.A0p(60.0f);
        c2gg.A0a(60.0f);
        c2gg.A0G();
        C1GB c1gbA2N = c2gg.A2N();
        C24750yX.A0C(c1gbA2N);
        c2h4A00.A00(c1gbA2N);
        String str = groupInviteLinkData.A0G;
        C24750yX.A0C(str);
        C2HE c2heA05 = C2H9.A05(c41681s62, 0);
        AbstractC22358AkJ.A1T(c2heA05, str);
        c2heA05.A2g(2);
        c2heA05.A2p(this.A03);
        c2heA05.A2Q();
        AbstractC93744aC.A1E(c2heA05, enumC45451zD);
        AbstractC93744aC.A1H(c2h4A00, c2heA05);
        int i = groupInviteLinkData.A00;
        C2HE c2heA052 = C2H9.A05(c41681s62, 0);
        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s62);
        FLX flx = this.A01.A04;
        FLX flx2 = FLX.A05;
        int i2 = R.plurals._name_removed__res_0x7f12003e;
        if (flx == flx2) {
            i2 = R.plurals._name_removed__res_0x7f12003d;
        }
        AbstractC22358AkJ.A1P(c2heA052, AbstractC22360AkL.A0r(resourcesA09, i, i2));
        EnumC45451zD enumC45451zDA0P = AbstractC22356AkH.A0P(this.A03, c2heA052);
        AbstractC93744aC.A1E(c2heA052, enumC45451zDA0P);
        AbstractC93744aC.A1H(c2h4A00, c2heA052);
        String str2 = groupInviteLinkData.A08;
        if (str2 == null || str2.length() == 0) {
            c2h9A2N = null;
        } else {
            C2HE c2heA053 = C2H9.A05(c41681s62, 0);
            AbstractC22358AkJ.A1P(c2heA053, str2);
            c2heA053.A2p(this.A03);
            c2heA053.A2Q();
            c2h9A2N = c2heA053.A2N();
        }
        c2h4A00.A00(c2h9A2N);
        AbstractC22362AkN.A1O(c41681s62, c2h4A00, AbstractC22363AkO.A0K(null, enumC45451zDA0P, 0));
        String str3 = groupInviteLinkData.A0A;
        if (str3 == null || str3.length() == 0) {
            c2h9A2N2 = null;
        } else {
            C2HE c2heA0f = AbstractC22353AkE.A0f(c41681s62, str3, 0);
            c2heA0f.A2Z();
            c2heA0f.A2U();
            c2heA0f.A2p(this.A03);
            c2heA0f.A2Q();
            c2h9A2N2 = c2heA0f.A2N();
        }
        c2h4A00.A00(c2h9A2N2);
        AbstractC22362AkN.A1O(c41681s62, c2h4A00, C61672qw.A00(null, num, 1.0f, 1));
        c2h4A00.A00(new C22721AqR(null, this.A03, 0));
        String str4 = groupInviteLinkData.A0C;
        if (str4 == null || str4.length() == 0) {
            c2h9A2N3 = null;
        } else {
            C2HE c2heA054 = C2H9.A05(c41681s62, 0);
            AbstractC165627oS.A1O(c2heA054, str4);
            c2heA054.A2p(this.A03);
            c2heA054.A2Q();
            AbstractC93744aC.A1E(c2heA054, enumC45451zDA0P);
            c2h9A2N3 = c2heA054.A2N();
        }
        c2h4A00.A00(c2h9A2N3);
        C29X c29xA0N = AbstractC22362AkN.A0N(null, r17.A00(), 0);
        C2H4 c2h4A002 = C1GB.A00(c41681s62);
        C41681s6 c41681s63 = c2h4A002.A00;
        C22765ArH c22765ArHA05 = C22766ArI.A05(c41681s63);
        c22765ArHA05.A2T(AbstractC480029j.A08(c2h4A002, 2132021663));
        c22765ArHA05.A2R(this.A03);
        c22765ArHA05.A0Y(1.0f);
        c22765ArHA05.A2Q(ViewOnClickListenerC34510Gai.A00(this, 115));
        c2h4A002.A00(c22765ArHA05.A2N());
        c2h4A002.A00(C2H5.A0Q(c41681s63, C61682qx.A00(null, C0RG.A00, 0, C18O.A05(enumC45451zDA0P))));
        String str5 = groupInviteLinkData.A0E;
        C24750yX.A0C(str5);
        boolean z2 = groupInviteLinkData.A0M;
        boolean z3 = groupInviteLinkData.A0I;
        C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s63);
        c24067BZoA05.A2T(AbstractC480029j.A08(c2h4A002, 2132021664));
        c24067BZoA05.A2R(this.A03);
        c24067BZoA05.A0Y(1.0f);
        if (AbstractC165627oS.A1Y(c2jgA00) || z2) {
            z = false;
        } else {
            z = true;
            if (!z3) {
            }
        }
        c24067BZoA05.A2M(z);
        c24067BZoA05.A2Q(new ViewOnClickListenerC34482GaE(c2jgA00, this, str5, 2));
        C25457Bwv c25457BwvA2N = c24067BZoA05.A2N();
        C24750yX.A0C(c25457BwvA2N);
        AbstractC165627oS.A1H(c25457BwvA2N, c41681s62, c2h4A002, c2h4A00, c29xA0N);
        C26T c26tA0F = C2H5.A0F(c41681s6, c2h4A00, c29xA00);
        C179708cY.A00(c179708cY).markerEnd(947009982, (short) 2);
        return c26tA0F;
    }
}
