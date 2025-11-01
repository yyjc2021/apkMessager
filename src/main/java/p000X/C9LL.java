package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.9LL */
/* loaded from: classes5.dex */
public final class C9LL extends C1H4 {
    public FbUserSession A00;
    public C23363B5j A01;
    public MigColorScheme A02;
    public List A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C57162hE c57162hE = (C57162hE) C2J4.A00(c479229a, AY9.A00, new Object[0]);
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, new C22667ApT(12, c479229a, this, c57162hE));
        C2JG c2jgA00 = C2JB.A00(c479229a, AYA.A00);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A1O, 0, Double.doubleToRawLongBits(AbstractC165607oQ.A02(EnumC45451zD.A06)));
        C22404Al4 c22404Al4 = new C22404Al4(this, 35);
        Integer num = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(c29xA00, num, c22404Al4);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C29X c29xA002 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
        long jA04 = AbstractC165617oR.A04();
        MigColorScheme migColorScheme = this.A02;
        boolean z = this.A04;
        C22404Al4 c22404Al42 = new C22404Al4(c2jgA00, 34);
        AbstractC93764aE.A0j(1, fbUserSession, migColorScheme, c57162hE);
        C9LK c9lk = new C9LK();
        c9lk.A00 = fbUserSession;
        c9lk.A02 = migColorScheme;
        c9lk.A01 = c57162hE;
        c9lk.A04 = z;
        c9lk.A03 = c22404Al42;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(new C22828AsM(c9lk, c29xA002, null, null, null, null, jA04, jA04, false, true, false, false, true, true));
        boolean zA1Y = AbstractC165627oS.A1Y(c2jgA00);
        C29X c29xA003 = C61672qw.A00(null, num, 100.0f, 0);
        Integer num2 = C0RG.A0C;
        C29X c29xA004 = C61672qw.A00(c29xA003, num2, 0.0f, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C23198Ayq c23198AyqA00 = Ca6.A00(c2h4A0V2, null, new C2H6(Double.doubleToRawLongBits(AbstractC165607oQ.A00())), null, null);
        C29X c29xA0O = AbstractC165637oT.A0O(C61672qw.A00(null, num, 100.0f, 0), num2, 60.0d, 0);
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s63 = c2h4A0V2.A00;
        AnonymousClass050 anonymousClass050 = c41681s63.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z2 = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655 = new AnonymousClass655(c41681s63);
        AnonymousClass655.A02(anonymousClass655, this.A03, C21799Aaa.A00, new C22608AoS(23, function1A01, this, fbUserSession));
        c2h4A0V2.A00(new C120995n2(c4fk, c23198AyqA00, null, null, null, c29xA0O, null, AnonymousClass657.A08(c41681s63, c77983jn, AbstractC165617oR.A02(c2h4A0V2, jA04), z2), anonymousClass655.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false));
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s63, false);
        c2heA0o.A2h(2132031141);
        MigColorScheme migColorScheme2 = this.A02;
        c2heA0o.A2p(migColorScheme2);
        c2heA0o.A2o(C29T.A0B);
        C29V c29v = C29V.A0B;
        c2heA0o.A2n(c29v);
        AbstractC93744aC.A1H(c2h4A0V2, c2heA0o);
        return AbstractC165607oQ.A0Z(AbstractC165607oQ.A0a(new C25098BqR(C61682qx.A00(C61672qw.A00(null, num, 100.0f, 0), C0RG.A06, 0, C18O.A05(EnumC45451zD.A03)), c29v, new DS7(12, c2h4A0V2, c57162hE, this), EnumC94054aj.A02, migColorScheme2, AbstractC480029j.A08(c2h4A0V2, 2132031143), null, null, null, zA1Y), c41681s62, c2h4A0V2, c29xA004), c41681s6, c2h4A0V, c29xA0Y);
    }
}
