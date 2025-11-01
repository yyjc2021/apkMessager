package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.TuR, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59636TuR implements Runnable {
    public static final String __redex_internal_original_name = "AppwideAnimationTracker$enable$1";
    public final /* synthetic */ C58353TBf A00;
    public final /* synthetic */ FbUserSession A01;

    public RunnableC59636TuR(C58353TBf c58353TBf, FbUserSession fbUserSession) {
        this.A00 = c58353TBf;
        this.A01 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C58353TBf c58353TBf = this.A00;
        if (c58353TBf.A01) {
            return;
        }
        c58353TBf.A01 = true;
    }
}
