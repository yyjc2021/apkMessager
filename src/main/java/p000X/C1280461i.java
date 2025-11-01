package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.61i */
/* loaded from: classes4.dex */
public final class C1280461i {
    public static final boolean A00(FbUserSession fbUserSession, ThreadKey threadKey) {
        InterfaceC90164Io interfaceC90164IoA08;
        long j;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(threadKey, 1);
        if (threadKey.A1L()) {
            interfaceC90164IoA08 = C1CO.A08();
            j = 36319179758976092L;
        } else if (threadKey.A11()) {
            interfaceC90164IoA08 = C1CO.A08();
            j = 36319179759041629L;
        } else {
            if (!threadKey.A1N()) {
                return false;
            }
            interfaceC90164IoA08 = C1CO.A08();
            j = 36319179759107166L;
        }
        return ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(j);
    }
}
