package p000X;

import com.facebook.smartcapture.components.ContourView;
import com.facebook.smartcapture.components.DottedAlignmentView;

/* renamed from: X.KSo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC42962KSo implements Runnable {
    public static final String __redex_internal_original_name = "ContourView$updateDottedAlignmentView$1";
    public final /* synthetic */ ContourView A00;

    public RunnableC42962KSo(ContourView contourView) {
        this.A00 = contourView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DottedAlignmentView dottedAlignmentView = this.A00.A0C;
        dottedAlignmentView.post(new RunnableC42964KSq(dottedAlignmentView));
        dottedAlignmentView.setVisibility(8);
    }
}
