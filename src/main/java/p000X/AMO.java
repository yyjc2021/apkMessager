package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* loaded from: classes5.dex */
public final class AMO implements InterfaceC22149AgZ {
    public ThreadKey A00;
    public MigColorScheme A01;
    public InterfaceC90084Ig A02;

    @Override // p000X.InterfaceC22149AgZ
    public C1GB AfM(FbUserSession fbUserSession, C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C24750yX.A0G(fbUserSession, 0);
        C18O.A1M(c44101wk, 1, interfaceC21908AcS);
        String strA0P = c44101wk.A0P(2132018522);
        EnumC34141dR enumC34141dR = EnumC34141dR.A0x;
        C2JK c2jk = C2JK.SIZE_36;
        MigColorScheme migColorScheme = this.A01;
        A7l a7l = new A7l(this, interfaceC21908AcS, 9);
        C29Y c29y = C29X.A02;
        return new C83C(a7l, fbUserSession, enumC34141dR, c2jk, C61692qy.A01(AbstractC165637oT.A0U(AbstractC93754aD.A0S(C0RG.A0C, 0.0f, 1), c44101wk.A0P(2132018522), 0), C0RG.A01, "android.widget.Button", 0), migColorScheme, strA0P);
    }

    @Override // p000X.InterfaceC22149AgZ
    public boolean BVM(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
        InterfaceC164647mX interfaceC164647mXA0f = AbstractC165617oR.A0f(interfaceC21908AcS, 1);
        return C6EI.A0A(interfaceC164647mXA0f) && C6EI.A03(interfaceC164647mXA0f) != null && C6EI.A02(interfaceC164647mXA0f) == EnumC198319Ym.SUBSCRIPTION;
    }
}
