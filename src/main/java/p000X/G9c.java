package p000X;

import android.view.View;
import com.facebook.messaging.montage.viewer.reaction.MontageViewerReactionsOverlayView;

/* loaded from: classes7.dex */
public final class G9c {
    public final /* synthetic */ HQ4 A00;
    public final /* synthetic */ MontageViewerReactionsOverlayView A01;

    public G9c(HQ4 hq4, MontageViewerReactionsOverlayView montageViewerReactionsOverlayView) {
        this.A01 = montageViewerReactionsOverlayView;
        this.A00 = hq4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A00() {
        MontageViewerReactionsOverlayView montageViewerReactionsOverlayView = this.A01;
        C34011G0b c34011G0b = montageViewerReactionsOverlayView.A02;
        HQ4 hq4 = this.A00;
        hq4.reset();
        ((View) hq4).setVisibility(8);
        c34011G0b.A00.add(hq4);
        int childCount = montageViewerReactionsOverlayView.getChildCount();
        int i = 0;
        while (true) {
            if (i >= childCount) {
                montageViewerReactionsOverlayView.A03.A07(0.0d);
                break;
            } else if (montageViewerReactionsOverlayView.getChildAt(i).getVisibility() == 0) {
                break;
            } else {
                i++;
            }
        }
        HN8 hn8 = montageViewerReactionsOverlayView.A00;
        if (hn8 != null) {
            hn8.CO0();
        }
    }
}
