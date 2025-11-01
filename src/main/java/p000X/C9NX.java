package p000X;

import android.view.GestureDetector;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.9NX, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9NX extends C1H4 {
    public final FbUserSession A00;
    public final MigColorScheme A01;
    public final String A02;
    public final Function0 A03;
    public final Function0 A04;
    public final Function0 A05;
    public final boolean A06;

    public C9NX(FbUserSession fbUserSession, MigColorScheme migColorScheme, String str, Function0 function0, Function0 function02, Function0 function03, boolean z) {
        C18P.A1J(fbUserSession, migColorScheme);
        this.A00 = fbUserSession;
        this.A02 = str;
        this.A01 = migColorScheme;
        this.A05 = function0;
        this.A04 = function02;
        this.A03 = function03;
        this.A06 = z;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        MigColorScheme migColorScheme = this.A01;
        Object objA00 = C2J4.A00(c479229a, new C22398Aky(22, c479229a, this), new Object[]{migColorScheme});
        GestureDetector gestureDetector = new GestureDetector(AbstractC480329m.A00(c479229a), new AnonymousClass962(this, 1));
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, "android.widget.Button", 0));
        Integer num2 = C0RG.A00;
        C29X c29xA0P = AbstractC165637oT.A0P(c29xA0d, num2, 0);
        long jA0G = AbstractC165627oS.A0G();
        Integer num3 = C0RG.A08;
        C29X c29xA0Y = AbstractC165627oS.A0Y(C61692qy.A01(C61692qy.A01(C61692qy.A01(C61682qx.A00(c29xA0P, num3, 0, jA0G), num, true, 2), C0RG.A1G, new C187458rp(this, 0), 2), C0RG.A04, new C187458rp(gestureDetector, 1), 2), C0RG.A0Y, new C187458rp(this, 2));
        C28u c28u = C28u.CENTER;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(40.0d);
        Integer num4 = C0RG.A0C;
        C29X c29xA00 = C61672qw.A00(AbstractC165637oT.A0O(C80U.A00(AbstractC165637oT.A0R(C61682qx.A00(null, num4, 0, jDoubleToRawLongBits), C0RG.A0N, 2, false), C0RG.A1O, Double.doubleToRawLongBits(3.0d)), num3, 6.0d, 0), num, 0.0f, 1);
        int iA02 = AbstractC165617oR.A02(c2h4A0V, jDoubleToRawLongBits);
        C29X c29xA0N = AbstractC165637oT.A0N(c29xA00, AbstractC165607oQ.A0t(C0RG.A05, iA02 == 0 ? C2OD.A00() : C2OD.A02(iA02), 2), num2, objA00, 2);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        if (!this.A06) {
            C50202Iy c50202Iy = C50202Iy.A01;
            C24750yX.A0C(c50202Iy);
            C24750yX.A0G(this.A00, 0);
            int iA00 = c50202Iy.A00(C2J0.A0B);
            C2GG c2ggA05 = C2GF.A05(c2h4A0V2.A00);
            long jA0E = AbstractC165627oS.A0E();
            AbstractC49322Fi.A00(c2ggA05, C61682qx.A00(C61682qx.A00(null, num2, 0, jA0E), num4, 0, jA0E));
            c2ggA05.A2S(iA00);
            c2h4A0V2.A00(AbstractC165617oR.A0C(c2ggA05));
        }
        C29X c29xA0N2 = AbstractC165637oT.A0N(null, AbstractC165607oQ.A0s(C0RG.A0G, 0, C18O.A05(EnumC45451zD.A07)), num2, c28u, 1);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        String str = this.A02;
        C29X c29xA0X = AbstractC165627oS.A0X(c41681s63, c29xA0N2, EnumC51922Rv.LOCAL, AbstractC10760Rg.A0Z("PILL_TEXT_TRANSITION_KEY", str));
        C29T c29t = C29T.A0E;
        C2HE c2heA05 = C2H9.A05(c41681s63, 0);
        c2heA05.A2g(1);
        c2heA05.A2o(c29t);
        c2heA05.A2U();
        AbstractC165627oS.A1N(migColorScheme, c2heA05, str);
        c2heA05.A2R();
        AbstractC49322Fi.A00(c2heA05, c29xA0X);
        AbstractC93744aC.A1H(c2h4A0V2, c2heA05);
        c2h4A0V.A00(C2H5.A0c(c41681s62, c2h4A0V2, c29xA0N));
        return C2H5.A0c(c41681s6, c2h4A0V, c29xA0Y);
    }
}
