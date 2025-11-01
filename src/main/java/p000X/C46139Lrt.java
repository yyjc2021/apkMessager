package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Lrt, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46139Lrt extends C1H4 {
    public long A00;
    public FbUserSession A01;
    public C9HF A02;
    public C209749yV A03;
    public MigColorScheme A04;
    public String A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C27294Cs9 c27294Cs9;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, OO8.A00);
        if (AbstractC165627oS.A1Y(c2jgA00)) {
            return null;
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C41681s6 c41681s62 = c2h4A00.A00;
        C27294Cs9 c27294Cs92 = null;
        C2H4 c2h4A002 = C1GB.A00(c41681s62);
        FbUserSession fbUserSession = this.A01;
        MigColorScheme migColorScheme = this.A04;
        C9HF c9hf = this.A02;
        String str = c9hf.A06;
        String str2 = c9hf.A00;
        String str3 = c9hf.A01;
        C21251AEg c21251AEg = new C21251AEg(1, c2h4A002, c2jgA00, this);
        String str4 = c9hf.A05;
        if (C24750yX.areEqual(str4, "")) {
            c27294Cs9 = null;
        } else {
            c27294Cs9 = new C27294Cs9(new ViewOnClickListenerC48816NbT(c2h4A002, this, 20), MFO.SECONDARY, str4);
        }
        String str5 = c9hf.A03;
        if (!C24750yX.areEqual(str5, "")) {
            c27294Cs92 = new C27294Cs9(new ViewOnClickListenerC48816NbT(c2h4A002, this, 21), MFO.PRIMARY, str5);
        }
        c2h4A002.A00(new C25099BqS(fbUserSession, c21251AEg, migColorScheme, null, str3, str, str2, AbstractC16250gj.A1I(c27294Cs9, c27294Cs92)));
        c2h4A00.A00(C2H5.A03(c41681s62, c2h4A002));
        return C2H5.A03(c41681s6, c2h4A00);
    }
}
