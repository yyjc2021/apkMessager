package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.4bg */
/* loaded from: classes4.dex */
public final class C94574bg {
    public final Context A00;
    public final C1Ae A01;

    public C94574bg(C1Ae c1Ae) {
        this.A01 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        C273318u.A03(interfaceC76673fl, 83084);
        C273318u.A03(interfaceC76673fl, 82985);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
        C273318u.A03(interfaceC76673fl, 81962);
    }

    public static final ThreadKey A00(FbUserSession fbUserSession, Long l, Long l2, boolean z, boolean z2) {
        if (l == null) {
            return null;
        }
        String str = ((FbUserSessionImpl) fbUserSession).A00;
        if (l2 != null && ((int) l2.longValue()) == 201) {
            return ThreadKey.A0K(l.longValue(), Long.parseLong(str));
        }
        long jLongValue = l.longValue();
        return z ? z2 ? ThreadKey.A01(jLongValue) : ThreadKey.A0A(jLongValue) : z2 ? ThreadKey.A02(jLongValue) : ThreadKey.A0N(jLongValue, Long.parseLong(str));
    }
}
