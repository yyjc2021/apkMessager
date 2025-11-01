package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.ASz, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21601ASz implements Runnable {
    public static final String __redex_internal_original_name = "VideoPlaybackQPLMarkerLogger$logVideoStartRequested$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C52R A01;

    public RunnableC21601ASz(FbUserSession fbUserSession, C52R c52r) {
        this.A01 = c52r;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C52R c52r = this.A01;
        if (C273418w.A01(c52r.A0B) - c52r.A00 >= c52r.A05) {
            C52R.A03(c52r, (short) 2);
        }
    }
}
