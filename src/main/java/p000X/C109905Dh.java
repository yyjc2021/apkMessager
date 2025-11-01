package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.5Dh */
/* loaded from: classes4.dex */
public final class C109905Dh implements InterfaceC163607kj {
    @Override // p000X.InterfaceC163607kj
    public /* bridge */ /* synthetic */ C1GB AKk(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162297iV interfaceC162297iV, C5CH c5ch) {
        C109915Di c109915Di = (C109915Di) interfaceC162297iV;
        C24750yX.A0G(fbUserSession, 0);
        C18Q.A0W(c41681s6, c109915Di, c5ch);
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        anonymousClass273A00.A2R(c109915Di.A01 ? C28u.CENTER : C28u.FLEX_START);
        C4GG c4ggA0e = C18N.A0e(c109915Di.A00);
        while (c4ggA0e.hasNext()) {
            C152467Be c152467Be = (C152467Be) c4ggA0e.next();
            C5CH c5ch2 = c152467Be.A01;
            if (c5ch2 == null) {
                c5ch2 = c5ch;
            }
            C5CT c5ctA05 = C5CS.A05(c41681s6);
            c5ctA05.A2P(fbUserSession);
            c5ctA05.A2Q(c152467Be.A00);
            c5ctA05.A2R(c5ch2);
            float f = 1.0f;
            if (c152467Be.A02) {
                f = 0.0f;
            }
            c5ctA05.A0Z(f);
            anonymousClass273A00.A2O(c5ctA05);
        }
        C1GB c1gbA2N = anonymousClass273A00.A2N();
        C24750yX.A0C(c1gbA2N);
        return c1gbA2N;
    }

    @Override // p000X.InterfaceC163607kj
    public Class BH9() {
        return C109915Di.class;
    }
}
