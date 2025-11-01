package p000X;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.media.attachment.Kaleidoscope;
import java.util.Map;

/* renamed from: X.Aw0 */
/* loaded from: classes6.dex */
public final class C23046Aw0 extends ViewGroup {
    public float A00;
    public int A01;
    public Map A02;

    public final void A00(View view, String str) {
        C24750yX.A0G(str, 1);
        Map map = this.A02;
        C18N.A1N(str, map, map.size());
        super.addView(view);
        view.setOutlineProvider(new C22796Aro(this, 3));
        view.setClipToOutline(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (getChildCount() != 0) {
            int childCount = getChildCount();
            if (childCount == 1) {
                View childAt = getChildAt(0);
                childAt.layout(getPaddingLeft(), getPaddingTop(), getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingTop() + childAt.getMeasuredHeight());
                return;
            }
            if (childCount == 2) {
                int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
                int paddingTop = getPaddingTop();
                int childCount2 = getChildCount();
                for (int i5 = 0; i5 < childCount2; i5++) {
                    View childAt2 = getChildAt(i5);
                    int paddingLeft = getPaddingLeft() + ((width - childAt2.getMeasuredWidth()) / 2);
                    childAt2.layout(paddingLeft, paddingTop, childAt2.getMeasuredWidth() + paddingLeft, childAt2.getMeasuredHeight() + paddingTop);
                    paddingTop += childAt2.getMeasuredHeight() + this.A01;
                }
                return;
            }
            if (childCount != 3) {
                int iMin = Math.min(getChildCount(), 4);
                for (int i6 = 0; i6 < iMin; i6++) {
                    View childAt3 = getChildAt(i6);
                    int paddingLeft2 = getPaddingLeft();
                    int measuredWidth = childAt3.getMeasuredWidth();
                    int i7 = this.A01;
                    int i8 = paddingLeft2 + ((i6 % 2) * (measuredWidth + i7));
                    int paddingTop2 = getPaddingTop() + ((i6 / 2) * (childAt3.getMeasuredHeight() + i7));
                    childAt3.layout(i8, paddingTop2, childAt3.getMeasuredWidth() + i8, childAt3.getMeasuredHeight() + paddingTop2);
                }
                return;
            }
            View childAt4 = getChildAt(0);
            childAt4.layout(getPaddingLeft(), getPaddingTop(), getPaddingLeft() + childAt4.getMeasuredWidth(), getPaddingTop() + childAt4.getMeasuredHeight());
            int paddingTop3 = getPaddingTop() + childAt4.getMeasuredHeight();
            int i9 = this.A01;
            int i10 = paddingTop3 + i9;
            int childCount3 = getChildCount();
            for (int i11 = 1; i11 < childCount3; i11++) {
                View childAt5 = getChildAt(i11);
                int paddingLeft3 = getPaddingLeft() + ((i11 - 1) * (childAt5.getMeasuredWidth() + i9));
                childAt5.layout(paddingLeft3, i10, childAt5.getMeasuredWidth() + paddingLeft3, childAt5.getMeasuredHeight() + i10);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int iResolveSize;
        int paddingTop;
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        int size2 = (View.MeasureSpec.getSize(i2) - getPaddingTop()) - getPaddingBottom();
        if (getChildCount() == 0) {
            iResolveSize = View.resolveSize(getPaddingLeft() + getPaddingRight(), i);
            paddingTop = getPaddingTop();
        } else {
            int childCount = getChildCount();
            if (childCount == 1) {
                getChildAt(0).measure(View.MeasureSpec.makeMeasureSpec(size, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(size2, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
            } else if (childCount == 2) {
                int iMin = Math.min(size, (size2 - this.A01) / 2);
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                int childCount2 = getChildCount();
                for (int i3 = 0; i3 < childCount2; i3++) {
                    getChildAt(i3).measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
            } else if (childCount != 3) {
                int i4 = this.A01;
                int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec((size - i4) / 2, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                int iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec((size2 - i4) / 2, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                int iMin2 = Math.min(getChildCount(), 4);
                for (int i5 = 0; i5 < iMin2; i5++) {
                    getChildAt(i5).measure(iMakeMeasureSpec3, iMakeMeasureSpec4);
                }
            } else {
                float f = size2;
                int i6 = this.A01;
                int i7 = i6 / 2;
                getChildAt(0).measure(View.MeasureSpec.makeMeasureSpec(size, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(((int) (0.6f * f)) - i7, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
                int iMakeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec((size - i6) / 2, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                int iMakeMeasureSpec6 = View.MeasureSpec.makeMeasureSpec(((int) (f * 0.4f)) - i7, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                int childCount3 = getChildCount();
                for (int i8 = 1; i8 < childCount3; i8++) {
                    getChildAt(i8).measure(iMakeMeasureSpec5, iMakeMeasureSpec6);
                }
            }
            iResolveSize = View.resolveSize(size + getPaddingLeft() + getPaddingRight(), i);
            paddingTop = size2 + getPaddingTop();
        }
        setMeasuredDimension(iResolveSize, View.resolveSize(paddingTop + getPaddingBottom(), i2));
    }
}
