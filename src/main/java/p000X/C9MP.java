package p000X;

import android.content.Context;
import android.graphics.RectF;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.9MP */
/* loaded from: classes5.dex */
public final class C9MP extends C1H4 {
    public int A00;
    public int A01;
    public View.OnClickListener A02;
    public FbUserSession A03;
    public C205589p9 A04;
    public MigColorScheme A05;
    public CharSequence A06;
    public CharSequence A07;
    public CharSequence A08;
    public String A09;
    public String A0A;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        int iA01 = AnonymousClass001.A01(C2J4.A00(c479229a, new C22475AmF(C273518x.A00(67301), 0), new Object[0]));
        C271818c c271818cA00 = C271818c.A00(16710);
        long jA04 = AbstractC165617oR.A04();
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c271818cA00.get();
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(null, C0RG.A00, C28u.FLEX_START, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        MigColorScheme migColorScheme = this.A05;
        C9YR c9yr = C9YR.A03;
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C29963E3e(this, 5));
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        AbstractC165627oS.A1H(new C9NO(c49332FjA0b, C61682qx.A00(C61682qx.A00(null, C0RG.A09, 0, C18O.A05(enumC45451zD)), C0RG.A0D, 0, C18O.A05(enumC45451zD)), c9yr, migColorScheme, "", true), c41681s62, c2h4A0V2, c2h4A0V, c29xA01);
        FbUserSession fbUserSession = this.A03;
        float f = this.A01;
        float f2 = this.A00;
        float f3 = f / f2;
        Context contextA00 = C41681s6.A00(c41681s62);
        Object objA01 = C28231Dh.A01(contextA00, 98734);
        double d = (C0CS.A00(contextA00, f2) > iA01 ? 0.6d : 1.0d) * iA01;
        double d2 = f3;
        double d3 = d2 * d;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        PlayerOrigin playerOrigin = new PlayerOrigin(EnumC131616Hn.A1E, "sidechats_nux_video");
        C6I3 c6i3 = C6I3.A0O;
        C6J8 c6j8 = new C6J8(fbUserSession);
        C6J1 c6j1 = new C6J1();
        RectF rectF = VideoDataSource.A0D;
        C45V c45v = new C45V();
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(this.A0A);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        c45v.A03 = uriA04;
        c45v.A04 = C4DM.A05;
        c6j1.A0Z = new VideoDataSource(c45v);
        c6j1.A03(this.A09);
        c6j1.A0v = true;
        c6j1.A27 = true;
        c6j8.A02 = new VideoPlayerParams(c6j1);
        c6j8.A00 = d2;
        C6J9 c6j9A01 = c6j8.A01();
        List listA07 = C24750yX.A07(objA01);
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(null, C0RG.A15, 0, ((int) d) | 9221401712017801216L), C0RG.A0j, 0, ((int) d3) | 9221401712017801216L);
        C196399Ni c196399Ni = new C196399Ni();
        c196399Ni.A03 = playerOrigin;
        c196399Ni.A00 = f3;
        c196399Ni.A04 = c6j9A01;
        c196399Ni.A05 = listA07;
        c196399Ni.A06 = true;
        c196399Ni.A07 = true;
        c196399Ni.A08 = true;
        c196399Ni.A02 = c6i3;
        c196399Ni.A01 = c29xA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V3.A00(c196399Ni);
        c2h4A0V.A00(C2H5.A0S(c41681s62, c2h4A0V3));
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A06;
        C29X c29xA002 = C61682qx.A00(null, C0RG.A03, 0, C18O.A05(enumC45451zD2));
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V4.A00;
        C2HE c2heA05 = C2H9.A05(c41681s63, 0);
        c2heA05.A2p(this.A05);
        c2heA05.A2q(this.A08);
        c2heA05.A2U();
        c2heA05.A2a();
        c2heA05.A2R();
        c2heA05.A2Q();
        c2heA05.A01.A0X = false;
        AbstractC93744aC.A1E(c2heA05, enumC45451zD);
        AbstractC165617oR.A1H(c2heA05, enumC45451zD2);
        c2heA05.A2D(true);
        AbstractC93744aC.A1H(c2h4A0V4, c2heA05);
        C2HE c2heA052 = C2H9.A05(c41681s63, 0);
        c2heA052.A2p(this.A05);
        c2heA052.A2q(this.A07);
        c2heA052.A2V();
        c2heA052.A2c();
        c2heA052.A2Q();
        AbstractC93744aC.A1E(c2heA052, enumC45451zD);
        AbstractC165617oR.A1H(c2heA052, enumC45451zD2);
        c2heA052.A2s(true);
        AbstractC93744aC.A1H(c2h4A0V4, c2heA052);
        c2h4A0V.A00(C2H5.A0C(c41681s62, c2h4A0V4, c29xA002));
        C29X c29xA0L = AbstractC165637oT.A0L(null, AbstractC165607oQ.A0r(0, C18O.A05(enumC45451zD)), 0, C18O.A05(EnumC45451zD.A05));
        C28u c28u = C28u.CENTER;
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s62);
        c2h4A0V5.A00(new C25172Brd(this.A02, this.A05, this.A06, null, false, true));
        return new C22828AsM(AbstractC165617oR.A0H(C2H5.A0J(c41681s62, c2h4A0V5, c29xA0L, c28u, c28u), c41681s6, c2h4A0V), null, null, null, null, null, jA04, jA04, false, false, false, false, true, true);
    }
}
