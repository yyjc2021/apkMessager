package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class P0G extends AbstractC878046y {
    public static final C50900Oge A00(C45U c45u) {
        C1Ae c1Ae = new C1Ae(c45u, new int[0]);
        C50900Oge c50900Oge = new C50900Oge();
        c50900Oge.A07 = c1Ae;
        c50900Oge.A08 = C273518x.A00(16424);
        c50900Oge.A0D = C273518x.A00(148433);
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        c50900Oge.A09 = C273318u.A03(interfaceC76673fl, 65726);
        c50900Oge.A0E = C273518x.A00(16421);
        c50900Oge.A0C = C273318u.A03(interfaceC76673fl, 131964);
        c50900Oge.A0A = AbstractC93734aB.A0d();
        C271918d c271918d = new C271918d(interfaceC76673fl, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) c271918d.get());
        c50900Oge.A06 = fbUserSessionA06;
        c50900Oge.A0G = new C54118Qpf(fbUserSessionA06, c50900Oge);
        c50900Oge.A03 = 44100;
        c50900Oge.A01 = 64000;
        c50900Oge.A0F = new C137926d9(false);
        c50900Oge.A0B = C18N.A0L();
        c50900Oge.A0L = C0RG.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c50900Oge;
    }
}
