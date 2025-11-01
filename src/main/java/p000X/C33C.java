package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.33C */
/* loaded from: classes2.dex */
public final class C33C extends C1H4 {
    public FbUserSession A00;
    public C26862Ckm A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A02;
        C49312Fh c49312FhA05 = C49302Fg.A05(c479229a.A06, 0);
        c49312FhA05.A0t(EnumC45451zD.A05.A00());
        c49312FhA05.A2R(C01892.messenger_qps_messenger_encrypted_chat_qp_alpha);
        return new C25134Br1(fbUserSession, c49312FhA05.A2N(), null, null, new DSP(this, 4), migColorScheme, null, null, AbstractC480029j.A08(c479229a, 2132030520), AbstractC480029j.A08(c479229a, 2132030519), AbstractC480029j.A08(c479229a, 2132020935), null, true, true);
    }
}
