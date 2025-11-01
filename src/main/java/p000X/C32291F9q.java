package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.C0165x73e6f26b;
import java.util.concurrent.ExecutorService;

/* renamed from: X.F9q, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32291F9q extends AbstractRunnableC187588s7 {
    public static final String __redex_internal_original_name = "AsyncNotificationClient$15";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C0165x73e6f26b A01;
    public final /* synthetic */ C52532Vl A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C32291F9q(FbUserSession fbUserSession, C0M4 c0m4, C0165x73e6f26b c0165x73e6f26b, C52532Vl c52532Vl, ExecutorService executorService) {
        super(c0m4, "notifyNewMessage", executorService);
        this.A02 = c52532Vl;
        this.A00 = fbUserSession;
        this.A01 = c0165x73e6f26b;
    }

    @Override // p000X.AbstractRunnableC187588s7
    public void A00() {
        ECJ.A13(this.A00, this.A01, ECG.A0f(this.A02));
    }
}
