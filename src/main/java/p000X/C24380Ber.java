package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Ber, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24380Ber extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public List A02;
    public Function2 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A00, AbstractC165607oQ.A0f(this.A01.BHB()), 2));
        Integer num = C0RG.A01;
        C29X c29xA0R = AbstractC165637oT.A0R(AbstractC22360AkL.A0T(C61672qw.A00(c29xA0d, num, 1.0f, 1), zA1b ? 1 : 0, AbstractC480029j.A01(c479229a)), num, 2, true);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        int i = D9Y.A00;
        int i2 = D9Y.A01;
        LightColorScheme.A00();
        MigColorScheme migColorScheme = this.A01;
        C24750yX.A0G(migColorScheme, zA1b ? 1 : 0);
        AnonymousClass578 anonymousClass578A01 = D9Y.A01(migColorScheme, AbstractC480029j.A08(c2h4A0V, 2132034179), i2, i, AbstractC22353AkE.A00());
        C41681s6 c41681s62 = c2h4A0V.A00;
        AbstractC22359AkK.A1L(c2h4A0V, anonymousClass578A01, C58G.A05(c41681s62));
        C29X c29xA0P = AbstractC165637oT.A0P(null, num, zA1b ? 1 : 0);
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s62);
        AnonymousClass655.A02(anonymousClass655A0Y, AbstractC12100Xa.A11(this.A02), E08.A00, new C29996E4l(this, 26));
        return AbstractC165607oQ.A0Y(new C120995n2(c4fk, null, null, null, null, c29xA0P, null, AnonymousClass657.A06(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, zA1b, zA1b), c41681s6, c2h4A0V, c29xA0R);
    }
}
