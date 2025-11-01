package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.BkH, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24716BkH extends C1H4 {
    public C2ON A00;
    public FbUserSession A01;
    public BTG A02;
    public CZN A03;
    public MigColorScheme A04;
    public String A05;
    public String A06;
    public Function0 A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C22877At9 c22877At9A2N;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        MigColorScheme migColorScheme = this.A04;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0Q = AbstractC22363AkO.A0Q(AbstractC165607oQ.A0d(null, AbstractC22361AkM.A0d(num, iBHB)), num, 100.0f, zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A01;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA0l = AbstractC22354AkF.A0l(c41681s62, migColorScheme);
        c93934aXA0l.A2a(zA1b);
        c93934aXA0l.A2c(zA1b);
        c93934aXA0l.A2b(zA1b);
        c93934aXA0l.A2X(this.A06);
        AbstractC22358AkJ.A1I(c2h4A0V, c93934aXA0l, new C28262DSi(this.A03, 1));
        int iA02 = AbstractC22353AkE.A02();
        C0CN c0cn = new C0CN();
        BTG btg = this.A02;
        float fA00 = AbstractC26246CaH.A00(btg.A04) + (iA02 * 2);
        List list = (List) btg.A00;
        C29X c29xA0J = AbstractC165637oT.A0J(null, fA00 * list.size(), zA1b ? 1 : 0);
        C27096Con c27096Con = new C27096Con(new C22424AlO(this, 16), zA1b ? 1 : 0);
        long jA05 = AbstractC22352AkD.A05(iA02);
        C23198Ayq c23198AyqA00 = Ca6.A00(c2h4A0V, null, AbstractC22352AkD.A0f(jA05), null, AbstractC22352AkD.A0f(jA05));
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s62);
        AnonymousClass655.A02(anonymousClass655A0Y, list, C29765Dxy.A00, new C22608AoS(7, c0cn, this, fbUserSession));
        c2h4A0V.A00(new C120995n2(c4fk, c23198AyqA00, null, null, null, c29xA0J, null, AnonymousClass657.A06(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z), anonymousClass655A0Y.A01, null, c27096Con, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, zA1b, zA1b));
        if (btg.A02) {
            C22876At8 c22876At8A05 = C22877At9.A05(c41681s62);
            c22876At8A05.A0G();
            c22876At8A05.A2Q(migColorScheme);
            if (list.isEmpty()) {
                int i = AbstractC22358AkJ.A0J(c41681s62).heightPixels;
                c22876At8A05.A0R();
                c22876At8A05.A22(AnonymousClass277.TOP, i / 2);
            } else {
                c22876At8A05.A25(C2GD.RELATIVE);
                c22876At8A05.A2P(36.0f);
                c22876At8A05.A0s(6.0f);
            }
            c22877At9A2N = c22876At8A05.A2N();
        } else {
            c22877At9A2N = null;
        }
        return AbstractC165607oQ.A0Y(c22877At9A2N, c41681s6, c2h4A0V, c29xA0Q);
    }
}
