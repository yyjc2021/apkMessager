package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Timer;

/* loaded from: classes9.dex */
public final class OC3 implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverMatchPlayerController$initializeRetryViewV2$1$run$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C48738NPt A01;

    public OC3(FbUserSession fbUserSession, C48738NPt c48738NPt) {
        this.A01 = c48738NPt;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C48738NPt c48738NPt = this.A01;
        Timer timer = c48738NPt.A0L;
        if (timer != null) {
            timer.cancel();
        }
        C48738NPt.A05(this.A00, c48738NPt);
        C48738NPt.A07(c48738NPt);
        C48738NPt.A08(c48738NPt);
        C48287Mye c48287Mye = c48738NPt.A07;
        if (c48287Mye != null) {
            c48287Mye.A00();
        }
    }
}
