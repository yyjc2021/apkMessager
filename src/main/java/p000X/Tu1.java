package p000X;

import com.facebook.video.subtitles.views.FbSubtitleView;

/* loaded from: classes11.dex */
public final class Tu1 implements Runnable {
    public static final String __redex_internal_original_name = "FbSubtitleView$hideDelayRunnable$1";
    public final /* synthetic */ FbSubtitleView A00;

    public Tu1(FbSubtitleView fbSubtitleView) {
        this.A00 = fbSubtitleView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A0G.set(false);
    }
}
