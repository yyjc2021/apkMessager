package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.type.MessageRequestNotification;
import java.util.concurrent.ExecutorService;

/* loaded from: classes7.dex */
public final class FA4 extends AbstractRunnableC187588s7 {
    public static final String __redex_internal_original_name = "AsyncNotificationClient$29";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ MessageRequestNotification A01;
    public final /* synthetic */ C52532Vl A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FA4(FbUserSession fbUserSession, C0M4 c0m4, MessageRequestNotification messageRequestNotification, C52532Vl c52532Vl, ExecutorService executorService) {
        super(c0m4, "notifyMessageRequestNotification", executorService);
        this.A02 = c52532Vl;
        this.A00 = fbUserSession;
        this.A01 = messageRequestNotification;
    }

    @Override // p000X.AbstractRunnableC187588s7
    public void A00() {
        ECG.A0f(this.A02).A08(this.A00, this.A01);
    }
}
