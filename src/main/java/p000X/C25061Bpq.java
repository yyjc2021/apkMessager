package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;

/* renamed from: X.Bpq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25061Bpq extends C1H4 {
    public static final C29V A07 = C29V.A09;
    public View.OnClickListener A00;
    public FbUserSession A01;
    public C29V A02;
    public MigColorScheme A03;
    public ThreadThemeInfo A04;
    public CharSequence A05;
    public CharSequence A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C136596am c136596am = (C136596am) AbstractC22355AkG.A0q(c479229a, 67069);
        ThreadThemeInfo threadThemeInfo = this.A04;
        MigColorScheme migColorScheme = this.A03;
        C24750yX.A0G(migColorScheme, 1);
        C273418w.A0G(c136596am.A00);
        int iA00 = C84583wT.A00(migColorScheme, threadThemeInfo);
        C29Y c29y = C29X.A02;
        long jA05 = C18O.A05(EnumC45451zD.A06);
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        C29X c29xA0L = AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(C0RG.A06, 0, jA05), 0, C18O.A05(enumC45451zD));
        Integer num = C0RG.A00;
        C29X c29xA0f = AbstractC22362AkN.A0f(AbstractC165637oT.A0P(c29xA0L, num, 0), num, iA00);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C28u c28u = C28u.CENTER;
        C29X c29xA01 = C61692qy.A01(null, num, c28u, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C2HE c2heA0n = AbstractC165607oQ.A0n(c2h4A0V2.A00, migColorScheme, 0);
        c2heA0n.A2W();
        C29V c29v = this.A02;
        if (c29v == null) {
            c29v = A07;
        }
        c2heA0n.A2n(c29v);
        c2heA0n.A2q(this.A06);
        AbstractC165627oS.A1H(c2heA0n.A2N(), c41681s62, c2h4A0V2, c2h4A0V, c29xA01);
        C29X c29xA0N = AbstractC165637oT.A0N(C61682qx.A00(null, C0RG.A1G, 0, C18O.A05(enumC45451zD)), AbstractC22355AkG.A0e(C0RG.A0C, 1), num, c28u, 1);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        C24058BZf c24058BZfA05 = C25454Bws.A05(c2h4A0V3.A00);
        c24058BZfA05.A2P(migColorScheme);
        c24058BZfA05.A2R(this.A05);
        c24058BZfA05.A01.A00 = this.A00;
        AbstractC165627oS.A1H(c24058BZfA05.A2N(), c41681s62, c2h4A0V3, c2h4A0V, c29xA0N);
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA0f);
    }
}
