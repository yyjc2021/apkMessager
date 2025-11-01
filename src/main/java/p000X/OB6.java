package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbpay.platforms.messenger.config.FBPayMessengerConfig;

/* loaded from: classes9.dex */
public final class OB6 implements Runnable {
    public static final String __redex_internal_original_name = "FBPayMessengerConfig$initFromAppJob$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ FBPayMessengerConfig A01;

    public OB6(FbUserSession fbUserSession, FBPayMessengerConfig fBPayMessengerConfig) {
        this.A01 = fBPayMessengerConfig;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FBPayMessengerConfig.A00(this.A00, this.A01);
    }
}
