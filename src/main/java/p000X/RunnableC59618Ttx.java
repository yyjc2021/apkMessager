package p000X;

import com.facebook.video.subtitles.views.FbSubtitleView;

/* renamed from: X.Ttx */
/* loaded from: classes11.dex */
public final class RunnableC59618Ttx implements Runnable {
    public static final String __redex_internal_original_name = "FbSubtitleView$1";
    public final /* synthetic */ FbSubtitleView A00;

    public RunnableC59618Ttx(FbSubtitleView fbSubtitleView) {
        this.A00 = fbSubtitleView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FbSubtitleView fbSubtitleView = this.A00;
        int i = fbSubtitleView.A00 - 1;
        fbSubtitleView.A00 = i;
        if (i <= 0) {
            FbSubtitleView.A00(fbSubtitleView, null);
        }
    }
}
