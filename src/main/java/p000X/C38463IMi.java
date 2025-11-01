package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.IMi */
/* loaded from: classes8.dex */
public final class C38463IMi extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public String A02;
    public boolean A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        HT4 ht4A0J;
        C36798HdS c36798HdS;
        C36799HdT c36799HdTA0w;
        C36800HdU c36800HdUA0w;
        C36801HdV c36801HdVA0w;
        C36802HdW c36802HdWA0w;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43457Kfm.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C43456Kfl.A00);
        C2JG c2jgA003 = C2JB.A00(c479229a, C43458Kfn.A00);
        C2JI.A00(c479229a, new C22368AkU(32, c2jgA002, c479229a, this, c2jgA00), new Object[]{c2jgA003});
        HT4 ht4 = (HT4) c2jgA00.A00();
        String strA0t = (ht4 == null || (ht4A0J = C18N.A0J(ht4, I5I.class, -638957457, -1154083966)) == null || (c36798HdS = (C36798HdS) AbstractC165607oQ.A0H(ht4A0J, C36798HdS.class, -2001937414, 1015453512)) == null || (c36799HdTA0w = c36798HdS.A0w()) == null || (c36800HdUA0w = c36799HdTA0w.A0w()) == null || (c36801HdVA0w = c36800HdUA0w.A0w()) == null || (c36802HdWA0w = c36801HdVA0w.A0w()) == null) ? null : c36802HdWA0w.A0t(1502950793);
        C29Y c29y = C29X.A02;
        C29X c29xA0P = AbstractC165637oT.A0P(null, C0RG.A01, 0);
        if (strA0t == null) {
            return C2H5.A0Q(c479229a.A06, c29xA0P);
        }
        boolean zA1Y = AbstractC165627oS.A1Y(c2jgA002);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        return zA1Y ? AbstractC165607oQ.A0Y(new C24910BnP(this.A00, this.A01, new C29102DnB(c2jgA003, 19)), c41681s6, c2h4A0V, c29xA0P) : AbstractC165607oQ.A0Y(new HXW(null, this.A00, null, strA0t, null), c41681s6, c2h4A0V, c29xA0P);
    }
}
