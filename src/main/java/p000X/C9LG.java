package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9LG */
/* loaded from: classes5.dex */
public final class C9LG extends C1H4 {
    public C0X0 A00;
    public FbUserSession A01;
    public C29X A02;
    public InterfaceC187048r6 A03;
    public C181488gO A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C135306Wa c135306Wa = (C135306Wa) AbstractC272018e.A05(68314);
        String strA08 = AbstractC480029j.A08(c479229a, 2132031648);
        FbUserSession fbUserSession = this.A01;
        EnumC34141dR enumC34141dR = EnumC34141dR.A0n;
        C2JK c2jk = C2JK.SIZE_36;
        MigColorScheme migColorSchemeA02 = c135306Wa.A02(this.A03);
        C29Y c29y = C29X.A02;
        return new C83C(C8V6.A00, fbUserSession, enumC34141dR, c2jk, AbstractC165637oT.A0T(AbstractC165637oT.A0U(null, AbstractC480029j.A08(c479229a, 2132031648), 0), C0RG.A1G, new C22383Akj(31, c479229a, this)).A00(this.A02), migColorSchemeA02, strA08);
    }
}
