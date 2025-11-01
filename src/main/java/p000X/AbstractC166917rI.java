package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.7rI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC166917rI {
    public static final void A00(C140626hx c140626hx, boolean z, boolean z2) {
        C272118f.A01(67762);
        C149256xQ c149256xQ = (C149256xQ) c140626hx.A07;
        InterfaceC22349AkA interfaceC22349AkA = c149256xQ.A0W;
        FbUserSession fbUserSessionAo4 = interfaceC22349AkA.Ao4();
        C24750yX.A0G(fbUserSessionAo4, 0);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324380963395089L)) {
            ThreadKey threadKeyBIw = c140626hx.BIw();
            MigColorScheme migColorSchemeAf6 = c149256xQ.Af6();
            boolean zA16 = threadKeyBIw.A16();
            c140626hx.A09(new C186628qL(new C167017ra(fbUserSessionAo4, threadKeyBIw, migColorSchemeAf6, (InterfaceC22033AeV) c149256xQ.A00().getValue(), new C167007rZ(), interfaceC22349AkA.Amx(), ((FbUserSessionImpl) fbUserSessionAo4).A02, z, zA16, z2), 24));
        }
    }
}
