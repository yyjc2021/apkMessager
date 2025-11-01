package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.ExecutorService;

/* renamed from: X.F9i, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32283F9i extends AbstractRunnableC187588s7 {
    public static final String __redex_internal_original_name = "AsyncNotificationClient$33";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C52532Vl A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C32283F9i(FbUserSession fbUserSession, C0M4 c0m4, C52532Vl c52532Vl, ExecutorService executorService) {
        super(c0m4, "notifyFailedToSetProfilePicture", executorService);
        this.A01 = c52532Vl;
        this.A00 = fbUserSession;
    }

    @Override // p000X.AbstractRunnableC187588s7
    public void A00() {
        ECG.A0f(this.A01).A03(this.A00);
    }
}
