package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BrM, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25155BrM extends C1H4 {
    public final FbUserSession A00;
    public final BTS A01;
    public final MigColorScheme A02;
    public final Function1 A03;

    public C25155BrM(FbUserSession fbUserSession, BTS bts, MigColorScheme migColorScheme, Function1 function1) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A02 = migColorScheme;
        this.A01 = bts;
        this.A03 = function1;
    }

    private final AnonymousClass271 A05(InterfaceC881248q interfaceC881248q) {
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0S = AbstractC165637oT.A0S(AbstractC93754aD.A0S(num, 100.0f, 0), num, C28u.CENTER);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C24064BZl c24064BZlA05 = C25372BvY.A05(c2h4A0V.A00);
        LightColorScheme.A00();
        C24064BZl.A06(c2h4A0V, c24064BZlA05, this.A02);
        return C2H5.A0Y(c41681s6AgU, c2h4A0V, c29xA0S);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        long jA0E = AbstractC165627oS.A0E();
        C29X c29xA0K = AbstractC165637oT.A0K(null, AbstractC165607oQ.A0s(C0RG.A1O, zA1b ? 1 : 0, jA0E), zA1b ? 1 : 0, jA0E);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        MigColorScheme migColorScheme = this.A02;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(AbstractC165637oT.A0Q(null, num, iBHB, 2), num, 100.0f, zA1b ? 1 : 0);
        Integer num2 = C0RG.A01;
        C29X c29xA002 = C61672qw.A00(c29xA00, num2, 100.0f, zA1b ? 1 : 0);
        long jA04 = AbstractC165617oR.A04();
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        BTS bts = this.A01;
        Iterator itA10 = AbstractC22353AkE.A10(bts.A00);
        while (itA10.hasNext()) {
            BSX bsx = (BSX) itA10.next();
            c2h4A0V2.A00(A05(c2h4A0V2));
            FbUserSession fbUserSession = this.A00;
            BSX bsx2 = (BSX) bts.A01;
            boolean zAreEqual = C24750yX.areEqual(bsx2 != null ? bsx2.A07 : null, bsx.A07);
            Function1 function1 = this.A03;
            ImmutableList.Builder builder = ImmutableList.builder();
            builder.add((Object) AbstractC26530CfE.A00(migColorScheme, "", zAreEqual));
            AbstractC272018e.A05(82137);
            C29X c29xA0W = AbstractC22360AkL.A0W(AbstractC165637oT.A0R(null, num2, 2, true), C22403Al3.A02(function1, bsx, 31), 2);
            C41681s6 c41681s63 = c2h4A0V2.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            C41681s6 c41681s64 = c2h4A0V3.A00;
            C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
            c1083656wA0c.A08(bsx.A06);
            AbstractC165627oS.A1H(AbstractC22364AkP.A0W(fbUserSession, c41681s64, c1083656wA0c, migColorScheme, builder), c41681s63, c2h4A0V3, c2h4A0V2, c29xA0W);
        }
        return AbstractC165607oQ.A0Y(new C22828AsM(AbstractC165617oR.A0H(A05(c2h4A0V2), c41681s62, c2h4A0V2), c29xA002, null, null, null, null, jA04, jA04, zA1b, zA1b, zA1b, zA1b, true, true), c41681s6, c2h4A0V, c29xA0K);
    }
}
