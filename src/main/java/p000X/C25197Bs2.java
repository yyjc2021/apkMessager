package p000X;

import android.content.Context;
import android.net.Uri;
import android.util.TypedValue;
import android.view.View;
import android.widget.PopupWindow;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bs2, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25197Bs2 extends C1H4 {
    public static final CallerContext A0B = CallerContext.A0B("AiBotEditableProfileImageComponent");
    public Context A00;
    public FbUserSession A01;
    public C45441zC A02;
    public BSa A03;
    public EnumC25885CIf A04;
    public AbstractC27651CzM A05;
    public C34801ek A06;
    public MigColorScheme A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    public static final void A05(C4b5 c4b5, C25197Bs2 c25197Bs2, C34781ei c34781ei) {
        boolean zA1X = C18N.A1X(C1CO.A05(c25197Bs2.A01), 72341650291498391L);
        FbUserSession fbUserSession = c25197Bs2.A01;
        boolean zA1X2 = C18N.A1X(AbstractC22359AkK.A0k(c34781ei, fbUserSession), 72341650290843021L);
        boolean zA1X3 = C18N.A1X(AbstractC22359AkK.A0k(c34781ei, fbUserSession), 72341650291301780L);
        boolean z = c25197Bs2.A08;
        if (!z || !c25197Bs2.A09) {
            if ((zA1X2 && z) || zA1X) {
                c25197Bs2.A05.A0I(null, c25197Bs2.A04, zA1X, z, c25197Bs2.A0A);
                return;
            } else {
                c25197Bs2.A05.A0B();
                return;
            }
        }
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C03G c03gA0x = AbstractC22352AkD.A0x();
        C29693Dwm c29693DwmA02 = C29693Dwm.A02(c03gA0x, 3);
        Context context = c25197Bs2.A00;
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
        MigColorScheme migColorScheme = c25197Bs2.A07;
        C22431AlV c22431AlV = new C22431AlV(5, c29693DwmA02, c25197Bs2, zA1X);
        C22532AnB c22532AnB = new C22532AnB(38, c29693DwmA02, c25197Bs2);
        C22532AnB c22532AnB2 = new C22532AnB(39, c29693DwmA02, c25197Bs2);
        C22532AnB c22532AnB3 = new C22532AnB(40, c29693DwmA02, c25197Bs2);
        C18P.A1I(fbUserSession, migColorScheme);
        C24750yX.A0G(c45761zkA0O, 3);
        C25184Brp c25184Brp = new C25184Brp();
        c25184Brp.A00 = fbUserSession;
        c25184Brp.A02 = migColorScheme;
        c25184Brp.A01 = c45761zkA0O;
        c25184Brp.A05 = c22431AlV;
        c25184Brp.A03 = c22532AnB;
        c25184Brp.A06 = c22532AnB2;
        c25184Brp.A04 = c22532AnB3;
        c25184Brp.A08 = zA1X2;
        c25184Brp.A07 = zA1X3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c03gA0x.element = new PopupWindow((View) LithoView.A03(c25184Brp, c41681s6A0L), -2, -2, true);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 220.0f, C18O.A08(context));
        View viewA00 = c4b5.A00();
        ((PopupWindow) c03gA0x.element).showAsDropDown(viewA00, viewA00.getWidth() - iApplyDimension, 20);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c25154BrL;
        C49332Fj c49332FjA0b;
        String str;
        C24750yX.A0G(c479229a, 0);
        Object objA01 = C272118f.A01(67762);
        BSa bSa = this.A03;
        Uri uriA04 = (bSa == null || (str = bSa.A07) == null) ? null : C0C4.A04(str);
        InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A01;
        InterfaceC162197iL interfaceC162197iLA01 = uriA04 != null ? C5LL.A01(uriA04, null) : AbstractC22360AkL.A0M(this.A07.B7V());
        C29Y c29y = C29X.A02;
        C28u c28u = C28u.CENTER;
        Integer num = C0RG.A00;
        C29X c29xA0I = AbstractC22363AkO.A0I(AbstractC22363AkO.A0O(C61692qy.A01(null, num, c28u, 1), num, 140.0d, 0), EnumC45451zD.A03, 0);
        C53F c53fA0E = AbstractC22363AkO.A0E(interfaceC84623wX);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (bSa == null || bSa.A09) {
            c25154BrL = new C25154BrL(this.A02, 24.0f, 140.0f, this.A07.B7V());
        } else {
            C53E c53eA0L = AbstractC22360AkL.A0L(c53fA0E, interfaceC162197iLA01, c2h4A0V);
            c53eA0L.A0V(1.0f);
            c53eA0L.A2T(A0B);
            c53eA0L.A0N();
            BSa bSa2 = this.A03;
            if (bSa2 == null || bSa2.A09) {
                c49332FjA0b = null;
            } else {
                C18N.A1X(C1CO.A05(this.A01), 72341650291498391L);
                c49332FjA0b = AbstractC165607oQ.A0b(C22403Al3.A02(this, objA01, 23));
            }
            c53eA0L.A1a(c49332FjA0b);
            c25154BrL = AbstractC22352AkD.A0F(c53eA0L);
            C24750yX.A0C(c25154BrL);
        }
        c2h4A0V.A00(c25154BrL);
        BSa bSa3 = this.A03;
        if (bSa3 != null && !bSa3.A09) {
            C18N.A1X(C1CO.A05(this.A01), 72341650291498391L);
            FbUserSession fbUserSession = this.A01;
            MigColorScheme migColorScheme = this.A07;
            C49332Fj c49332FjA0b2 = AbstractC165607oQ.A0b(C22403Al3.A02(this, objA01, 24));
            C2GD c2gd = C2GD.ABSOLUTE;
            Integer num2 = C0RG.A0Y;
            C29X c29xA0N = AbstractC165637oT.A0N(null, AbstractC165607oQ.A0t(num2, c2gd, 1), num, c28u, 1);
            EnumC45451zD enumC45451zD = EnumC45451zD.A07;
            C29X c29xA00 = C61682qx.A00(AbstractC22362AkN.A0c(c29xA0N, enumC45451zD, num2, 1), C0RG.A0j, 1, C18O.A05(enumC45451zD));
            C24750yX.A0H(fbUserSession, 1, migColorScheme);
            C24320Bdt c24320Bdt = new C24320Bdt();
            c24320Bdt.A00 = fbUserSession;
            c24320Bdt.A03 = migColorScheme;
            c24320Bdt.A01 = c49332FjA0b2;
            c24320Bdt.A02 = c29xA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(c24320Bdt);
        }
        return C2H5.A0a(c41681s6, c2h4A0V, c29xA0I);
    }
}
