package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.plugins.mutexapp.threadsettingsrow.base.ThreadSettingsNotificationsRow;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class Ce1 {
    public static ThreadSettingsNotificationsRow A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, InterfaceC30127E9n interfaceC30127E9n, User user) {
        AbstractC22363AkO.A1U(context, fbUserSession, c0x0, interfaceC30127E9n);
        C24750yX.A0G(threadKey, 5);
        ThreadSettingsNotificationsRow threadSettingsNotificationsRow = new ThreadSettingsNotificationsRow();
        threadSettingsNotificationsRow.A00 = context;
        threadSettingsNotificationsRow.A02 = fbUserSession;
        threadSettingsNotificationsRow.A01 = c0x0;
        threadSettingsNotificationsRow.A06 = interfaceC30127E9n;
        threadSettingsNotificationsRow.A04 = threadKey;
        threadSettingsNotificationsRow.A07 = user;
        threadSettingsNotificationsRow.A05 = threadSummary;
        threadSettingsNotificationsRow.A03 = C273318u.A00(83030);
        threadSettingsNotificationsRow.A08 = AnonymousClass016.A00(C0RG.A01, C22415AlF.A00(threadSettingsNotificationsRow, 34));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return threadSettingsNotificationsRow;
    }
}
