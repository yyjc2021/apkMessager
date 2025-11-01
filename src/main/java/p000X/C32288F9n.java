package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.FriendInstallNotification;
import java.util.concurrent.ExecutorService;

/* renamed from: X.F9n, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32288F9n extends AbstractRunnableC187588s7 {
    public static final String __redex_internal_original_name = "AsyncNotificationClient$12";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ FriendInstallNotification A01;
    public final /* synthetic */ C52532Vl A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C32288F9n(FbUserSession fbUserSession, C0M4 c0m4, FriendInstallNotification friendInstallNotification, C52532Vl c52532Vl, ExecutorService executorService) {
        super(c0m4, "notifyNewFriendInstall", executorService);
        this.A02 = c52532Vl;
        this.A00 = fbUserSession;
        this.A01 = friendInstallNotification;
    }

    @Override // p000X.AbstractRunnableC187588s7
    public void A00() {
        ECG.A0f(this.A02).A05(this.A00, this.A01);
    }
}
