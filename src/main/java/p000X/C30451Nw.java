package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.1Nw */
/* loaded from: classes2.dex */
public final class C30451Nw {
    public static final boolean A00(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        if (C16320gt.A01(contextA00).A3v) {
            return !C18N.A1V(C1DO.A07, C1CO.A08(), 2342168734501722858L);
        }
        return false;
    }

    public static final boolean A01(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313609185336801L);
    }
}
