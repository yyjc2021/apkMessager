package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.media.attachment.Kaleidoscope;

/* loaded from: classes9.dex */
public final class LDV extends FrameLayout {
    public int A00;
    public ViewGroup A01;
    public C44939LDj A02;
    public boolean A03;

    public final C44939LDj A00() {
        C44939LDj c44939LDj = this.A02;
        if (c44939LDj != null) {
            return c44939LDj;
        }
        C24750yX.A0O("contentPager");
        throw C0RU.createAndThrow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        C44939LDj c44939LDjA00 = this.A02;
        if (c44939LDjA00 == null) {
            c44939LDjA00 = A00();
        }
        c44939LDjA00.layout(0, 0, getMeasuredWidth(), getMeasuredHeight());
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(getMeasuredWidth()), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(getMeasuredHeight()), Integer.MIN_VALUE);
        ViewGroup viewGroup = this.A01;
        if (viewGroup != null) {
            viewGroup.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            ViewGroup viewGroup2 = this.A01;
            if (viewGroup2 != null) {
                int i5 = this.A00;
                int measuredWidth = viewGroup2.getMeasuredWidth();
                ViewGroup viewGroup3 = this.A01;
                if (viewGroup3 != null) {
                    viewGroup2.layout(0, i5, measuredWidth, viewGroup3.getMeasuredHeight() + this.A00);
                    return;
                }
            }
        }
        C24750yX.A0O("headerContainer");
        throw C0RU.createAndThrow();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
        int size2 = View.MeasureSpec.getSize(i2);
        if (this.A03) {
            i3 = Integer.MIN_VALUE;
        }
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2, i3);
        C44939LDj c44939LDjA00 = this.A02;
        if (c44939LDjA00 == null) {
            c44939LDjA00 = A00();
        }
        c44939LDjA00.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        C44939LDj c44939LDjA002 = this.A02;
        if (c44939LDjA002 == null) {
            c44939LDjA002 = A00();
        }
        int measuredWidth = c44939LDjA002.getMeasuredWidth();
        C44939LDj c44939LDjA003 = this.A02;
        if (c44939LDjA003 == null) {
            c44939LDjA003 = A00();
        }
        setMeasuredDimension(measuredWidth, c44939LDjA003.getMeasuredHeight());
    }
}
