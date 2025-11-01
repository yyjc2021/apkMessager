package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.8Ri */
/* loaded from: classes5.dex */
public final class C177178Ri {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C1Ae A03;

    public C177178Ri(C1Ae c1Ae) {
        this.A03 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A02 = C273318u.A03(interfaceC76673fl, 67090);
        this.A01 = C273318u.A03(interfaceC76673fl, 68171);
        this.A00 = C273318u.A03(interfaceC76673fl, 67836);
    }

    public final boolean A00(FbUserSession fbUserSession) {
        long j;
        if (((C8BV) C273418w.A0D(this.A01)).A01(fbUserSession, C0RG.A0u)) {
            InterfaceC76673fl interfaceC76673fl = this.A03.A00.A00;
            C40531pn c40531pn = (C40531pn) ((C49W) C1C7.A03(interfaceC76673fl, fbUserSession, 65713));
            if (!((C125315v5) C273418w.A0D(this.A00)).A01(fbUserSession, c40531pn.A05)) {
                C0M4 c0m4 = this.A02.A00;
                if (((C177188Rj) c0m4.get()).A02(fbUserSession)) {
                    InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                    if (((C177188Rj) c0m4.get()).A01(fbUserSession)) {
                        j = 36312960645339333L;
                    } else if (c40531pn.A0Q) {
                        j = 36312960645404870L;
                    } else {
                        boolean zA1V = C18N.A1V(C1DO.A07, interfaceC90164IoA08, 36312960645273796L);
                        if (!C18N.A1X(C1CO.A08(), 36312960645535944L)) {
                            return zA1V;
                        }
                        C4GG c4ggA0e = C18N.A0e(((C4FH) C1C7.A03(interfaceC76673fl, fbUserSession, 65714)).AdI());
                        while (c4ggA0e.hasNext()) {
                            if (C8MF.A02(EnumC177128Rd.IG_MEDIA_PICKER, (C8MC) c4ggA0e.next())) {
                                return zA1V;
                            }
                        }
                    }
                    return C18N.A1X(interfaceC90164IoA08, j);
                }
            }
        }
        return false;
    }
}
