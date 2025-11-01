package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bij */
/* loaded from: classes6.dex */
public final class C24620Bij extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public MigColorScheme A02;
    public CharSequence A03;
    public Function0 A04;
    public Function0 A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, C29973E3o.A00(this, 1));
        Function1 function1A012 = AbstractC76923hg.A01(c479229a, C29973E3o.A00(this, 0));
        C29Y c29y = C29X.A02;
        int i = this.A00;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(i), 2));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C51542Pz c51542PzA05 = C51532Py.A05(c41681s62);
        c51542PzA05.A2R(0);
        MigColorScheme migColorScheme = this.A02;
        c51542PzA05.A2Q(migColorScheme.Aw9());
        c51542PzA05.A2P(0.5f);
        C2HE c2heA0e = AbstractC22353AkE.A0e(c51542PzA05.A2N(), c41681s62, c2h4A0V, 0);
        c2heA0e.A2Q();
        AbstractC22358AkJ.A1P(c2heA0e, this.A03);
        c2heA0e.A2p(migColorScheme);
        c2heA0e.A2s(true);
        c2heA0e.A2H(true);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(21.0d);
        long jA03 = AbstractC22363AkO.A03();
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(22.0d);
        Integer num2 = C0RG.A06;
        AbstractC49322Fi.A00(c2heA0e, AbstractC165637oT.A0K(C61682qx.A00(null, num2, 0, jDoubleToRawLongBits2), AbstractC22353AkE.A0l(0, jDoubleToRawLongBits), 0, jA03));
        AbstractC93744aC.A1H(c2h4A0V, c2heA0e);
        C29X c29xA0L = AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(num2, 0, C8t6.A02(num)), 0, C8t6.A02(C0RG.A0C));
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C22824AsI c22824AsIA05 = C22825AsJ.A05(c2h4A0V2.A00);
        c22824AsIA05.A2Q(2132026372);
        c22824AsIA05.A2R(migColorScheme);
        AbstractC22360AkL.A1D(c22824AsIA05, AbstractC22360AkL.A0W(null, function1A012, 2), C0RG.A0Y, function1A01);
        AbstractC165627oS.A1I(c22824AsIA05.A2N(), c41681s62, c2h4A0V2, c2h4A0V, c29xA0L);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0d);
    }
}
