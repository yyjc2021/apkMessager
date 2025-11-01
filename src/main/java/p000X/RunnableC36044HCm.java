package p000X;

import com.facebook.messaging.rtc.crossprofile.model.CrossProfileIncomingCallNotification;
import com.facebook.messaging.rtc.plugins.crossprofile.notificationhandler.CrossProfileCallNotificationHandlerImplementation;

/* renamed from: X.HCm, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36044HCm implements Runnable {
    public static final String __redex_internal_original_name = "CrossProfileCallNotificationHandlerImplementation$displayIncomingCallNotification$1";
    public final /* synthetic */ CrossProfileIncomingCallNotification A00;
    public final /* synthetic */ CrossProfileCallNotificationHandlerImplementation A01;

    public RunnableC36044HCm(CrossProfileIncomingCallNotification crossProfileIncomingCallNotification, CrossProfileCallNotificationHandlerImplementation crossProfileCallNotificationHandlerImplementation) {
        this.A01 = crossProfileCallNotificationHandlerImplementation;
        this.A00 = crossProfileIncomingCallNotification;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CrossProfileCallNotificationHandlerImplementation crossProfileCallNotificationHandlerImplementation = this.A01;
        String str = this.A00.A02;
        C34024G0r c34024G0r = (C34024G0r) C273418w.A0D(crossProfileCallNotificationHandlerImplementation.A03);
        C24750yX.A0G(str, 0);
        ECH.A0P(c34024G0r.A00).A09(str, 10240);
    }
}
