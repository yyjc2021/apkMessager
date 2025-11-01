package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.C0164x66ac6148;
import java.util.concurrent.ExecutorService;

/* renamed from: X.F9v, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32296F9v extends AbstractRunnableC187588s7 {
    public static final String __redex_internal_original_name = "AsyncNotificationClient$20";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C0164x66ac6148 A01;
    public final /* synthetic */ C52532Vl A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C32296F9v(FbUserSession fbUserSession, C0M4 c0m4, C0164x66ac6148 c0164x66ac6148, C52532Vl c52532Vl, ExecutorService executorService) {
        super(c0m4, "notifyNewMessage", executorService);
        this.A02 = c52532Vl;
        this.A00 = fbUserSession;
        this.A01 = c0164x66ac6148;
    }

    @Override // p000X.AbstractRunnableC187588s7
    public void A00() {
        ECJ.A13(this.A00, this.A01, ECG.A0f(this.A02));
    }
}
