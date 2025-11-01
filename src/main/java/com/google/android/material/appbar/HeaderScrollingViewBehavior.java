package com.google.android.material.appbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.facebook.media.attachment.Kaleidoscope;
import com.google.android.material.appbar.AppBarLayout;
import java.util.List;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36438HSt;
import p000X.C08290Eo;
import p000X.C0A1;
import p000X.C43461va;

/* loaded from: classes8.dex */
public abstract class HeaderScrollingViewBehavior extends ViewOffsetBehavior {
    public int overlayTop;
    public final Rect tempRect1;
    public final Rect tempRect2;
    public int verticalLayoutGap;

    public HeaderScrollingViewBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.tempRect1 = AbstractC36435HSq.A0Y();
        this.tempRect2 = AbstractC36435HSq.A0Y();
        this.verticalLayoutGap = 0;
    }

    public abstract View findFirstDependency(List list);

    public final int getOverlapPixelsForOffset(View view) {
        if (this.overlayTop != 0) {
            float overlapRatioForOffset = getOverlapRatioForOffset(view);
            int i = this.overlayTop;
            int i2 = (int) (overlapRatioForOffset * i);
            if (i2 >= 0) {
                return i2 > i ? i : i2;
            }
        }
        return 0;
    }

    public abstract float getOverlapRatioForOffset(View view);

    public final int getOverlayTop() {
        return this.overlayTop;
    }

    public abstract int getScrollRange(View view);

    public final int getVerticalLayoutGap() {
        return this.verticalLayoutGap;
    }

    @Override // com.google.android.material.appbar.ViewOffsetBehavior
    public void layoutChild(CoordinatorLayout coordinatorLayout, View view, int i) {
        int bottom;
        AppBarLayout appBarLayoutFindFirstDependency = ((AppBarLayout.ScrollingViewBehavior) this).findFirstDependency(coordinatorLayout.A09(view));
        if (appBarLayoutFindFirstDependency != null) {
            C43461va c43461va = (C43461va) view.getLayoutParams();
            Rect rect = this.tempRect1;
            rect.set(coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c43461va).leftMargin, appBarLayoutFindFirstDependency.getBottom() + ((ViewGroup.MarginLayoutParams) c43461va).topMargin, AbstractC36438HSt.A0G(coordinatorLayout) - ((ViewGroup.MarginLayoutParams) c43461va).rightMargin, AbstractC36436HSr.A0B(coordinatorLayout, coordinatorLayout.getHeight() + appBarLayoutFindFirstDependency.getBottom()) - ((ViewGroup.MarginLayoutParams) c43461va).bottomMargin);
            C0A1 c0a1 = coordinatorLayout.A02;
            if (c0a1 != null && coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                int i2 = rect.left;
                C08290Eo c08290Eo = c0a1.A00;
                rect.left = i2 + c08290Eo.A0B().A01;
                rect.right -= c08290Eo.A0B().A02;
            }
            Rect rect2 = this.tempRect2;
            int i3 = c43461va.A02;
            if (i3 == 0) {
                i3 = 8388659;
            }
            Gravity.apply(i3, view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i);
            int overlapPixelsForOffset = getOverlapPixelsForOffset(appBarLayoutFindFirstDependency);
            view.layout(rect2.left, rect2.top - overlapPixelsForOffset, rect2.right, rect2.bottom - overlapPixelsForOffset);
            bottom = rect2.top - appBarLayoutFindFirstDependency.getBottom();
        } else {
            coordinatorLayout.A0B(view, i);
            bottom = 0;
        }
        this.verticalLayoutGap = bottom;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onMeasureChild(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
        C0A1 c0a1;
        int i5 = view.getLayoutParams().height;
        if (i5 != -1 && i5 != -2) {
            return false;
        }
        AppBarLayout appBarLayoutFindFirstDependency = ((AppBarLayout.ScrollingViewBehavior) this).findFirstDependency(coordinatorLayout.A09(view));
        if (appBarLayoutFindFirstDependency == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i3);
        if (size <= 0) {
            size = coordinatorLayout.getHeight();
        } else if (appBarLayoutFindFirstDependency.getFitsSystemWindows() && (c0a1 = coordinatorLayout.A02) != null) {
            size += c0a1.A00.A0B().A03 + c0a1.A00.A0B().A00;
        }
        coordinatorLayout.A0C(view, i, i2, View.MeasureSpec.makeMeasureSpec((size + getScrollRange(appBarLayoutFindFirstDependency)) - appBarLayoutFindFirstDependency.getMeasuredHeight(), i5 == -1 ? Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING : Integer.MIN_VALUE), i4);
        return true;
    }

    public final void setOverlayTop(int i) {
        this.overlayTop = i;
    }

    public boolean shouldHeaderOverlapScrollingChild() {
        return false;
    }

    public HeaderScrollingViewBehavior() {
        this.tempRect1 = AbstractC36435HSq.A0Y();
        this.tempRect2 = AbstractC36435HSq.A0Y();
        this.verticalLayoutGap = 0;
    }
}
