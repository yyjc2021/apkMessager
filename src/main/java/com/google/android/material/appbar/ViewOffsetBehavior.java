package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import dalvik.annotation.optimization.NeverInline;
import p000X.C138106dS;

/* loaded from: classes8.dex */
public abstract class ViewOffsetBehavior extends CoordinatorLayout.Behavior {
    public C138106dS viewOffsetHelper;
    public int tempTopBottomOffset = 0;
    public int tempLeftRightOffset = 0;

    public ViewOffsetBehavior(Context context, AttributeSet attributeSet) {
    }

    @NeverInline
    public static int A05(AppBarLayout.BaseBehavior baseBehavior) {
        return baseBehavior.getTopAndBottomOffset() + baseBehavior.A02;
    }

    public int getLeftAndRightOffset() {
        C138106dS c138106dS = this.viewOffsetHelper;
        if (c138106dS != null) {
            return c138106dS.A02;
        }
        return 0;
    }

    public int getTopAndBottomOffset() {
        C138106dS c138106dS = this.viewOffsetHelper;
        if (c138106dS != null) {
            return c138106dS.A03;
        }
        return 0;
    }

    public boolean isHorizontalOffsetEnabled() {
        C138106dS c138106dS = this.viewOffsetHelper;
        return c138106dS != null && c138106dS.A04;
    }

    public boolean isVerticalOffsetEnabled() {
        C138106dS c138106dS = this.viewOffsetHelper;
        return c138106dS != null && c138106dS.A05;
    }

    public void layoutChild(CoordinatorLayout coordinatorLayout, View view, int i) {
        coordinatorLayout.A0B(view, i);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i) {
        layoutChild(coordinatorLayout, view, i);
        C138106dS c138106dS = this.viewOffsetHelper;
        if (c138106dS == null) {
            c138106dS = new C138106dS(view);
            this.viewOffsetHelper = c138106dS;
        }
        View view2 = c138106dS.A06;
        c138106dS.A01 = view2.getTop();
        c138106dS.A00 = view2.getLeft();
        this.viewOffsetHelper.A00();
        int i2 = this.tempTopBottomOffset;
        if (i2 != 0) {
            C138106dS c138106dS2 = this.viewOffsetHelper;
            if (c138106dS2.A05 && c138106dS2.A03 != i2) {
                c138106dS2.A03 = i2;
                c138106dS2.A00();
            }
            this.tempTopBottomOffset = 0;
        }
        int i3 = this.tempLeftRightOffset;
        if (i3 == 0) {
            return true;
        }
        C138106dS c138106dS3 = this.viewOffsetHelper;
        if (c138106dS3.A04 && c138106dS3.A02 != i3) {
            c138106dS3.A02 = i3;
            c138106dS3.A00();
        }
        this.tempLeftRightOffset = 0;
        return true;
    }

    public void setHorizontalOffsetEnabled(boolean z) {
        C138106dS c138106dS = this.viewOffsetHelper;
        if (c138106dS != null) {
            c138106dS.A04 = z;
        }
    }

    public boolean setLeftAndRightOffset(int i) {
        C138106dS c138106dS = this.viewOffsetHelper;
        if (c138106dS == null) {
            this.tempLeftRightOffset = i;
            return false;
        }
        if (!c138106dS.A04 || c138106dS.A02 == i) {
            return false;
        }
        c138106dS.A02 = i;
        c138106dS.A00();
        return true;
    }

    public boolean setTopAndBottomOffset(int i) {
        C138106dS c138106dS = this.viewOffsetHelper;
        if (c138106dS == null) {
            this.tempTopBottomOffset = i;
            return false;
        }
        if (!c138106dS.A05 || c138106dS.A03 == i) {
            return false;
        }
        c138106dS.A03 = i;
        c138106dS.A00();
        return true;
    }

    public void setVerticalOffsetEnabled(boolean z) {
        C138106dS c138106dS = this.viewOffsetHelper;
        if (c138106dS != null) {
            c138106dS.A05 = z;
        }
    }

    public ViewOffsetBehavior() {
    }
}
