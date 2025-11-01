package p000X;

import com.facebook.video.subtitles.views.FbSubtitleView;

/* loaded from: classes11.dex */
public final class TvD implements Runnable {
    public static final String __redex_internal_original_name = "FbSubtitleView$onHandleSubtitle$1";
    public final /* synthetic */ TC6 A00;
    public final /* synthetic */ FbSubtitleView A01;

    public TvD(TC6 tc6, FbSubtitleView fbSubtitleView) {
        this.A01 = fbSubtitleView;
        this.A00 = tc6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FbSubtitleView fbSubtitleView = this.A01;
        fbSubtitleView.A00++;
        TC6 tc6 = this.A00;
        FbSubtitleView.A00(fbSubtitleView, tc6.A01);
        long j = tc6.A00;
        if (j != Long.MIN_VALUE) {
            ECF.A0M(fbSubtitleView.A0D).A08(fbSubtitleView.A0F, j);
        }
    }
}
