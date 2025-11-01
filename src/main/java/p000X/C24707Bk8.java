package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bk8, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24707Bk8 extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public C26126CSx A02;
    public Function0 A03;
    public Function0 A04;
    public Function1 A05;
    public Function1 A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C26126CSx c26126CSx = this.A02;
        List list = c26126CSx.A00;
        boolean zA1U = AnonymousClass001.A1U(C2J4.A00(c479229a, new C50888OgQ(this, 9), new Object[]{list}));
        C28u c28u = C28u.CENTER;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(null, num, 100.0f, 0);
        Integer num2 = C0RG.A01;
        C29X c29xA0W = AbstractC22360AkL.A0W(C61692qy.A01(AbstractC165637oT.A0Q(AbstractC120875mq.A00(C61672qw.A00(c29xA00, num2, 100.0f, 0), 0.4f), num, this.A01.Abf(), 2), num2, true, 2), E2M.A00, 2);
        C41681s6 c41681s62 = c2h4A0V.A00;
        AbstractC22362AkN.A1O(c41681s62, c2h4A0V, c29xA0W);
        C29X c29xA0O = AbstractC165637oT.A0O(null, num, 376.0d, 0);
        long jA0G = AbstractC165627oS.A0G();
        C29X c29xA01 = C61692qy.A01(C61682qx.A00(c29xA0O, C0RG.A08, 0, jA0G), C0RG.A05, new HU7(5), 2);
        Integer num3 = C0RG.A0N;
        C29X c29xA012 = C61692qy.A01(c29xA01, num3, true, 2);
        MigColorScheme migColorScheme = this.A01;
        C29X c29xA0Q = AbstractC165637oT.A0Q(c29xA012, num, migColorScheme.Ab7(), 2);
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num4 = C0RG.A0Y;
        C29X c29xA013 = C61692qy.A01(c29xA0Q, num4, c2gd, 1);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C29X c29xA002 = C61682qx.A00(C61682qx.A00(C61692qy.A01(null, num4, c2gd, 1), num3, 1, jA0G), num4, 1, jA0G);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C79063lu c79063luA05 = C79053lt.A05(c2h4A0V3.A00);
        c79063luA05.A2R(this.A00);
        c79063luA05.A2S(EnumC34141dR.A16);
        c79063luA05.A2L("");
        c79063luA05.A2P();
        c79063luA05.A2Y(this.A01);
        c79063luA05.A2V(C29V.A09);
        c79063luA05.A2X(EnumC79033lr.A03);
        AbstractC22356AkH.A1L(c79063luA05, new C187868si(this, 21));
        AbstractC165627oS.A1I(c79063luA05.A2O(), c41681s63, c2h4A0V3, c2h4A0V2, c29xA002);
        C2HE c2heA05 = C2H9.A05(c41681s63, 0);
        c2heA05.A2h(2132019809);
        c2heA05.A1o(c28u);
        c2heA05.A2Q();
        c2heA05.A2d();
        c2heA05.A2T();
        AbstractC22358AkJ.A1H(c2h4A0V2, this.A01, c2heA05);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_AROUND;
        C29X c29xA0K = AbstractC22362AkN.A0K(C61672qw.A00(null, num, 100.0f, 0), AbstractC165607oQ.A02(EnumC45451zD.A06), 0);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        BZF bzfA05 = C25484BxM.A05(c2h4A0V4.A00);
        bzfA05.A2P(this.A00);
        bzfA05.A2Q(this.A01);
        bzfA05.A01.A0C = true;
        bzfA05.A0q(100.0f);
        bzfA05.A01.A0A = AbstractC480029j.A08(c2h4A0V4, 2132019810);
        bzfA05.A01.A04 = AbstractC165607oQ.A0b(new C187868si(this, 22));
        c2h4A0V2.A00(AbstractC22354AkF.A0Z(bzfA05.A2N(), c41681s63, c2h4A0V4, c29xA0K, enumC49622Gn));
        FbUserSession fbUserSession = this.A00;
        Function1 function1 = this.A06;
        boolean z = c26126CSx.A01;
        AbstractC93764aE.A0k(1, fbUserSession, list, function1);
        C24566Bhr c24566Bhr = new C24566Bhr();
        c24566Bhr.A00 = fbUserSession;
        c24566Bhr.A01 = migColorScheme;
        c24566Bhr.A02 = list;
        c24566Bhr.A03 = function1;
        c24566Bhr.A04 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V2.A00(c24566Bhr);
        C22824AsI c22824AsIA05 = C22825AsJ.A05(c41681s63);
        c22824AsIA05.A2Q(2132033398);
        c22824AsIA05.A2R(this.A01);
        c22824AsIA05.A01.A04 = EnumC112645Ps.A03;
        c22824AsIA05.A2M(zA1U);
        AbstractC165617oR.A1L(c22824AsIA05, new C187868si(this, 20));
        AbstractC165627oS.A1I(c22824AsIA05.A2N(), c41681s62, c2h4A0V2, c2h4A0V, c29xA013);
        return C2H5.A02(c41681s6, c2h4A0V);
    }
}
