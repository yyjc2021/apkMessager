package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.advancedcrypto.plugins.threadsettingsrow.messageexpiration.ThreadSettingsMessageExpirationRow;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fld, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33201Fld {
    public static ThreadSettingsMessageExpirationRow A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, InterfaceC30127E9n interfaceC30127E9n, MigColorScheme migColorScheme) {
        C24750yX.A0G(context, 1);
        AbstractC22363AkO.A0u(2, interfaceC30127E9n, fbUserSession, threadKey, migColorScheme);
        ThreadSettingsMessageExpirationRow threadSettingsMessageExpirationRow = new ThreadSettingsMessageExpirationRow();
        threadSettingsMessageExpirationRow.A00 = context;
        threadSettingsMessageExpirationRow.A05 = interfaceC30127E9n;
        threadSettingsMessageExpirationRow.A04 = threadSummary;
        threadSettingsMessageExpirationRow.A01 = fbUserSession;
        threadSettingsMessageExpirationRow.A03 = threadKey;
        threadSettingsMessageExpirationRow.A06 = migColorScheme;
        threadSettingsMessageExpirationRow.A02 = C273318u.A00(82123);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return threadSettingsMessageExpirationRow;
    }
}
