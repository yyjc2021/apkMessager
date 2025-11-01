package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.8bt */
/* loaded from: classes5.dex */
public final class C179348bt implements InterfaceC22171Agz {
    @Override // p000X.InterfaceC22171Agz
    public C1GB ALE(C0X0 c0x0, FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC141096ir interfaceC141096ir, C181488gO c181488gO) {
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0J(1, fbUserSession, c181488gO, interfaceC187048r6, c0x0);
        MigColorScheme migColorSchemeA0m = AbstractC93734aB.A0m(interfaceC187048r6);
        String strA0P = c41681s6.A0P(2132024246);
        boolean z = c181488gO.A0a;
        C187638sG c187638sG = new C187638sG(1, fbUserSession, interfaceC187048r6, this, c181488gO, interfaceC141096ir);
        AYP ayp = AYP.A00;
        return new C25071Bq0(fbUserSession, C29V.A07, C29T.A05, c187638sG, migColorSchemeA0m, strA0P, ayp, z);
    }

    @Override // p000X.InterfaceC22171Agz
    public void BgH(FbUserSession fbUserSession, C181488gO c181488gO) {
    }

    @Override // p000X.InterfaceC22171Agz
    public boolean D8m(FbUserSession fbUserSession, C181488gO c181488gO) {
        return false;
    }
}
