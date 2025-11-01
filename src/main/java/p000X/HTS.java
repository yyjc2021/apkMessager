package p000X;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* loaded from: classes8.dex */
public abstract class HTS extends ViewGroup {
    public int mContentViewResourceId;
    public boolean mSaveStateFromParentEnabled;

    public HTS(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mSaveStateFromParentEnabled = true;
    }

    public static int A0D(TypedArray typedArray, int i) {
        if (typedArray.hasValue(i)) {
            return typedArray.getDimensionPixelSize(i, 0);
        }
        return 0;
    }

    public static I08 A0E() {
        I08 i08 = new I08(-2, -2);
        ((C37245Hlf) i08).A00 = -1;
        i08.A00 = C0RG.A0N;
        return i08;
    }

    public static void A0F(Context context, View view, C40993JaN c40993JaN, int i) {
        AbstractC41011Jai.A00(context, c40993JaN.A04, i);
        view.requestLayout();
        view.invalidate();
    }

    private void onLayoutInternal() {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int right = (getRight() - getLeft()) - getPaddingRight();
        int paddingTop = getPaddingTop();
        int bottom = (getBottom() - getTop()) - getPaddingBottom();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                layoutChild(paddingLeft, right, paddingTop, bottom, childAt);
            }
        }
    }

    private void onMeasureInternal(int i, int i2) {
        int childCount = getChildCount();
        int iMax = 0;
        int iMax2 = 0;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                measureChildWithMargins(childAt, i, 0, i2, 0);
                iMax = Math.max(iMax, childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
                iMax2 = Math.max(iMax2, childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin);
            }
        }
        setMeasuredDimension(View.resolveSize(Math.max(iMax + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i), View.resolveSize(Math.max(iMax2 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i2));
    }

    public ViewGroup asViewGroup() {
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void attachRecyclableViewToParent(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if ((view instanceof InterfaceC44139Krj) && !((C39203Ij9) ((InterfaceC44139Krj) view)).A01) {
            addView(view, i);
        } else {
            super.attachViewToParent(view, i, layoutParams);
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof FrameLayout.LayoutParams;
    }

    public void detachRecyclableViewFromParent(View view) {
        super.detachViewFromParent(view);
        requestLayout();
    }

    public void detachRecyclableViewsFromParent(int i, int i2) {
        super.detachViewsFromParent(i, i2);
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        try {
            super.dispatchDraw(canvas);
        } catch (RuntimeException | StackOverflowError e) {
            C74553bN.A01(this, e, this.mContentViewResourceId);
            throw C0RU.createAndThrow();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray sparseArray) {
        if (this.mSaveStateFromParentEnabled) {
            super.dispatchRestoreInstanceState(sparseArray);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSaveInstanceState(SparseArray sparseArray) {
        if (this.mSaveStateFromParentEnabled) {
            super.dispatchSaveInstanceState(sparseArray);
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new FrameLayout.LayoutParams(getContext(), attributeSet);
    }

    public View getOptionalView(View view, int i) {
        return AbstractC07540Bh.A01(view, i);
    }

    public View getView(View view, int i) {
        return AbstractC07540Bh.A02(view, i);
    }

    public void layoutChild(int i, int i2, int i3, int i4, View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i5 = layoutParams.gravity;
        if (i5 != -1) {
            int i6 = i5 & 7;
            int i7 = i5 & 112;
            i = i6 != 1 ? (i6 == 3 || i6 != 5) ? i + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin : (i2 - measuredWidth) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : (AbstractC36435HSq.A0G(i2 - i, measuredWidth, i) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            i3 = i7 != 16 ? (i7 == 48 || i7 != 80) ? i3 + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin : (i4 - measuredHeight) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : (AbstractC36435HSq.A0G(i4 - i3, measuredHeight, i3) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }
        view.layout(i, i3, measuredWidth + i, measuredHeight + i3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        try {
            onLayoutInternal();
        } catch (RuntimeException | StackOverflowError e) {
            C74553bN.A01(this, e, this.mContentViewResourceId);
            throw C0RU.createAndThrow();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        try {
            onMeasureInternal(i, i2);
        } catch (RuntimeException | StackOverflowError e) {
            C74553bN.A01(this, e, this.mContentViewResourceId);
            throw C0RU.createAndThrow();
        }
    }

    public void removeRecyclableViewFromParent(View view, boolean z) {
        super.removeDetachedView(view, z);
    }

    @Override // android.view.View
    public void restoreHierarchyState(SparseArray sparseArray) {
        super.dispatchRestoreInstanceState(sparseArray);
    }

    @Override // android.view.View
    public void saveHierarchyState(SparseArray sparseArray) {
        super.dispatchSaveInstanceState(sparseArray);
    }

    public void setContentView(int i) {
        this.mContentViewResourceId = i;
        C02M.A05("CustomViewGroup.setContentView", 2032988588);
        try {
            try {
                ECH.A06(this).inflate(i, this);
                C02M.A00(1999420593);
            } catch (RuntimeException e) {
                C74553bN.A01(this, e, this.mContentViewResourceId);
                throw C0RU.createAndThrow();
            } catch (StackOverflowError e2) {
                C74553bN.A01(this, e2, this.mContentViewResourceId);
                throw C0RU.createAndThrow();
            }
        } catch (Throwable th) {
            C02M.A00(1376249994);
            throw th;
        }
    }

    public void setSaveFromParentEnabledCompat(boolean z) {
        this.mSaveStateFromParentEnabled = z;
    }

    public HTS(Context context) {
        super(context);
        this.mSaveStateFromParentEnabled = true;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new FrameLayout.LayoutParams(layoutParams);
    }

    public View getOptionalView(int i) {
        return findViewById(i);
    }

    public View getView(int i) {
        return AbstractC07540Bh.A02(this, i);
    }

    public HTS(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mSaveStateFromParentEnabled = true;
    }
}
