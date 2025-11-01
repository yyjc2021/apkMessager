package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.87X, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C87X {
    public static final void A00(C140626hx c140626hx) {
        C149256xQ c149256xQ = (C149256xQ) c140626hx.A07;
        InterfaceC22349AkA interfaceC22349AkA = c149256xQ.A0W;
        FbUserSession fbUserSessionAo4 = interfaceC22349AkA.Ao4();
        MigColorScheme migColorSchemeAf6 = c149256xQ.Af6();
        ThreadKey threadKeyBIw = interfaceC22349AkA.BIw();
        C186578qG c186578qG = new C186578qG(c140626hx, 37);
        C24750yX.A0G(fbUserSessionAo4, 1);
        C24750yX.A0G(migColorSchemeAf6, 2);
        C24750yX.A0G(threadKeyBIw, 3);
        c140626hx.A0C(new C22419AlJ(44, threadKeyBIw, c186578qG, migColorSchemeAf6, fbUserSessionAo4, c140626hx));
        c140626hx.A0B(new C187238rR(c140626hx, 31));
    }
}
