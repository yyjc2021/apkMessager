package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes9.dex */
public final class OAB implements Runnable {
    public static final String __redex_internal_original_name = "BloksMigLoadingDialogManager$dismissLoadingProgress$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C47897Mq7 A01;

    @NeverInline
    public OAB(FbUserSession fbUserSession, C47897Mq7 c47897Mq7) {
        this.A01 = c47897Mq7;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C47897Mq7 c47897Mq7 = this.A01;
        C34820Gfu c34820Gfu = c47897Mq7.A00;
        if (c34820Gfu != null) {
            c34820Gfu.DDQ();
        }
        c47897Mq7.A00 = null;
    }
}
