package p000X;

import com.facebook.video.exoserviceclient.FbVpsController;

/* renamed from: X.RNe, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54786RNe implements Runnable {
    public static final String __redex_internal_original_name = "FbVpsController$delayedInitCache$runnable$1";
    public final /* synthetic */ FbVpsController A00;

    public RunnableC54786RNe(FbVpsController fbVpsController) {
        this.A00 = fbVpsController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C115635cD c115635cD = this.A00.A0Y;
        if (c115635cD != null) {
            C0T6.A01("HeroManager.maybeInitCacheForStartup", 912541464);
            try {
                AbstractC116665e2.A02("maybeInitCacheForStartup due to app idle", C18N.A1Z());
                c115635cD.A06.A06();
                C0T6.A00(-946717291);
            } catch (Throwable th) {
                C0T6.A00(-1364677004);
                throw th;
            }
        }
    }
}
