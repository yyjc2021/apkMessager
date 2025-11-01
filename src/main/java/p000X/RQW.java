package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes10.dex */
public final class RQW implements Runnable {
    public static final String __redex_internal_original_name = "LiveStatusPoller$pollLiveVideoBroadcastStatusViaLiveQuery$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C54036Qmh A01;

    public RQW(FbUserSession fbUserSession, C54036Qmh c54036Qmh) {
        this.A01 = c54036Qmh;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C54036Qmh.A02(this.A00, this.A01);
    }
}
