package p000X;

import com.facebook.rsys.cowatch.gen.CowatchPlayerModel;

/* renamed from: X.KUw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43022KUw implements Runnable {
    public static final String __redex_internal_original_name = "MediaSyncPlaybackRsysPresenter$onResume$1";
    public final /* synthetic */ C38818IaX A00;
    public final /* synthetic */ CowatchPlayerModel A01;

    public RunnableC43022KUw(C38818IaX c38818IaX, CowatchPlayerModel cowatchPlayerModel) {
        this.A00 = c38818IaX;
        this.A01 = cowatchPlayerModel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C38818IaX c38818IaX = this.A00;
        CowatchPlayerModel cowatchPlayerModel = this.A01;
        C38818IaX.A05(c38818IaX, cowatchPlayerModel.mediaInfo, cowatchPlayerModel);
    }
}
