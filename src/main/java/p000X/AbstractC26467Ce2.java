package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.plugins.mutexapp.threadsettingsrow.threadlevelcustomizingdisabled.ThreadSettingsThreadLevelCustomizingDisabledNotificationsRow;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ce2, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26467Ce2 {
    public static ThreadSettingsThreadLevelCustomizingDisabledNotificationsRow A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, InterfaceC30127E9n interfaceC30127E9n, User user) {
        AbstractC22363AkO.A1U(context, fbUserSession, c0x0, interfaceC30127E9n);
        C24750yX.A0G(threadKey, 5);
        ThreadSettingsThreadLevelCustomizingDisabledNotificationsRow threadSettingsThreadLevelCustomizingDisabledNotificationsRow = new ThreadSettingsThreadLevelCustomizingDisabledNotificationsRow();
        threadSettingsThreadLevelCustomizingDisabledNotificationsRow.A00 = context;
        threadSettingsThreadLevelCustomizingDisabledNotificationsRow.A02 = fbUserSession;
        threadSettingsThreadLevelCustomizingDisabledNotificationsRow.A01 = c0x0;
        threadSettingsThreadLevelCustomizingDisabledNotificationsRow.A06 = interfaceC30127E9n;
        threadSettingsThreadLevelCustomizingDisabledNotificationsRow.A04 = threadKey;
        threadSettingsThreadLevelCustomizingDisabledNotificationsRow.A07 = user;
        threadSettingsThreadLevelCustomizingDisabledNotificationsRow.A05 = threadSummary;
        threadSettingsThreadLevelCustomizingDisabledNotificationsRow.A03 = C273318u.A00(83030);
        threadSettingsThreadLevelCustomizingDisabledNotificationsRow.A08 = AnonymousClass016.A00(C0RG.A01, C22415AlF.A00(threadSettingsThreadLevelCustomizingDisabledNotificationsRow, 35));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return threadSettingsThreadLevelCustomizingDisabledNotificationsRow;
    }
}
