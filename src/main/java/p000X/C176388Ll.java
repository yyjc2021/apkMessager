package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.8Ll */
/* loaded from: classes5.dex */
public final class C176388Ll {
    public final C273418w A00;
    public final C1Ae A01;

    public C176388Ll(C1Ae c1Ae) {
        this.A01 = c1Ae;
        this.A00 = C273318u.A03(c1Ae.A00.A00, 65552);
    }

    public void A00() {
        FbUserSession fbUserSession = C19p.A07;
        if (((C40531pn) ((C49W) AbstractC29061Hl.A05(this.A01.A00.A00, C1BN.A06((InterfaceC90234Iy) this.A00.A00.get()), 65713))).A00 == 4) {
            C78343kV.A03.A08("AudioFocusDeniedOrLostCallback", "Lost or denied audio focus", C18N.A1Z());
        }
    }
}
