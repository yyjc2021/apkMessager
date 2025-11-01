package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class CH8 extends AbstractC88524Ao {
    public final MigColorScheme A00;

    @NeverInline
    public CH8(MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 1);
        this.A00 = migColorScheme;
    }

    @Override // p000X.AbstractC88524Ao
    public C1GB A00(C1GB c1gb, C41681s6 c41681s6, C3d3 c3d3, Object obj) {
        String str;
        boolean zA0V = C24750yX.A0V(c41681s6, c1gb);
        C24750yX.A0G(c3d3, 3);
        C28472DbN c28472DbN = (C28472DbN) ((C52992Xz) c3d3).A01.A00(C28472DbN.A01);
        if (c28472DbN == null || (str = c28472DbN.A00) == null) {
            return c1gb;
        }
        String strA0u = AbstractC165617oR.A0u(c41681s6, str, 2132030942);
        C53122Yn c53122YnA00 = AbstractC53102Yl.A00(C0RG.A01);
        FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c41681s6);
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        anonymousClass273A00.A2P(c1gb);
        MigColorScheme migColorScheme = this.A00;
        C29T c29t = c53122YnA00.A06;
        C29V c29v = c53122YnA00.A02;
        AbstractC165637oT.A11(zA0V ? 1 : 0, fbUserSessionA09, migColorScheme, c29t);
        C24750yX.A0G(c29v, 5);
        C24551Bhc c24551Bhc = new C24551Bhc();
        c24551Bhc.A00 = fbUserSessionA09;
        c24551Bhc.A03 = migColorScheme;
        c24551Bhc.A04 = strA0u;
        c24551Bhc.A02 = c29t;
        c24551Bhc.A01 = c29v;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC22352AkD.A0S(c24551Bhc, anonymousClass273A00);
    }
}
