package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.composer.aibot.event.LaunchEditWithAiEvent;

/* loaded from: classes5.dex */
public abstract class A0A {
    public static String A00;
    public static final C273418w A01 = C273318u.A00(69308);

    /* JADX WARN: Removed duplicated region for block: B:30:0x007c A[PHI: r3
      0x007c: PHI (r3v1 boolean) = (r3v0 boolean), (r3v3 boolean), (r3v3 boolean) binds: [B:11:0x002f, B:13:0x0032, B:15:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(FbUserSession fbUserSession, BSV bsv, ThreadKey threadKey, InterfaceC164227ln interfaceC164227ln, LaunchEditWithAiEvent launchEditWithAiEvent, C137236bs c137236bs) {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (threadKey.A13()) {
            if (((C34781ei) C272118f.A01(67762)).A1T(C18O.A0g(threadKey))) {
                z = true;
                z2 = true;
                if (C18N.A1X(C1CO.A03(), 72341001750124835L)) {
                    z3 = false;
                }
            } else {
                z = false;
            }
            z2 = false;
            if (z || !C18N.A1X(C1CO.A03(), 72341001750649126L)) {
            }
        }
        CKZ ckz = launchEditWithAiEvent.A00;
        if ((ckz == CKZ.A08 || ckz == CKZ.A09 || ckz == CKZ.A0B) && (z2 || z3)) {
            if (interfaceC164227ln != null) {
                interfaceC164227ln.BdJ(c137236bs.A00, fbUserSession, bsv, threadKey, ckz, A00, new C29959E3a(c137236bs, 48));
            }
        } else if (interfaceC164227ln != null) {
            interfaceC164227ln.Bd5(c137236bs.A00, fbUserSession, bsv, threadKey, ckz, null, A00, new C29959E3a(c137236bs, 49), true);
        }
    }
}
