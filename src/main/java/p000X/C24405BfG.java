package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.BfG, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24405BfG extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public User A02;
    public Function1 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, C29974E3p.A00(this, c479229a, 44));
        Function1 function1A012 = AbstractC76923hg.A01(c479229a, C29974E3p.A00(this, c479229a, 45));
        C27628Cyu c27628Cyu = (C27628Cyu) AbstractC29061Hl.A06(this.A00, 69553);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A00, 0, Double.doubleToRawLongBits(80.0d));
        Integer num = C0RG.A08;
        C29X c29xA01 = C61692qy.A01(AbstractC22361AkM.A0K(C61692qy.A01(AbstractC165637oT.A0R(c29xA00, num, 0, true), C0RG.A1G, function1A01, 2), 0), C0RG.A15, function1A012, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        LightColorScheme.A00();
        User user = this.A02;
        C51332Ox c51332OxA02 = c27628Cyu.A02(ImmutableList.m411of((Object) user.A0n));
        MigColorScheme migColorScheme = this.A01;
        C24750yX.A0G(migColorScheme, 0);
        AnonymousClass572 anonymousClass572 = new AnonymousClass572();
        anonymousClass572.A02(migColorScheme);
        anonymousClass572.A03(c51332OxA02);
        anonymousClass572.A01(AbstractC53282Ze.A0A);
        C27315CsV c27315CsV = new C27315CsV(null, anonymousClass572.A00(), migColorScheme, true, false);
        long jA04 = AbstractC165617oR.A04();
        C29X c29xA002 = C61682qx.A00(C61682qx.A00(null, num, 0, jA04), C0RG.A0I, 0, jA04);
        C24166BbP c24166BbP = new C24166BbP();
        c24166BbP.A02 = c27315CsV;
        c24166BbP.A00 = 80;
        c24166BbP.A01 = c29xA002;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24166BbP);
        C29X c29xA0J = AbstractC22363AkO.A0J(null, EnumC45451zD.A05, 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String strA0z = AbstractC22353AkE.A0z(user);
        C29T c29t = C29T.A0A;
        C29V c29v = C29V.A09;
        C29W c29w = C29W.A02;
        AbstractC165627oS.A1H(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, c29w, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA0z, null, null, 1.0f, Float.MAX_VALUE, 2, true, false, true, false, false, false, false), c41681s62, c2h4A0V2, c2h4A0V, c29xA0J);
        return C2H5.A0E(c41681s6, c2h4A0V, c29xA01);
    }
}
