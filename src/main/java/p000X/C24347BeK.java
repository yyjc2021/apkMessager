package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BeK, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24347BeK extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public InterfaceC78183kB A02;
    public String A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        FbUserSession fbUserSession = this.A00;
        C53292Zf c53292Zf = AbstractC53282Ze.A0A;
        C24750yX.A0D(c53292Zf);
        InterfaceC78183kB interfaceC78183kB = this.A02;
        MigColorScheme migColorScheme = this.A01;
        String str = this.A03;
        EnumC53302Zg enumC53302Zg = EnumC53302Zg.ROUND_RECT;
        C29Y c29y = C29X.A02;
        return new C53312Zh(fbUserSession, C61672qw.A00(AbstractC165637oT.A0M(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A01, "android.view.View", 0)), AbstractC165607oQ.A0s(C0RG.A0H, 0, AbstractC22359AkK.A06()), 0, AbstractC22359AkK.A07()), C0RG.A0C, 0.0f, 1), c53292Zf, enumC53302Zg, EnumC53302Zg.CIRCULAR, migColorScheme, interfaceC78183kB, null, str, "ThreadListImage");
    }
}
