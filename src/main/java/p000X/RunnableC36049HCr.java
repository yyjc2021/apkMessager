package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.HCr, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36049HCr implements Runnable {
    public static final String __redex_internal_original_name = "SearchCacheUpdater$ensureSearchCacheIndexed$ensureSearchCacheIndexedRunnable$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C32786Fbm A01;

    public RunnableC36049HCr(FbUserSession fbUserSession, C32786Fbm c32786Fbm) {
        this.A01 = c32786Fbm;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((GT2) C273418w.A0D(this.A01.A02)).A09(this.A00);
    }
}
