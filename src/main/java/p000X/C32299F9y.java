package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.MessengerAFSYouthShouldCancelSubscriptionNotification;
import java.util.concurrent.ExecutorService;

/* renamed from: X.F9y, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32299F9y extends AbstractRunnableC187588s7 {
    public static final String __redex_internal_original_name = "AsyncNotificationClient$23";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ MessengerAFSYouthShouldCancelSubscriptionNotification A01;
    public final /* synthetic */ C52532Vl A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C32299F9y(FbUserSession fbUserSession, C0M4 c0m4, MessengerAFSYouthShouldCancelSubscriptionNotification messengerAFSYouthShouldCancelSubscriptionNotification, C52532Vl c52532Vl, ExecutorService executorService) {
        super(c0m4, "notifyNewMessage", executorService);
        this.A02 = c52532Vl;
        this.A00 = fbUserSession;
        this.A01 = messengerAFSYouthShouldCancelSubscriptionNotification;
    }

    @Override // p000X.AbstractRunnableC187588s7
    public void A00() {
        ECJ.A13(this.A00, this.A01, ECG.A0f(this.A02));
    }
}
