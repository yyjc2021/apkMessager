package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.prefs.notifications.NotificationPrefsSyncService;
import com.facebook.prefs.shared.FbSharedPreferences;

/* loaded from: classes9.dex */
public final class LWa extends L7C {
    public static final String __redex_internal_original_name = "GlobalNotificationPrefsSyncUtil$synchronizeAfterServerChange$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C100874nQ A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LWa(FbUserSession fbUserSession, C100874nQ c100874nQ) {
        super(C100874nQ.class, "synchronizeAfterServerChange");
        this.A01 = c100874nQ;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public void run() {
        C100874nQ c100874nQ = this.A01;
        FbSharedPreferences fbSharedPreferences = c100874nQ.A01;
        if (C2MM.A00(fbSharedPreferences.AxM(C1DM.A3I, 0L)).A00() != C2MM.A00(fbSharedPreferences.AxM(C1DM.A4a, 0L)).A00()) {
            Context context = c100874nQ.A00;
            Intent intentA0E = C18N.A0E(context, NotificationPrefsSyncService.class);
            intentA0E.setAction("NotificationsPrefsService.SYNC_GLOBAL_FROM_SERVER");
            AbstractServiceC21140rA.A01(context, intentA0E, NotificationPrefsSyncService.class);
        }
    }
}
