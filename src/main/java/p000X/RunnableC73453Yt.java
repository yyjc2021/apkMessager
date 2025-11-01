package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.3Yt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class RunnableC73453Yt implements Runnable {
    public static final String __redex_internal_original_name = "MPLTailFetchTracker$endInteractionOnUiThread$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C1OI A01;
    public final /* synthetic */ short A02;

    public RunnableC73453Yt(FbUserSession fbUserSession, C1OI c1oi, short s) {
        this.A01 = c1oi;
        this.A00 = fbUserSession;
        this.A02 = s;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1OI c1oi = this.A01;
        c1oi.A0Y(this.A02, C273418w.A01(c1oi.A03));
    }
}
