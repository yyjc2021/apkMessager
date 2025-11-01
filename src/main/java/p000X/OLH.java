package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.TimerTask;

/* loaded from: classes9.dex */
public final class OLH extends TimerTask {
    public static final String __redex_internal_original_name = "QuicksilverMatchPlayerController$intializeMatchFoundViewV2$3";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C46977MYw A01;
    public final /* synthetic */ C48738NPt A02;

    public OLH(FbUserSession fbUserSession, C46977MYw c46977MYw, C48738NPt c48738NPt) {
        this.A02 = c48738NPt;
        this.A00 = fbUserSession;
        this.A01 = c46977MYw;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        C48738NPt c48738NPt = this.A02;
        C273418w.A07(c48738NPt.A05).A06(new OE4(this.A00, this.A01, c48738NPt));
    }
}
