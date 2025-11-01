package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class CH7 extends AbstractC88524Ao {
    public final MigColorScheme A00;

    @NeverInline
    public CH7(MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 1);
        this.A00 = migColorScheme;
    }

    @Override // p000X.AbstractC88524Ao
    public C1GB A00(C1GB c1gb, C41681s6 c41681s6, C3d3 c3d3, Object obj) {
        boolean zA0V = C24750yX.A0V(c41681s6, c1gb);
        C24750yX.A0G(c3d3, 3);
        C28471DbM c28471DbM = (C28471DbM) ((C52992Xz) c3d3).A01.A00(C28471DbM.A01);
        if (c28471DbM == null) {
            return c1gb;
        }
        String str = c28471DbM.A00;
        C53122Yn c53122YnA00 = AbstractC53102Yl.A00(C0RG.A01);
        FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c41681s6);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A2P(c1gb);
        MigColorScheme migColorScheme = this.A00;
        C29T c29t = c53122YnA00.A06;
        C29V c29v = c53122YnA00.A02;
        C29Y c29y = C29X.A02;
        C29X c29xA0U = AbstractC22360AkL.A0U(null, C0RG.A0C, zA0V ? 1 : 0);
        AbstractC165637oT.A11(zA0V ? 1 : 0, fbUserSessionA09, migColorScheme, c29t);
        C24750yX.A0G(c29v, 5);
        C24641Bj4 c24641Bj4 = new C24641Bj4();
        c24641Bj4.A00 = fbUserSessionA09;
        c24641Bj4.A04 = migColorScheme;
        c24641Bj4.A05 = str;
        c24641Bj4.A03 = c29t;
        c24641Bj4.A02 = c29v;
        c24641Bj4.A01 = c29xA0U;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC22352AkD.A0S(c24641Bj4, anonymousClass273A01);
    }
}
