package p000X;

import android.view.View;
import com.facebook.messaging.montage.widget.reboundhorizontalscrollview.ReboundHorizontalScrollView;

/* renamed from: X.IZh */
/* loaded from: classes8.dex */
public final class C38785IZh extends AbstractC40274J7t {
    public int A00 = -1;
    public final /* synthetic */ JXD A01;

    public C38785IZh(JXD jxd) {
        this.A01 = jxd;
    }

    public static void A00(ReboundHorizontalScrollView reboundHorizontalScrollView, int i, int i2) {
        float fA00 = (float) JFK.A00(0.0d, 0.0d, 1.0d, 0.5d, 1.0d);
        float fA002 = (float) JFK.A00(0.0d, 0.0d, 1.0d, 0.9285714030265808d, 1.0d);
        for (int i3 = 0; i3 < reboundHorizontalScrollView.getChildCount(); i3++) {
            View childAt = reboundHorizontalScrollView.getChildAt(i3);
            if ((i3 < i || i3 > i2) && childAt.getAlpha() != fA00) {
                childAt.setAlpha(fA00);
                childAt.setScaleX(fA002);
                childAt.setScaleY(fA002);
            }
        }
    }
}
