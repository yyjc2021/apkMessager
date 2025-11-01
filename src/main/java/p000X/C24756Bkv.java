package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.Bkv */
/* loaded from: classes6.dex */
public final class C24756Bkv extends C1H4 {
    public FbUserSession A00;
    public C26078CQv A01;
    public MigColorScheme A02;
    public C35254Gon A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C41681s6 c41681s6 = c479229a.A06;
        MigColorScheme migColorScheme = this.A02;
        Drawable drawableA00 = AbstractC26294Cb3.A00(c41681s6, migColorScheme);
        Integer num = C0RG.A00;
        C61692qy c61692qyA0t = AbstractC165607oQ.A0t(num, drawableA00, 2);
        C26T c26tA0Y = null;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, c61692qyA0t);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C24014BXn c24014BXnA06 = C25492BxU.A06(c41681s62);
        FbUserSession fbUserSession = this.A00;
        C25492BxU c25492BxU = c24014BXnA06.A01;
        c25492BxU.A00 = fbUserSession;
        BitSet bitSet = c24014BXnA06.A02;
        bitSet.set(3);
        c25492BxU.A03 = this.A05;
        bitSet.set(2);
        c25492BxU.A06 = this.A08;
        bitSet.set(6);
        c25492BxU.A04 = this.A06;
        bitSet.set(4);
        c25492BxU.A05 = this.A07;
        bitSet.set(5);
        c25492BxU.A01 = this.A03;
        bitSet.set(1);
        c25492BxU.A02 = migColorScheme;
        bitSet.set(zA1b ? 1 : 0);
        c25492BxU.A07 = this.A04;
        c25492BxU.A0B = zA1b;
        c25492BxU.A08 = zA1b;
        c25492BxU.A0A = zA1b;
        AbstractC88894Cm.A05(bitSet, c24014BXnA06.A03, 7);
        c24014BXnA06.A0D();
        c2h4A0V.A00(c24014BXnA06.A01);
        C26078CQv c26078CQv = this.A01;
        if (c26078CQv != null) {
            C24068BZp c24068BZpA06 = C24068BZp.A06(fbUserSession, c41681s62);
            c24068BZpA06.A2L("");
            c24068BZpA06.A2T(c26078CQv.A00);
            c24068BZpA06.A2R(migColorScheme);
            AbstractC165617oR.A1L(c24068BZpA06, new C29971E3m(7, c2h4A0V, this));
            C29X c29xA0P = AbstractC165637oT.A0P(null, num, zA1b ? 1 : 0);
            long jA0B = AbstractC165627oS.A0B();
            C29X c29xA0K = AbstractC165637oT.A0K(AbstractC22360AkL.A0T(c29xA0P, zA1b ? 1 : 0, jA0B), AbstractC22353AkE.A0l(zA1b ? 1 : 0, AbstractC165627oS.A0H()), zA1b ? 1 : 0, jA0B);
            c26tA0Y = AbstractC165607oQ.A0Y(c24068BZpA06.A2N(), c41681s62, AbstractC165627oS.A0V(c41681s62), c29xA0K);
        }
        return AbstractC165607oQ.A0Z(c26tA0Y, c41681s6, c2h4A0V, c29xA0d);
    }
}
