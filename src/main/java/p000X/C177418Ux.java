package p000X;

import android.content.Context;
import android.graphics.Color;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.8Ux, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C177418Ux extends C1H4 {
    public final C0X0 A00;
    public final FbUserSession A01;
    public final C181488gO A02;
    public final C29X A03;
    public final InterfaceC187048r6 A04;

    public C177418Ux(C0X0 c0x0, FbUserSession fbUserSession, C29X c29x, InterfaceC187048r6 interfaceC187048r6, C181488gO c181488gO) {
        this.A04 = interfaceC187048r6;
        this.A02 = c181488gO;
        this.A01 = fbUserSession;
        this.A00 = c0x0;
        this.A03 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C135306Wa c135306Wa = (C135306Wa) AbstractC272018e.A05(68314);
        AbstractC272018e.A05(68344);
        Context contextA00 = AbstractC480329m.A00(c479229a);
        FbUserSession fbUserSession = this.A01;
        C8V5 c8v5 = new C8V5(fbUserSession, contextA00);
        C181488gO c181488gO = this.A02;
        float fAlpha = ((c181488gO.A02 != null || c181488gO.A03()) && c8v5.A00()) ? Color.alpha(c135306Wa.A02(this.A04).AbG()) / 255.0f : 1.0f;
        String strA08 = AbstractC480029j.A08(c479229a, 2132022833);
        EnumC34141dR enumC34141dR = EnumC34141dR.A3C;
        C2JK c2jk = C2JK.SIZE_36;
        MigColorScheme migColorSchemeA02 = c135306Wa.A02(this.A04);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = AbstractC120875mq.A00(new C29X(null, new C61692qy(C0RG.A0N, AbstractC480029j.A08(c479229a, 2132022833), 0)), fAlpha);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(12.0d);
        Integer num = C0RG.A1G;
        return new C83C(C8V6.A00, fbUserSession, enumC34141dR, c2jk, new C29X(new C29X(new C29X(c29xA00, new C80U(num, jDoubleToRawLongBits)), new C61682qx(C0RG.A08, 0, Double.doubleToRawLongBits(6.0d))), new C61692qy(num, new C186728qW(2, this, c479229a, c8v5), 2)).A00(this.A03), migColorSchemeA02, strA08);
    }
}
