package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Tv1 */
/* loaded from: classes11.dex */
public final class RunnableC59671Tv1 implements Runnable {
    public static final String __redex_internal_original_name = "FailedUploadRetryTask$maybeExecuteNow$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C58889TeU A01;

    public RunnableC59671Tv1(FbUserSession fbUserSession, C58889TeU c58889TeU) {
        this.A01 = c58889TeU;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C58889TeU c58889TeU = this.A01;
        if (((AnonymousClass511) C273418w.A0D(c58889TeU.A02)).A00()) {
            FbUserSession fbUserSession = this.A00;
            if (c58889TeU.A00 != null) {
                c58889TeU.A00(fbUserSession, -1L);
                C273418w.A0E(c58889TeU.A03).execute(new RunnableC59603Tti(c58889TeU.A00));
            }
        }
    }
}
