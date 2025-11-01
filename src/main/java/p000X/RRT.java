package p000X;

import com.facebook.video.exoserviceclient.FbVpsController;

/* loaded from: classes10.dex */
public final class RRT implements Runnable {
    public static final String __redex_internal_original_name = "OnBackgroundCleanVideoCacheConditionalWorker$evictStaleCache$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C5RV A01;

    public RRT(C5RV c5rv, long j) {
        this.A01 = c5rv;
        this.A00 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FbVpsController fbVpsController = this.A01.A01;
        long j = this.A00;
        String str = FbVpsController.A01(fbVpsController).cache.cacheDirectory;
        C24750yX.A0B(str);
        C116295dR.A04.A00(j * 1000, str);
    }
}
