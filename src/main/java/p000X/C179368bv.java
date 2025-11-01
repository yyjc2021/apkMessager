package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.secure.secrettypes.SecretString;
import redex.C$StoreFenceHelper;

/* renamed from: X.8bv */
/* loaded from: classes5.dex */
public final class C179368bv implements InterfaceC22171Agz {
    @Override // p000X.InterfaceC22171Agz
    public C1GB ALE(C0X0 c0x0, FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC141096ir interfaceC141096ir, C181488gO c181488gO) {
        C18P.A1J(fbUserSession, interfaceC187048r6);
        C9K1 c9k1 = new C9K1();
        c9k1.A00 = fbUserSession;
        c9k1.A01 = interfaceC187048r6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9k1;
    }

    @Override // p000X.InterfaceC22171Agz
    public void BgH(FbUserSession fbUserSession, C181488gO c181488gO) {
    }

    @Override // p000X.InterfaceC22171Agz
    public boolean D8m(FbUserSession fbUserSession, C181488gO c181488gO) {
        String str;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(c181488gO, 1);
        C169447vx c169447vx = C169447vx.A03;
        boolean z = c181488gO.A0a;
        SecretString secretString = c181488gO.A0A;
        if (secretString == null || (str = secretString.A00) == null) {
            str = "";
        }
        boolean zA08 = c169447vx.A08(fbUserSession, str);
        if (z || !zA08) {
            return false;
        }
        return c169447vx.A09(fbUserSession, z, zA08, true);
    }
}
