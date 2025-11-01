package p000X;

import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.KRt */
/* loaded from: classes8.dex */
public final class RunnableC42941KRt implements Runnable {
    public static final String __redex_internal_original_name = "CircularArtItemView$SetDownloadProgressRunnable";
    public final /* synthetic */ C39199Iix A00;

    public RunnableC42941KRt(C39199Iix c39199Iix) {
        this.A00 = c39199Iix;
    }

    @Override // java.lang.Runnable
    public void run() {
        C39199Iix c39199Iix = this.A00;
        CallerContext callerContext = C39199Iix.A08;
        c39199Iix.A05.setProgress(0.0d);
    }
}
