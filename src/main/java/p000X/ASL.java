package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.userstateupdate.UserStateUpdateImplementation;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class ASL implements Runnable {
    public static final String __redex_internal_original_name = "UserStateUpdateImplementation$handleUserStateUpdate$2";
    public final /* synthetic */ UserStateUpdateImplementation A00;
    public final /* synthetic */ C8MC A01;

    public ASL(UserStateUpdateImplementation userStateUpdateImplementation, C8MC c8mc) {
        this.A00 = userStateUpdateImplementation;
        this.A01 = c8mc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        UserStateUpdateImplementation userStateUpdateImplementation = this.A00;
        String str = this.A01.A03.A03;
        C24750yX.A0C(str);
        Context context = userStateUpdateImplementation.A01;
        FbUserSession fbUserSession = userStateUpdateImplementation.A02;
        C205259oZ c205259oZ = (C205259oZ) C1Y5.A00("com_facebook_messaging_rtc_incall_plugins_interfaces_notification_content_NotificationContentPluginInterfaceSpec", "All", new Object[]{context, fbUserSession});
        C199519bq c199519bq = new C199519bq();
        c199519bq.A00 = c205259oZ;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C273418w.A0G(userStateUpdateImplementation.A0B);
        C8MC c8mcA0p = AbstractC165637oT.A0p(userStateUpdateImplementation.A07, str);
        if (c8mcA0p != null) {
            String strA00 = C8MF.A00(c8mcA0p);
            C273418w.A0G(userStateUpdateImplementation.A09);
            C1BN.A0A();
            if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36318488268191637L)) {
                AbstractC165617oR.A0L(userStateUpdateImplementation.A05).A00(context, fbUserSession, C18N.A0a(str)).A01(new C21191ABv(c199519bq, userStateUpdateImplementation, str, strA00));
            } else {
                UserStateUpdateImplementation.A00(c199519bq, userStateUpdateImplementation, str, strA00);
            }
        }
    }
}
