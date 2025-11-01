package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Set;

/* renamed from: X.HDl, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36069HDl implements Runnable {
    public static final String __redex_internal_original_name = "MontageAudienceHelper$executePendingBlacklistUpdates$unblockViewerFuture$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ HPA A01;
    public final /* synthetic */ C34677GdV A02;

    public RunnableC36069HDl(FbUserSession fbUserSession, HPA hpa, C34677GdV c34677GdV) {
        this.A02 = c34677GdV;
        this.A00 = fbUserSession;
        this.A01 = hpa;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C34677GdV c34677GdV = this.A02;
        Set set = c34677GdV.A07;
        if (set.isEmpty()) {
            return;
        }
        C34677GdV.A00(this.A00, new GmF(this.A01, 1), EnumC32449FKr.A05, c34677GdV, set);
    }
}
