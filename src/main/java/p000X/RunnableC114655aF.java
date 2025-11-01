package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.channel.MessengerNotificationChannelInitializer;
import org.json.JSONException;

/* renamed from: X.5aF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC114655aF implements Runnable {
    public static final String __redex_internal_original_name = "MessengerNotificationChannelInitializer$createInitializeChannelsRunnable$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ MessengerNotificationChannelInitializer A01;

    public RunnableC114655aF(FbUserSession fbUserSession, MessengerNotificationChannelInitializer messengerNotificationChannelInitializer) {
        this.A01 = messengerNotificationChannelInitializer;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException, NumberFormatException {
        final MessengerNotificationChannelInitializer messengerNotificationChannelInitializer = this.A01;
        if (messengerNotificationChannelInitializer.A00) {
            return;
        }
        C40341pU c40341pU = (C40341pU) C273418w.A0D(messengerNotificationChannelInitializer.A03);
        final FbUserSession fbUserSession = this.A00;
        C24750yX.A0G(fbUserSession, 0);
        C40341pU.A0A(fbUserSession, c40341pU);
        C273418w.A0G(c40341pU.A06);
        C114735aR.A00(null, fbUserSession, null, null, null, "channels_initialized", null);
        C273418w.A0E(messengerNotificationChannelInitializer.A07).execute(new Runnable() { // from class: X.5aS
            public static final String __redex_internal_original_name = "MessengerNotificationChannelInitializer$createNotificationsPermissionRequestRunnable$1";

            @Override // java.lang.Runnable
            public final void run() {
                MessengerNotificationChannelInitializer messengerNotificationChannelInitializer2 = messengerNotificationChannelInitializer;
                C0M4 c0m4 = messengerNotificationChannelInitializer2.A05.A00;
                if (((InterfaceC879447u) c0m4.get()).BAO() == C0RG.A01 && ((InterfaceC879447u) c0m4.get()).D8T() && AbstractC93754aD.A1X(messengerNotificationChannelInitializer2.A01)) {
                    ((InterfaceC879447u) c0m4.get()).CrR(null);
                }
            }
        });
        if (((C4BJ) C273418w.A0D(messengerNotificationChannelInitializer.A02)).BYw() && ((C40351pV) C273418w.A0D(messengerNotificationChannelInitializer.A04)).A03()) {
            ((C5V4) C273418w.A0D(messengerNotificationChannelInitializer.A06)).A00().CsW(fbUserSession);
        }
        messengerNotificationChannelInitializer.A00 = true;
    }
}
