package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.ExecutorService;

/* renamed from: X.8kO */
/* loaded from: classes5.dex */
public final class C183538kO extends AbstractRunnableC187588s7 {
    public static final String __redex_internal_original_name = "AsyncNotificationClient$46";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C52532Vl A01;
    public final /* synthetic */ String A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C183538kO(FbUserSession fbUserSession, C0M4 c0m4, C52532Vl c52532Vl, String str, ExecutorService executorService) {
        super(c0m4, "clearFriendInstall", executorService);
        this.A01 = c52532Vl;
        this.A00 = fbUserSession;
        this.A02 = str;
    }
}
