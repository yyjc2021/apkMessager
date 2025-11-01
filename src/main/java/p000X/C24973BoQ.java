package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.user.profilepic.PicSquare;

/* renamed from: X.BoQ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24973BoQ extends C1H4 {
    public static final int A04 = EnumC45451zD.A06.A00();
    public View.OnClickListener A00;
    public FbUserSession A01;
    public MigColorScheme A02;
    public InterfaceC12750aj A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C53462Zw c53462ZwA2N;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A06, zA1b ? 1 : 0, AbstractC22352AkD.A05(A04));
        Integer num = C0RG.A01;
        C29X c29xA002 = C61672qw.A00(c29xA00, num, 1.0f, 1);
        MigColorScheme migColorScheme = this.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(c29xA002, AbstractC22362AkN.A0m(migColorScheme));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Object obj = this.A03.get();
        C24750yX.A0C(obj);
        User user = (User) obj;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_AROUND;
        EnumC45451zD enumC45451zD = EnumC45451zD.A06;
        C29X c29xA003 = C61672qw.A00(AbstractC22363AkO.A0I(null, enumC45451zD, zA1b ? 1 : 0), num, 1.0f, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        PicSquare picSquareA04 = user.A04();
        if (picSquareA04 == null) {
            c53462ZwA2N = null;
        } else {
            C53482Zy c53482ZyA05 = C53462Zw.A05(c2h4A0V3.A00, zA1b ? 1 : 0);
            int iA00 = C0CS.A00(AbstractC480329m.A00(c2h4A0V3), 156.0f);
            C53462Zw c53462Zw = c53482ZyA05.A01;
            c53462Zw.A05 = iA00;
            c53482ZyA05.A0s(56.0f);
            c53462Zw.A0F = true;
            c53482ZyA05.A0Z(1.0f);
            c53482ZyA05.A2P(C53512a1.A05(picSquareA04));
            c53462ZwA2N = c53482ZyA05.A2N();
        }
        C2HE c2heA0o = AbstractC165607oQ.A0o(AbstractC22352AkD.A0M(c53462ZwA2N, c2h4A0V3), zA1b);
        AbstractC165617oR.A1G(c2heA0o, EnumC45451zD.A05);
        c2heA0o.A2p(migColorScheme);
        c2heA0o.A2w(new Object[]{user.A0a.firstName}, 2132029732);
        c2heA0o.A2o(C29T.A06);
        c2heA0o.A2D(true);
        c2heA0o.A2U();
        c2heA0o.A2Q();
        c2heA0o.A0Y(1.0f);
        AbstractC165627oS.A1G(c2heA0o.A2N(), c41681s63, c2h4A0V3, c2h4A0V2);
        c2h4A0V.A00(C2H5.A0O(c41681s62, c2h4A0V2, c29xA003, enumC49622Gn));
        C22824AsI c22824AsIA05 = C22825AsJ.A05(c41681s62);
        c22824AsIA05.A0L();
        c22824AsIA05.A2R(migColorScheme);
        c22824AsIA05.A2Q(2132029733);
        AbstractC165617oR.A1F(c22824AsIA05, enumC45451zD);
        AbstractC165617oR.A1L(c22824AsIA05, C29974E3p.A00(this, c2h4A0V, 15));
        return AbstractC165607oQ.A0Z(c22824AsIA05.A2N(), c41681s6, c2h4A0V, c29xA0d);
    }
}
