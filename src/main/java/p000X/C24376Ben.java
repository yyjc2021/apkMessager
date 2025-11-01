package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01903;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Ben */
/* loaded from: classes6.dex */
public final class C24376Ben extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public Function0 A02;
    public Function0 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0J = AbstractC22362AkN.A0J(AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0f(C0RG.A00, zA1b ? 1 : 0)), AbstractC22352AkD.A00(EnumC45451zD.A07), zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A01;
        C49312Fh c49312FhA0V = AbstractC22353AkE.A0V(c2h4A0V, zA1b ? 1 : 0);
        c49312FhA0V.A2R(C01903.messenger_qps_messenger_bell_qp_36_alpha);
        AbstractC165617oR.A1E(c49312FhA0V, EnumC45451zD.A05);
        return AbstractC165617oR.A0J(new C25134Br1(fbUserSession, c49312FhA0V.A2N(), null, null, new DSP(this, 5), migColorScheme, null, null, AbstractC480029j.A08(c2h4A0V, 2132024516), AbstractC480029j.A08(c2h4A0V, 2132024514), AbstractC480029j.A08(c2h4A0V, 2132024515), null, true, true), c41681s6, c2h4A0V, c29xA0J);
    }
}
