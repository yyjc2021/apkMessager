package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.messaging.prefs.notifications.NotificationPrefsSyncService;

/* loaded from: classes9.dex */
public final class LWX extends L7C {
    public static final String __redex_internal_original_name = "GlobalNotificationPrefsSyncUtil$synchronizeAfterClientChange$1";
    public final /* synthetic */ C100874nQ A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LWX(C100874nQ c100874nQ) {
        super(C100874nQ.class, "synchronizeAfterClientChange");
        this.A00 = c100874nQ;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.A00.A00;
        Intent intentA0E = C18N.A0E(context, NotificationPrefsSyncService.class);
        intentA0E.setAction("NotificationsPrefsService.SYNC_GLOBAL_FROM_CLIENT");
        AbstractServiceC21140rA.A01(context, intentA0E, NotificationPrefsSyncService.class);
    }
}
