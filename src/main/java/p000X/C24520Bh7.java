package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.Bh7, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24520Bh7 extends C1H4 {
    public FbUserSession A00;
    public C89744Gn A01;
    public IFB A02;
    public C23889BPq A03;
    public MigColorScheme A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        IFB ifb = this.A02;
        C56812gb c56812gb = new C56812gb(null, AbstractC12100Xa.A0i(ifb.A06));
        C41681s6 c41681s6 = c479229a.A06;
        C56842ge c56842geA05 = C56832gd.A05(c41681s6);
        c56842geA05.A2T(this.A00);
        c56842geA05.A2U(this.A04);
        C23889BPq c23889BPq = this.A03;
        long j = c23889BPq.A07;
        int iA02 = AbstractC165617oR.A02(c479229a, j);
        C56832gd c56832gd = c56842geA05.A01;
        c56832gd.A05 = iA02;
        c56842geA05.A2Q(4.0f);
        c56842geA05.A2P(2.0f);
        c56832gd.A00 = ifb.A00;
        c56842geA05.A2W(true);
        c56832gd.A0B = true;
        c56832gd.A01 = c23889BPq.A00;
        c56842geA05.A2V(c56812gb);
        c56842geA05.A1y(AnonymousClass277.START, AbstractC165617oR.A02(c479229a, c23889BPq.A09));
        C28u c28u = C28u.CENTER;
        c56842geA05.A1o(c28u);
        if (!ifb.A07) {
            c56842geA05.A1a(this.A01);
        }
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0K = AbstractC165637oT.A0K(C61692qy.A01(null, num, c28u, 1), AbstractC22353AkE.A0l(0, c23889BPq.A0A), 0, c23889BPq.A08);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(c56842geA05.A2N());
        if (c23889BPq.A0G) {
            C49312Fh c49312FhA0V = AbstractC22353AkE.A0V(c2h4A0V, 0);
            AbstractC49322Fi.A00(c49312FhA0V, C61682qx.A00(null, num, 0, j));
            c49312FhA0V.A2R(C01892.msgr_add_yours_igreplyicon);
            c49312FhA0V.A1a(this.A01);
            AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA0V);
        }
        return C2H5.A0g(c41681s6, c2h4A0V, c29xA0K, null, null, null, null, null, true);
    }
}
