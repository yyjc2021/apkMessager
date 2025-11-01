package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;

/* renamed from: X.Bp0, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25009Bp0 extends C1H4 {
    public static final C29V A05 = C29V.A0B;
    public FbUserSession A00;
    public C29V A01;
    public MigColorScheme A02;
    public ThreadThemeInfo A03;
    public CharSequence A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C136596am c136596am = (C136596am) AbstractC22355AkG.A0q(c479229a, 67069);
        ThreadThemeInfo threadThemeInfo = this.A03;
        MigColorScheme migColorScheme = this.A02;
        C24750yX.A0G(migColorScheme, 1);
        C273418w.A0G(c136596am.A00);
        int iA00 = C84583wT.A00(migColorScheme, threadThemeInfo);
        C29Y c29y = C29X.A02;
        long jA07 = AbstractC22359AkK.A07();
        C29X c29xA0L = AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(C0RG.A06, 0, jA07), 0, C18O.A05(EnumC45451zD.A07));
        Integer num = C0RG.A00;
        C29X c29xA0f = AbstractC22362AkN.A0f(C61672qw.A00(c29xA0L, num, 100.0f, 0), num, iA00);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C2HE c2heA0n = AbstractC165607oQ.A0n(c2h4A0V.A00, migColorScheme, 0);
        c2heA0n.A2q(this.A04);
        C29V c29v = this.A01;
        if (c29v == null) {
            c29v = A05;
        }
        c2heA0n.A2n(c29v);
        c2heA0n.A2W();
        c2heA0n.A2Q();
        c2heA0n.A0q(100.0f);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0n);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0f);
    }
}
