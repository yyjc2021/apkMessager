package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes9.dex */
public final class OLG extends TimerTask {
    public static final String __redex_internal_original_name = "QuicksilverMatchPlayerController$joinQueue$2$1$onSuccess$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C48738NPt A01;

    public OLG(FbUserSession fbUserSession, C48738NPt c48738NPt) {
        this.A01 = c48738NPt;
        this.A00 = fbUserSession;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        C48738NPt c48738NPt = this.A01;
        FbUserSession fbUserSession = this.A00;
        if (c48738NPt.A0J != null) {
            C273418w.A07(c48738NPt.A05).A06(new OC7(fbUserSession, c48738NPt));
            return;
        }
        Timer timer = c48738NPt.A0L;
        if (timer != null) {
            timer.cancel();
        }
    }
}
