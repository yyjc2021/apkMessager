package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.concurrent.ExecutorService;

/* renamed from: X.66U */
/* loaded from: classes4.dex */
public final class C66U extends AbstractC44868L9h {
    public final int A00;

    public C66U(Context context, FbUserSession fbUserSession, C4JT c4jt, Long l, ExecutorService executorService) {
        C056302e c056302eA00 = new C056102c(context).A00();
        StringBuilder sb = new StringBuilder();
        sb.append("ohai_config_shared_preferences_key_");
        sb.append(C1CL.A00(fbUserSession));
        super(c056302eA00.A00(sb.toString()), c4jt, l, executorService);
        this.A00 = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36602557405993271L);
    }
}
