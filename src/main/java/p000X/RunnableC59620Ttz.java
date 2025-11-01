package p000X;

import android.widget.TextView;
import com.facebook.video.subtitles.views.FbSubtitleView;

/* renamed from: X.Ttz */
/* loaded from: classes11.dex */
public final class RunnableC59620Ttz implements Runnable {
    public static final String __redex_internal_original_name = "FbSubtitleView$3";
    public final /* synthetic */ FbSubtitleView A00;

    public RunnableC59620Ttz(FbSubtitleView fbSubtitleView) {
        this.A00 = fbSubtitleView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextView textView = this.A00.A0B;
        textView.setText((CharSequence) null);
        textView.setVisibility(0);
    }
}
