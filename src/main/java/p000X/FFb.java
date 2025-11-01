package p000X;

import android.view.View;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.widget.CustomLinearLayout;
import com.google.common.base.Preconditions;

/* loaded from: classes7.dex */
public final class FFb extends CustomLinearLayout {
    public int A00;
    public int A01;
    public FbDraweeView A02;
    public C5R1 A03;

    @Override // com.facebook.widget.CustomLinearLayout, android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.A02 != null) {
            int size = View.MeasureSpec.getSize(i);
            int i3 = this.A01;
            int i4 = this.A00;
            if (i3 != 0 && i4 != 0) {
                C5R1 c5r1 = this.A03;
                Preconditions.checkNotNull(c5r1);
                int iA02 = i3 > i4 ? c5r1.A02() : c5r1.A04();
                double d = iA02;
                int i5 = (int) (d * (i3 / i4));
                C5R1 c5r12 = this.A03;
                Preconditions.checkNotNull(c5r12);
                int iMin = Math.min(size, c5r12.A03());
                int suggestedMinimumWidth = getSuggestedMinimumWidth();
                if (i5 > iMin) {
                    iA02 = (int) (d * (iMin / i5));
                    i5 = iMin;
                } else if (i5 < suggestedMinimumWidth) {
                    iA02 = (int) (d * (suggestedMinimumWidth / i5));
                    i5 = suggestedMinimumWidth;
                }
                AbstractC36478HUu.A00(this.A02, i5, iA02);
            }
        }
        super.onMeasure(i, i2);
    }
}
