package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.TimerTask;

/* loaded from: classes9.dex */
public final class OLF extends TimerTask {
    public static final String __redex_internal_original_name = "QuicksilverMatchPlayerController$initializeRetryViewV2$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C48738NPt A01;

    public OLF(FbUserSession fbUserSession, C48738NPt c48738NPt) {
        this.A01 = c48738NPt;
        this.A00 = fbUserSession;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        C48738NPt c48738NPt = this.A01;
        C273418w.A07(c48738NPt.A05).A06(new OC3(this.A00, c48738NPt));
    }
}
