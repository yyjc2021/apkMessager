package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.LuD, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46225LuD extends AbstractC39182Ii6 {
    public C273418w A00;
    public LithoView A01;
    public M28 A02;
    public MigColorScheme A03;

    public static final void A00(C46225LuD c46225LuD) {
        LithoView lithoView = c46225LuD.A01;
        C93934aX c93934aXA05 = C93914aV.A05(lithoView.A0A);
        c93934aXA05.A2T(c46225LuD.A03);
        c93934aXA05.A2S(2132019128);
        c93934aXA05.A2U(EnumC34121dP.A04);
        LFS.A00(c93934aXA05, c46225LuD, 3);
        c93934aXA05.A2a(true);
        AbstractC22355AkG.A1M(lithoView, c93934aXA05);
    }

    @Override // p000X.AbstractC39182Ii6
    public void A0c(MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 0);
        super.A0c(this.A03);
        if (migColorScheme.equals(this.A03)) {
            return;
        }
        this.A03 = migColorScheme;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(getContext());
        M28 m28 = this.A02;
        MigColorScheme migColorScheme2 = this.A03;
        C18O.A1K(fbUserSessionA0G, 0, migColorScheme2);
        if (!migColorScheme2.equals(m28.A04)) {
            m28.A04 = migColorScheme2;
            M28.A00(fbUserSessionA0G, m28);
        }
        A00(this);
    }
}
