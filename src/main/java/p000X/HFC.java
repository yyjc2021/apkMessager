package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.type.MessagingNotification;

/* loaded from: classes7.dex */
public final class HFC implements Runnable {
    public static final String __redex_internal_original_name = "BackgroundAccountNotificationEligibilityChecker$checkShouldShowBackgroundAccountNotificationWithRetries$2";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ GB9 A02;
    public final /* synthetic */ MessagingNotification A03;
    public final /* synthetic */ Runnable A04;
    public final /* synthetic */ String A05;

    public HFC(Context context, FbUserSession fbUserSession, GB9 gb9, MessagingNotification messagingNotification, Runnable runnable, String str) {
        this.A02 = gb9;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A05 = str;
        this.A03 = messagingNotification;
        this.A04 = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        GB9 gb9 = this.A02;
        FbUserSession fbUserSession = this.A01;
        gb9.A00(this.A00, fbUserSession, this.A03, this.A04, this.A05);
    }
}
