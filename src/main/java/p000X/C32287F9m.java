package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.LoggedOutMessageNotification;
import java.util.concurrent.ExecutorService;

/* renamed from: X.F9m, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32287F9m extends AbstractRunnableC187588s7 {
    public static final String __redex_internal_original_name = "AsyncNotificationClient$11";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ LoggedOutMessageNotification A01;
    public final /* synthetic */ C52532Vl A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C32287F9m(FbUserSession fbUserSession, C0M4 c0m4, LoggedOutMessageNotification loggedOutMessageNotification, C52532Vl c52532Vl, ExecutorService executorService) {
        super(c0m4, "notifyLoggedOutMessage", executorService);
        this.A02 = c52532Vl;
        this.A00 = fbUserSession;
        this.A01 = loggedOutMessageNotification;
    }

    @Override // p000X.AbstractRunnableC187588s7
    public void A00() {
        ECG.A0f(this.A02).A06(this.A00, this.A01);
    }
}
