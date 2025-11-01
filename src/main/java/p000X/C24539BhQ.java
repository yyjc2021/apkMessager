package p000X;

import android.graphics.drawable.GradientDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.BhQ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24539BhQ extends C1H4 {
    public FbUserSession A00;
    public C23923BRa A01;
    public C26995Cmx A02;
    public CSj A03;
    public MigColorScheme A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c479229a, 0);
        C2JG c2jgA0T = AbstractC22352AkD.A0T(c479229a, C29451Dsq.A00);
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0S(AbstractC22362AkN.A0S(null, AbstractC165607oQ.A0q(num, 100.0f, 0), 100.0f, 0), C0RG.A0Y, C2GD.ABSOLUTE), num, AbstractC165607oQ.A0f(AbstractC165627oS.A1Y(c2jgA0T) ? this.A04.BCC() : 0), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A04;
        C23923BRa c23923BRa = this.A01;
        C24750yX.A0G(fbUserSession, 1);
        int iA0A = AbstractC165627oS.A0A(migColorScheme, c23923BRa, 2);
        C24271Bd6 c24271Bd6 = new C24271Bd6();
        c24271Bd6.A00 = fbUserSession;
        c24271Bd6.A02 = migColorScheme;
        c24271Bd6.A01 = c23923BRa;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24271Bd6);
        C29X c29xA0K = AbstractC165637oT.A0K(C61672qw.A00(null, num, 100.0f, 0), AbstractC165607oQ.A0s(C0RG.A02, 0, AbstractC165627oS.A0B()), 0, AbstractC22356AkH.A05());
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColors(new int[]{0, 2130706432});
        C29X c29xA012 = C61692qy.A01(c29xA0K, num, gradientDrawable, 2);
        C28u c28u = C28u.FLEX_END;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        CSj cSj = this.A03;
        C26995Cmx c26995Cmx = this.A02;
        C22690Apq c22690ApqA01 = C22690Apq.A01(c2jgA0T, 41);
        C18O.A1M(cSj, iA0A, c26995Cmx);
        C24636Biz c24636Biz = new C24636Biz();
        c24636Biz.A00 = fbUserSession;
        c24636Biz.A04 = migColorScheme;
        c24636Biz.A03 = cSj;
        c24636Biz.A02 = c26995Cmx;
        c24636Biz.A01 = c23923BRa;
        c24636Biz.A05 = c22690ApqA01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V2.A00(c24636Biz);
        C24750yX.A0G(c45761zkA0K, 3);
        C24540BhR c24540BhR = new C24540BhR();
        c24540BhR.A00 = fbUserSession;
        c24540BhR.A04 = migColorScheme;
        c24540BhR.A01 = c45761zkA0K;
        c24540BhR.A03 = c26995Cmx;
        c24540BhR.A02 = c23923BRa;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(AbstractC22354AkF.A0c(c24540BhR, c41681s62, c2h4A0V2, c29xA012, c28u));
        return C2H5.A0A(c41681s6, c2h4A0V, c29xA01);
    }
}
