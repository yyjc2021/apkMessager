package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.plugins.mutexapp.threadsettingsrow.threadlevelcustomizingenabled.ThreadSettingsThreadLevelCustomizingEnabledNotificationsRow;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ce3, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26468Ce3 {
    public static ThreadSettingsThreadLevelCustomizingEnabledNotificationsRow A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, InterfaceC30127E9n interfaceC30127E9n, User user) {
        AbstractC22363AkO.A1U(context, fbUserSession, c0x0, interfaceC30127E9n);
        C24750yX.A0G(threadKey, 5);
        ThreadSettingsThreadLevelCustomizingEnabledNotificationsRow threadSettingsThreadLevelCustomizingEnabledNotificationsRow = new ThreadSettingsThreadLevelCustomizingEnabledNotificationsRow();
        threadSettingsThreadLevelCustomizingEnabledNotificationsRow.A00 = context;
        threadSettingsThreadLevelCustomizingEnabledNotificationsRow.A02 = fbUserSession;
        threadSettingsThreadLevelCustomizingEnabledNotificationsRow.A01 = c0x0;
        threadSettingsThreadLevelCustomizingEnabledNotificationsRow.A06 = interfaceC30127E9n;
        threadSettingsThreadLevelCustomizingEnabledNotificationsRow.A04 = threadKey;
        threadSettingsThreadLevelCustomizingEnabledNotificationsRow.A07 = user;
        threadSettingsThreadLevelCustomizingEnabledNotificationsRow.A05 = threadSummary;
        threadSettingsThreadLevelCustomizingEnabledNotificationsRow.A03 = C273318u.A00(83030);
        threadSettingsThreadLevelCustomizingEnabledNotificationsRow.A08 = AnonymousClass016.A00(C0RG.A01, C22415AlF.A00(threadSettingsThreadLevelCustomizingEnabledNotificationsRow, 36));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return threadSettingsThreadLevelCustomizingEnabledNotificationsRow;
    }
}
