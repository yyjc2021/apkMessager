package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Gzi */
/* loaded from: classes7.dex */
public final class C35715Gzi implements InterfaceC163847l9 {
    public Context A00;
    public AbstractC89334Eq A01;
    public FbUserSession A02;
    public C52082Sn A03;
    public C33842Fwk A04;

    @Override // p000X.InterfaceC163847l9
    /* renamed from: A00 */
    public C2SV Cpl(C41681s6 c41681s6, ENZ enz) {
        MigColorScheme migColorSchemeA0V = ECH.A0V(this.A00);
        C2Sd c2SdA05 = C2SV.A05(c41681s6);
        c2SdA05.A2a(true);
        c2SdA05.A2X(this.A03);
        c2SdA05.A2R(this.A01);
        AbstractC22352AkD.A1I(c41681s6);
        C32117EzH c32117EzH = new C32117EzH();
        c32117EzH.A00 = this.A02;
        c32117EzH.A03 = enz;
        c32117EzH.A02 = migColorSchemeA0V;
        c32117EzH.A01 = this.A04;
        c2SdA05.A2W(c32117EzH);
        return c2SdA05.A2N();
    }

    @Override // p000X.InterfaceC163847l9
    public C1GB Cq0(C41681s6 c41681s6) {
        return Cpl(c41681s6, ENZ.A00());
    }
}
