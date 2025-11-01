package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Set;

/* renamed from: X.HDn, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36071HDn implements Runnable {
    public static final String __redex_internal_original_name = "MontageAudienceHelper$executePendingWhitelistUpdates$removeViewerFuture$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ HPA A01;
    public final /* synthetic */ C34677GdV A02;

    public RunnableC36071HDn(FbUserSession fbUserSession, HPA hpa, C34677GdV c34677GdV) {
        this.A02 = c34677GdV;
        this.A00 = fbUserSession;
        this.A01 = hpa;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C34677GdV c34677GdV = this.A02;
        Set set = c34677GdV.A09;
        if (set.isEmpty()) {
            return;
        }
        C34677GdV.A00(this.A00, new GmF(this.A01, 3), EnumC32449FKr.A04, c34677GdV, set);
    }
}
