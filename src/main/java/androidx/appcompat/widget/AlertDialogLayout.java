package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.orca.R;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;

/* loaded from: classes8.dex */
public class AlertDialogLayout extends LinearLayoutCompat {
    public AlertDialogLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static int A00(View view) {
        int minimumHeight = view.getMinimumHeight();
        if (minimumHeight <= 0) {
            minimumHeight = 0;
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (viewGroup.getChildCount() == 1) {
                    return A00(viewGroup.getChildAt(0));
                }
            }
        }
        return minimumHeight;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006e  */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int paddingLeft = getPaddingLeft();
        int i7 = i3 - i;
        int paddingRight = i7 - getPaddingRight();
        int paddingRight2 = (i7 - paddingLeft) - getPaddingRight();
        int measuredHeight = getMeasuredHeight();
        int childCount = getChildCount();
        int i8 = this.mGravity;
        int i9 = i8 & 112;
        int i10 = i8 & 8388615;
        int paddingTop = i9 != 16 ? i9 != 80 ? getPaddingTop() : ((getPaddingTop() + i4) - i2) - measuredHeight : AbstractC36435HSq.A0G(i4 - i2, measuredHeight, getPaddingTop());
        Drawable drawable = this.mDivider;
        int intrinsicHeight = drawable == null ? 0 : drawable.getIntrinsicHeight();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt != null && childAt.getVisibility() != 8) {
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight2 = childAt.getMeasuredHeight();
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
                int i12 = layoutParams.gravity;
                if (i12 < 0) {
                    i12 = i10;
                }
                int iA0F = AbstractC36437HSs.A0F(this, i12) & 7;
                if (iA0F == 1) {
                    i5 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                } else if (iA0F != 5) {
                    i6 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + paddingLeft;
                    if (hasDividerBeforeChildAt(i11)) {
                        paddingTop += intrinsicHeight;
                    }
                    int i13 = paddingTop + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                    AbstractC36436HSr.A0t(measuredWidth, i6, measuredHeight2, i13, childAt);
                    paddingTop = i13 + measuredHeight2 + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                } else {
                    i5 = paddingRight - measuredWidth;
                }
                i6 = i5 - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                if (hasDividerBeforeChildAt(i11)) {
                }
                int i132 = paddingTop + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                AbstractC36436HSr.A0t(measuredWidth, i6, measuredHeight2, i132, childAt);
                paddingTop = i132 + measuredHeight2 + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            }
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public void onMeasure(int i, int i2) {
        int iA0E;
        int iA00;
        int measuredHeight;
        int measuredHeight2;
        int childCount = getChildCount();
        View view = null;
        View view2 = null;
        View view3 = null;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                int id = childAt.getId();
                if (id == R.id._name_removed__res_0x7f0b1745) {
                    view = childAt;
                } else if (id == R.id._name_removed__res_0x7f0b034a) {
                    view2 = childAt;
                } else {
                    if ((id != R.id._name_removed__res_0x7f0b058a && id != R.id._name_removed__res_0x7f0b0619) || view3 != null) {
                        super.onMeasure(i, i2);
                        return;
                    }
                    view3 = childAt;
                }
            }
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i);
        int iA0H = AbstractC36438HSt.A0H(this);
        if (view != null) {
            view.measure(i, 0);
            iA0H += view.getMeasuredHeight();
            iA0E = AbstractC36437HSs.A0E(view, 0);
        } else {
            iA0E = 0;
        }
        if (view2 != null) {
            view2.measure(i, 0);
            iA00 = A00(view2);
            measuredHeight = view2.getMeasuredHeight() - iA00;
            iA0H += iA00;
            iA0E = AbstractC36437HSs.A0E(view2, iA0E);
        } else {
            iA00 = 0;
            measuredHeight = 0;
        }
        if (view3 != null) {
            view3.measure(i, mode == 0 ? 0 : View.MeasureSpec.makeMeasureSpec(AbstractC36435HSq.A0F(size, iA0H, 0), mode));
            measuredHeight2 = view3.getMeasuredHeight();
            iA0H += measuredHeight2;
            iA0E = AbstractC36437HSs.A0E(view3, iA0E);
        } else {
            measuredHeight2 = 0;
        }
        int i4 = size - iA0H;
        if (view2 != null) {
            int i5 = iA0H - iA00;
            int iMin = Math.min(i4, measuredHeight);
            if (iMin > 0) {
                i4 -= iMin;
                iA00 += iMin;
            }
            AbstractC36436HSr.A1A(view2, iA00, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING, i);
            iA0H = i5 + view2.getMeasuredHeight();
            iA0E = AbstractC36437HSs.A0E(view2, iA0E);
        }
        if (view3 != null && i4 > 0) {
            AbstractC36436HSr.A1A(view3, measuredHeight2 + i4, mode, i);
            iA0H = (iA0H - measuredHeight2) + view3.getMeasuredHeight();
            iA0E = AbstractC36437HSs.A0E(view3, iA0E);
        }
        int iMax = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt2 = getChildAt(i6);
            if (childAt2.getVisibility() != 8) {
                iMax = Math.max(iMax, childAt2.getMeasuredWidth());
            }
        }
        setMeasuredDimension(View.resolveSizeAndState(iMax + AbstractC36438HSt.A0D(this), i, iA0E), View.resolveSizeAndState(iA0H, i2, 0));
        if (mode2 != 1073741824) {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt3 = getChildAt(i7);
                if (childAt3.getVisibility() != 8) {
                    ViewGroup.LayoutParams layoutParams = childAt3.getLayoutParams();
                    if (layoutParams.width == -1) {
                        int i8 = layoutParams.height;
                        layoutParams.height = childAt3.getMeasuredHeight();
                        measureChildWithMargins(childAt3, iMakeMeasureSpec, 0, i2, 0);
                        layoutParams.height = i8;
                    }
                }
            }
        }
    }

    public AlertDialogLayout(Context context) {
        super(context, null);
    }
}
