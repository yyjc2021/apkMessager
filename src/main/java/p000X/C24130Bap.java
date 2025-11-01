package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01925;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bap, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24130Bap extends C1H4 {
    public FbUserSession A00;
    public Cn4 A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC22355AkG.A0q(c479229a, 66204);
        C06I c06i = (C06I) C272118f.A01(3);
        FbUserSession fbUserSession = this.A00;
        C29V c29v = C29V.A0B;
        EnumC26023CNx enumC26023CNx = EnumC26023CNx.A01;
        C29Y c29y = C29X.A02;
        C18P.A1J(fbUserSession, c06i);
        C24595BiK c24595BiK = new C24595BiK();
        c24595BiK.A01 = fbUserSession;
        c24595BiK.A03 = c29v;
        c24595BiK.A04 = c06i;
        c24595BiK.A05 = false;
        c24595BiK.A00 = enumC26023CNx;
        c24595BiK.A02 = c29y;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C28u c28u = C28u.CENTER;
        C29X c29xA0V = AbstractC22360AkL.A0V(null, new C22538AnI(4, c479229a, this));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Drawable drawable = AbstractC480329m.A00(c2h4A0V).getDrawable(C01925.ent_gaming_2022_rp_privacy);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s62, 0);
        c49312FhA05.A0s(16.0f);
        c49312FhA05.A2S(drawable);
        c49312FhA05.A0p(48.0f);
        c49312FhA05.A0a(48.0f);
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA05);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132020973);
        C2HE c2heA05 = C2H9.A05(c41681s62, 0);
        c2heA05.A0s(12.0f);
        c2heA05.A0u(11.0f);
        c2heA05.A0G();
        c2heA05.A2p(migColorScheme);
        c2heA05.A2q(strA08);
        c2heA05.A2T();
        c2heA05.A2X();
        c2heA05.A0L();
        AbstractC93744aC.A1H(c2h4A0V, c2heA05);
        long jA0G = AbstractC165627oS.A0G();
        Integer num = C0RG.A0A;
        AbstractC165627oS.A1I(c24595BiK, c41681s62, AbstractC165627oS.A0V(c41681s62), c2h4A0V, C61682qx.A00(null, num, 0, jA0G));
        C29X c29xA0O = AbstractC165637oT.A0O(null, num, 16.0d, 0);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C24059BZg c24059BZgA05 = C25400Bw0.A05(c41681s63);
        c24059BZgA05.A2P(fbUserSession);
        c24059BZgA05.A2Q(migColorScheme);
        c24059BZgA05.A01.A01 = C22538AnI.A00(c2h4A0V2, this, 3);
        c2h4A0V2.A00(c24059BZgA05.A2N());
        String strA082 = AbstractC480029j.A08(c2h4A0V2, 2132020971);
        C2HE c2heA052 = C2H9.A05(c41681s63, 0);
        c2heA052.A0u(11.0f);
        c2heA052.A1o(c28u);
        c2heA052.A2p(migColorScheme);
        c2heA052.A2q(strA082);
        c2heA052.A2n(c29v);
        c2heA052.A2Z();
        c2heA052.A0L();
        AbstractC165627oS.A1H(c2heA052.A2N(), c41681s62, c2h4A0V2, c2h4A0V, c29xA0O);
        return C2H5.A0B(c41681s6, c2h4A0V, c29xA0V);
    }
}
