package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bkt */
/* loaded from: classes6.dex */
public final class C24754Bkt extends C1H4 {
    public Uri A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C41681s6 A04;
    public MigColorScheme A05;
    public Function0 A06;
    public Function1 A07;
    public boolean A08;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C2H9 c2h9A2N;
        C24750yX.A0G(c479229a, 0);
        long jA06 = AbstractC22357AkI.A06();
        C29X c29xA00 = C61682qx.A00(null, C0RG.A06, 0, jA06);
        Integer num = C0RG.A03;
        C29X c29xA002 = C61682qx.A00(c29xA00, num, 0, jA06);
        Integer num2 = C0RG.A01;
        C29X c29xA003 = C61672qw.A00(c29xA002, num2, 1.0f, 1);
        Integer num3 = C0RG.A0C;
        C29X c29xA004 = C61672qw.A00(c29xA003, num3, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A01;
        String strA0z = AbstractC22358AkJ.A0z(this.A00);
        String strA0P = this.A04.A0P(2132031077);
        C24750yX.A0G(fbUserSession, 1);
        C24666BjT c24666BjT = new C24666BjT();
        c24666BjT.A01 = fbUserSession;
        c24666BjT.A05 = strA0z;
        c24666BjT.A00 = 200.0f;
        c24666BjT.A04 = strA0P;
        c24666BjT.A06 = "profile_picture_preview";
        c24666BjT.A02 = CallerContext.A0B("ConfirmProfilePictureComponent");
        C53G c53gA0F = AbstractC22364AkP.A0F();
        c53gA0F.A0J = true;
        c24666BjT.A03 = AbstractC22352AkD.A0G(c53gA0F);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (AbstractC93764aE.A1G()) {
            c2h9A2N = null;
        } else {
            C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V, 0);
            c2heA0p.A2p(this.A05);
            c2heA0p.A2Q();
            c2heA0p.A2Z();
            c2heA0p.A2V();
            c2heA0p.A2h(2132032561);
            c2heA0p.A2H(true);
            c2heA0p.A17(2132032561);
            c2h9A2N = c2heA0p.A2N();
        }
        C41681s6 c41681s62 = c2h4A0V.A00;
        C22824AsI c22824AsIA05 = C22825AsJ.A05(c41681s62);
        MigColorScheme migColorScheme = this.A05;
        c22824AsIA05.A2R(migColorScheme);
        c22824AsIA05.A2Q(2132030954);
        c22824AsIA05.A0a(48.0f);
        AbstractC22361AkM.A1D(c22824AsIA05, C61692qy.A01(null, C0RG.A1G, C22557Anc.A01(this, 3), 2), C0RG.A0D, "saveProfilePictureButton", 2);
        C22825AsJ c22825AsJA2N = c22824AsIA05.A2N();
        AbstractC22355AkG.A1J(c41681s62, AbstractC22360AkL.A0O(c24666BjT, c41681s62), c2h4A0V, AbstractC165647oU.A0Q(null, num2, num3, 1.0f, 1));
        boolean zA1X = C18N.A1X(AbstractC165617oR.A0Q(this.A02), 72343376866846616L);
        C29X c29xA005 = C61682qx.A00(AbstractC22362AkN.A0J(AbstractC165607oQ.A0d(C61672qw.A00(null, num2, 0.0f, 1), AbstractC165607oQ.A0q(num3, 0.0f, 1)), 8.0d, 0), num, 0, AbstractC22358AkJ.A08());
        if (zA1X) {
            C29X c29xA0V = AbstractC22360AkL.A0V(c29xA005, C22557Anc.A01(this, 2));
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C41681s6 c41681s63 = c2h4A0V2.A00;
            C58H c58hA05 = C58G.A05(c41681s63);
            C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
            Context context = c41681s63.A0C;
            Resources resources = context.getResources();
            c1083656wA0c.A08(resources.getString(2132031076));
            c1083656wA0c.A07(resources.getString(2132031075));
            c1083656wA0c.A05(migColorScheme);
            DRS.A02(c1083656wA0c, this, 25);
            AbstractC22355AkG.A1S(c1083656wA0c, AbstractC26530CfE.A00(this.A05, context.getResources().getString(2132032559), this.A08));
            AbstractC22359AkK.A1L(c2h4A0V2, c1083656wA0c.A00(), c58hA05);
            AbstractC22355AkG.A1J(c41681s62, c2h4A0V2, c2h4A0V, c29xA0V);
        } else {
            AbstractC22355AkG.A1J(c41681s62, AbstractC22360AkL.A0O(c2h9A2N, c41681s62), c2h4A0V, c29xA005);
        }
        AbstractC165627oS.A1H(c22825AsJA2N, c41681s62, AbstractC165627oS.A0V(c41681s62), c2h4A0V, AbstractC165647oU.A0Q(null, num2, num3, 0.0f, 1));
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA004);
    }
}
