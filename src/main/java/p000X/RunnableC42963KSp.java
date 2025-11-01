package p000X;

import android.animation.ValueAnimator;
import com.facebook.smartcapture.components.DottedAlignmentView;

/* renamed from: X.KSp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC42963KSp implements Runnable {
    public static final String __redex_internal_original_name = "DottedAlignmentView$startAnimation$1";
    public final /* synthetic */ DottedAlignmentView A00;

    public RunnableC42963KSp(DottedAlignmentView dottedAlignmentView) {
        this.A00 = dottedAlignmentView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator valueAnimator = this.A00.A05;
        if (valueAnimator != null) {
            C0ID.A00(valueAnimator);
        }
    }
}
