package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import com.facebook.media.attachment.Kaleidoscope;
import p000X.AbstractC1072351x;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22355AkG;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0AH;
import p000X.C1072451y;
import p000X.C37321HnY;

/* loaded from: classes8.dex */
public class LinearLayoutCompat extends ViewGroup {
    public static final String ACCESSIBILITY_CLASS_NAME = "androidx.appcompat.widget.LinearLayoutCompat";
    public static final int HORIZONTAL = 0;
    public static final int INDEX_BOTTOM = 2;
    public static final int INDEX_CENTER_VERTICAL = 0;
    public static final int INDEX_FILL = 3;
    public static final int INDEX_TOP = 1;
    public static final int SHOW_DIVIDER_BEGINNING = 1;
    public static final int SHOW_DIVIDER_END = 4;
    public static final int SHOW_DIVIDER_MIDDLE = 2;
    public static final int SHOW_DIVIDER_NONE = 0;
    public static final int VERTICAL = 1;
    public static final int VERTICAL_GRAVITY_COUNT = 4;
    public boolean mBaselineAligned;
    public int mBaselineAlignedChildIndex;
    public int mBaselineChildTop;
    public Drawable mDivider;
    public int mDividerHeight;
    public int mDividerPadding;
    public int mDividerWidth;
    public int mGravity;
    public int[] mMaxAscent;
    public int[] mMaxDescent;
    public int mOrientation;
    public int mShowDividers;
    public int mTotalLength;
    public boolean mUseLargestChild;
    public float mWeightSum;

    public LinearLayoutCompat(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mBaselineAligned = true;
        this.mBaselineAlignedChildIndex = -1;
        this.mBaselineChildTop = 0;
        this.mGravity = 8388659;
        int[] iArr = AbstractC1072351x.A0D;
        C1072451y c1072451yA0b = AbstractC36437HSs.A0b(context, attributeSet, iArr, i, 0);
        TypedArray typedArray = c1072451yA0b.A02;
        C0AH.A07(context, typedArray, attributeSet, this, iArr, i, 0);
        int i2 = typedArray.getInt(1, -1);
        if (i2 >= 0) {
            setOrientation(i2);
        }
        int i3 = typedArray.getInt(0, -1);
        if (i3 >= 0) {
            setGravity(i3);
        }
        if (!typedArray.getBoolean(2, true)) {
            this.mBaselineAligned = false;
        }
        this.mWeightSum = typedArray.getFloat(4, -1.0f);
        this.mBaselineAlignedChildIndex = typedArray.getInt(3, -1);
        this.mUseLargestChild = typedArray.getBoolean(7, false);
        setDividerDrawable(c1072451yA0b.A01(5));
        this.mShowDividers = typedArray.getInt(8, 0);
        this.mDividerPadding = typedArray.getDimensionPixelSize(6, 0);
        typedArray.recycle();
    }

    private void forceUniformHeight(int i, int i2) {
        int iA00 = AbstractC22355AkG.A00(getMeasuredHeight());
        for (int i3 = 0; i3 < i; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams.height == -1) {
                    int i4 = layoutParams.width;
                    layoutParams.width = childAt.getMeasuredWidth();
                    measureChildWithMargins(childAt, i2, 0, iA00, 0);
                    layoutParams.width = i4;
                }
            }
        }
    }

    private void forceUniformWidth(int i, int i2) {
        int iA00 = AbstractC22355AkG.A00(getMeasuredWidth());
        for (int i3 = 0; i3 < i; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams.width == -1) {
                    int i4 = layoutParams.height;
                    layoutParams.height = childAt.getMeasuredHeight();
                    measureChildWithMargins(childAt, iA00, 0, i2, 0);
                    layoutParams.height = i4;
                }
            }
        }
    }

    private void setChildFrame(View view, int i, int i2, int i3, int i4) {
        AbstractC36436HSr.A0t(i3, i, i4, i2, view);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C37321HnY;
    }

    public void drawDividersHorizontal(Canvas canvas) {
        int right;
        int left;
        int paddingRight;
        int childCount = getChildCount();
        boolean zA1R = AbstractC93754aD.A1R(getLayoutDirection());
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != null && childAt.getVisibility() != 8 && hasDividerBeforeChildAt(i)) {
                ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(childAt);
                drawVerticalDivider(canvas, zA1R ? childAt.getRight() + marginLayoutParamsA0i.rightMargin : (childAt.getLeft() - marginLayoutParamsA0i.leftMargin) - this.mDividerWidth);
            }
        }
        if (hasDividerBeforeChildAt(childCount)) {
            View childAt2 = getChildAt(childCount - 1);
            if (childAt2 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParamsA0i2 = AbstractC36435HSq.A0i(childAt2);
                if (zA1R) {
                    left = childAt2.getLeft();
                    paddingRight = marginLayoutParamsA0i2.leftMargin;
                    right = (left - paddingRight) - this.mDividerWidth;
                } else {
                    right = childAt2.getRight() + marginLayoutParamsA0i2.rightMargin;
                }
            } else if (zA1R) {
                right = getPaddingLeft();
            } else {
                left = getWidth();
                paddingRight = getPaddingRight();
                right = (left - paddingRight) - this.mDividerWidth;
            }
            drawVerticalDivider(canvas, right);
        }
    }

    public void drawDividersVertical(Canvas canvas) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != null && childAt.getVisibility() != 8 && hasDividerBeforeChildAt(i)) {
                drawHorizontalDivider(canvas, (childAt.getTop() - AbstractC36435HSq.A0i(childAt).topMargin) - this.mDividerHeight);
            }
        }
        if (hasDividerBeforeChildAt(childCount)) {
            View childAt2 = getChildAt(childCount - 1);
            drawHorizontalDivider(canvas, childAt2 == null ? AbstractC36438HSt.A0F(this) - this.mDividerHeight : childAt2.getBottom() + AbstractC36435HSq.A0i(childAt2).bottomMargin);
        }
    }

    public void drawHorizontalDivider(Canvas canvas, int i) {
        this.mDivider.setBounds(getPaddingLeft() + this.mDividerPadding, i, AbstractC36438HSt.A0G(this) - this.mDividerPadding, this.mDividerHeight + i);
        this.mDivider.draw(canvas);
    }

    public void drawVerticalDivider(Canvas canvas, int i) {
        this.mDivider.setBounds(i, getPaddingTop() + this.mDividerPadding, this.mDividerWidth + i, AbstractC36438HSt.A0F(this) - this.mDividerPadding);
        this.mDivider.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public C37321HnY generateDefaultLayoutParams() {
        int i = this.mOrientation;
        if (i == 0) {
            return new C37321HnY(-2, -2);
        }
        if (i == 1) {
            return new C37321HnY(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public C37321HnY generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return ((layoutParams instanceof C37321HnY) || (layoutParams instanceof ViewGroup.MarginLayoutParams)) ? new C37321HnY((ViewGroup.MarginLayoutParams) layoutParams) : new C37321HnY(layoutParams);
    }

    @Override // android.view.View
    public int getBaseline() {
        int i;
        if (this.mBaselineAlignedChildIndex < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i2 = this.mBaselineAlignedChildIndex;
        if (childCount <= i2) {
            throw AnonymousClass001.A0T("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i2);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.mBaselineAlignedChildIndex != 0) {
                throw AnonymousClass001.A0T("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
            }
            return -1;
        }
        int iA0G = this.mBaselineChildTop;
        if (this.mOrientation == 1 && (i = this.mGravity & 112) != 48) {
            if (i == 16) {
                iA0G = AbstractC36435HSq.A0G(AbstractC36438HSt.A0I(this, AbstractC36435HSq.A0N(this, getBottom())), this.mTotalLength, iA0G);
            } else if (i == 80) {
                iA0G = AbstractC36436HSr.A0B(this, AbstractC36435HSq.A0N(this, getBottom())) - this.mTotalLength;
            }
        }
        return iA0G + AbstractC36435HSq.A0i(childAt).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.mBaselineAlignedChildIndex;
    }

    public int getChildrenSkipCount(View view, int i) {
        return 0;
    }

    public Drawable getDividerDrawable() {
        return this.mDivider;
    }

    public int getDividerPadding() {
        return this.mDividerPadding;
    }

    public int getDividerWidth() {
        return this.mDividerWidth;
    }

    public int getGravity() {
        return this.mGravity;
    }

    public int getLocationOffset(View view) {
        return 0;
    }

    public int getNextLocationOffset(View view) {
        return 0;
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public int getShowDividers() {
        return this.mShowDividers;
    }

    public View getVirtualChildAt(int i) {
        return getChildAt(i);
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.mWeightSum;
    }

    public boolean hasDividerBeforeChildAt(int i) {
        int i2;
        if (i == 0) {
            i2 = this.mShowDividers & 1;
        } else {
            if (i != getChildCount()) {
                if ((this.mShowDividers & 2) != 0) {
                    for (int i3 = i - 1; i3 >= 0; i3--) {
                        if (AbstractC36437HSs.A0I(this, i3) == 8) {
                        }
                    }
                }
            }
            i2 = this.mShowDividers & 4;
        }
        return i2 != 0;
    }

    public boolean isBaselineAligned() {
        return this.mBaselineAligned;
    }

    public boolean isMeasureWithLargestChildEnabled() {
        return this.mUseLargestChild;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void layoutHorizontal(int i, int i2, int i3, int i4) {
        int paddingLeft;
        int i5;
        int measuredHeight;
        boolean zA1R = AbstractC93754aD.A1R(getLayoutDirection());
        int paddingTop = getPaddingTop();
        int i6 = i4 - i2;
        int iA0B = AbstractC36436HSr.A0B(this, i6);
        int iA0B2 = AbstractC36436HSr.A0B(this, i6 - paddingTop);
        int childCount = getChildCount();
        int i7 = this.mGravity;
        int i8 = i7 & 112;
        boolean z = this.mBaselineAligned;
        int[] iArr = this.mMaxAscent;
        int[] iArr2 = this.mMaxDescent;
        int iA0F = AbstractC36437HSs.A0F(this, 8388615 & i7);
        if (iA0F != 1) {
            paddingLeft = getPaddingLeft();
            if (iA0F == 5) {
                paddingLeft = ((paddingLeft + i3) - i) - this.mTotalLength;
            }
        } else {
            paddingLeft = getPaddingLeft() + (((i3 - i) - this.mTotalLength) / 2);
        }
        int i9 = 0;
        int i10 = 1;
        if (zA1R) {
            i9 = childCount - 1;
            i10 = -1;
        }
        for (int i11 = 0; i11 < childCount; i11++) {
            int i12 = i9 + (i10 * i11);
            View childAt = getChildAt(i12);
            if (childAt != null && childAt.getVisibility() != 8) {
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight2 = childAt.getMeasuredHeight();
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
                int baseline = (!z || ((ViewGroup.LayoutParams) layoutParams).height == -1) ? -1 : childAt.getBaseline();
                int i13 = layoutParams.gravity;
                if (i13 < 0) {
                    i13 = i8;
                }
                int i14 = i13 & 112;
                if (i14 != 16) {
                    if (i14 == 48) {
                        i5 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + paddingTop;
                        if (baseline != -1) {
                            i5 += iArr[1] - baseline;
                        }
                    } else if (i14 != 80) {
                        i5 = paddingTop;
                    } else {
                        i5 = (iA0B - measuredHeight2) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                        if (baseline != -1) {
                            measuredHeight = iArr2[2] - (childAt.getMeasuredHeight() - baseline);
                        }
                    }
                    if (hasDividerBeforeChildAt(i12)) {
                        paddingLeft += this.mDividerWidth;
                    }
                    int i15 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + paddingLeft;
                    AbstractC36436HSr.A0t(measuredWidth, i15, measuredHeight2, i5, childAt);
                    paddingLeft = i15 + measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                } else {
                    i5 = ((iA0B2 - measuredHeight2) / 2) + paddingTop + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                    measuredHeight = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                }
                i5 -= measuredHeight;
                if (hasDividerBeforeChildAt(i12)) {
                }
                int i152 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + paddingLeft;
                AbstractC36436HSr.A0t(measuredWidth, i152, measuredHeight2, i5, childAt);
                paddingLeft = i152 + measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void layoutVertical(int i, int i2, int i3, int i4) {
        int iA0G;
        int i5;
        int i6;
        int paddingLeft = getPaddingLeft();
        int i7 = i3 - i;
        int paddingRight = i7 - getPaddingRight();
        int paddingRight2 = (i7 - paddingLeft) - getPaddingRight();
        int childCount = getChildCount();
        int i8 = this.mGravity;
        int i9 = i8 & 112;
        int i10 = i8 & 8388615;
        if (i9 != 16) {
            iA0G = getPaddingTop();
            if (i9 == 80) {
                iA0G = ((iA0G + i4) - i2) - this.mTotalLength;
            }
        } else {
            iA0G = AbstractC36435HSq.A0G(i4 - i2, this.mTotalLength, getPaddingTop());
        }
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt != null && childAt.getVisibility() != 8) {
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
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
                        iA0G += this.mDividerHeight;
                    }
                    int i13 = iA0G + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                    AbstractC36436HSr.A0t(measuredWidth, i6, measuredHeight, i13, childAt);
                    iA0G = i13 + measuredHeight + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                } else {
                    i5 = paddingRight - measuredWidth;
                }
                i6 = i5 - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                if (hasDividerBeforeChildAt(i11)) {
                }
                int i132 = iA0G + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                AbstractC36436HSr.A0t(measuredWidth, i6, measuredHeight, i132, childAt);
                iA0G = i132 + measuredHeight + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            }
        }
    }

    public void measureChildBeforeLayout(View view, int i, int i2, int i3, int i4, int i5) {
        measureChildWithMargins(view, i2, i3, i4, i5);
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void measureHorizontal(int i, int i2) {
        int[] iArr;
        int baseline;
        int iMax;
        int i3;
        int iMax2;
        boolean z;
        int baseline2;
        this.mTotalLength = 0;
        int childCount = getChildCount();
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int[] iArr2 = this.mMaxAscent;
        if (iArr2 == null || (iArr = this.mMaxDescent) == null) {
            iArr2 = new int[4];
            this.mMaxAscent = iArr2;
            iArr = new int[4];
            this.mMaxDescent = iArr;
        }
        iArr2[3] = -1;
        iArr2[2] = -1;
        iArr2[1] = -1;
        iArr2[0] = -1;
        iArr[3] = -1;
        iArr[2] = -1;
        iArr[1] = -1;
        iArr[0] = -1;
        boolean z2 = this.mBaselineAligned;
        boolean z3 = this.mUseLargestChild;
        boolean zA1P = AnonymousClass001.A1P(mode, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
        float f = 0.0f;
        int iMax3 = 0;
        int iA0E = 0;
        int iMax4 = 0;
        int iMax5 = 0;
        boolean z4 = false;
        int iCombineMeasuredStates = 0;
        boolean z5 = true;
        boolean z6 = false;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt == null) {
                this.mTotalLength = this.mTotalLength;
            } else if (childAt.getVisibility() != 8) {
                if (hasDividerBeforeChildAt(i4)) {
                    this.mTotalLength += this.mDividerWidth;
                }
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
                f += layoutParams.weight;
                if (mode == 1073741824 && ((ViewGroup.LayoutParams) layoutParams).width == 0 && layoutParams.weight > 0.0f) {
                    int i5 = this.mTotalLength;
                    int i6 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    this.mTotalLength = zA1P ? i5 + i6 + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : AbstractC36435HSq.A0E(i6 + i5, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, i5);
                    if (z2) {
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                        childAt.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    } else {
                        z2 = false;
                        z4 = true;
                    }
                } else {
                    if (((ViewGroup.LayoutParams) layoutParams).width != 0 || layoutParams.weight <= 0.0f) {
                        i3 = Integer.MIN_VALUE;
                    } else {
                        ((ViewGroup.LayoutParams) layoutParams).width = -2;
                        i3 = 0;
                    }
                    measureChildWithMargins(childAt, i, f == 0.0f ? this.mTotalLength : 0, i2, 0);
                    if (i3 != Integer.MIN_VALUE) {
                        ((ViewGroup.LayoutParams) layoutParams).width = i3;
                    }
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (zA1P) {
                        iMax2 = this.mTotalLength + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                    } else {
                        int i7 = this.mTotalLength;
                        iMax2 = Math.max(i7, AbstractC36437HSs.A0H(layoutParams, i7 + measuredWidth));
                    }
                    this.mTotalLength = iMax2;
                    if (z3) {
                        iMax3 = Math.max(measuredWidth, iMax3);
                    }
                }
                if (mode2 == 1073741824 || ((ViewGroup.LayoutParams) layoutParams).height != -1) {
                    z = false;
                } else {
                    z = true;
                    z6 = true;
                }
                int i8 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                int iA0O = AbstractC36435HSq.A0O(childAt, i8);
                iCombineMeasuredStates = AbstractC36437HSs.A0E(childAt, iCombineMeasuredStates);
                if (z2 && (baseline2 = childAt.getBaseline()) != -1) {
                    int i9 = ((((layoutParams.gravity < 0 ? this.mGravity : layoutParams.gravity) & 112) >> 4) & (-2)) >> 1;
                    iArr2[i9] = Math.max(iArr2[i9], baseline2);
                    iArr[i9] = AbstractC36435HSq.A0F(iA0O, baseline2, iArr[i9]);
                }
                iA0E = Math.max(iA0E, iA0O);
                if (z5) {
                    z5 = ((ViewGroup.LayoutParams) layoutParams).height == -1;
                    if (layoutParams.weight > 0.0f) {
                        if (!z) {
                            i8 = iA0O;
                        }
                        iMax5 = Math.max(iMax5, i8);
                    } else {
                        if (!z) {
                            i8 = iA0O;
                        }
                        iMax4 = Math.max(iMax4, i8);
                    }
                }
            }
        }
        if (this.mTotalLength > 0 && hasDividerBeforeChildAt(childCount)) {
            this.mTotalLength += this.mDividerWidth;
        }
        int i10 = iArr2[1];
        if (i10 != -1 || iArr2[0] != -1 || iArr2[2] != -1 || iArr2[3] != -1) {
            iA0E = AbstractC36435HSq.A0E(AbstractC36438HSt.A08(i10, iArr2[2], iArr2[0], iArr2[3]), AbstractC36438HSt.A08(iArr[1], iArr[2], iArr[0], iArr[3]), iA0E);
        }
        if (z3 && (mode == Integer.MIN_VALUE || mode == 0)) {
            this.mTotalLength = 0;
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt2 = getChildAt(i11);
                if (childAt2 == null) {
                    iMax = this.mTotalLength;
                } else if (childAt2.getVisibility() != 8) {
                    ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(childAt2);
                    int i12 = this.mTotalLength;
                    iMax = zA1P ? i12 + marginLayoutParamsA0i.leftMargin + iMax3 + marginLayoutParamsA0i.rightMargin : Math.max(i12, AbstractC36437HSs.A0H(marginLayoutParamsA0i, i12 + iMax3));
                }
                this.mTotalLength = iMax;
            }
        }
        int iA0D = this.mTotalLength + AbstractC36438HSt.A0D(this);
        this.mTotalLength = iA0D;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(iA0D, getSuggestedMinimumWidth()), i, 0);
        int i13 = (16777215 & iResolveSizeAndState) - this.mTotalLength;
        if (z4 || (i13 != 0 && f > 0.0f)) {
            float f2 = this.mWeightSum;
            if (f2 > 0.0f) {
                f = f2;
            }
            iArr2[3] = -1;
            iArr2[2] = -1;
            iArr2[1] = -1;
            iArr2[0] = -1;
            iArr[3] = -1;
            iArr[2] = -1;
            iArr[1] = -1;
            iArr[0] = -1;
            this.mTotalLength = 0;
            iA0E = -1;
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt3 = getChildAt(i14);
                if (childAt3 != null && childAt3.getVisibility() != 8) {
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) childAt3.getLayoutParams();
                    float f3 = layoutParams2.weight;
                    if (f3 > 0.0f) {
                        int measuredWidth2 = (int) ((i13 * f3) / f);
                        f -= f3;
                        i13 -= measuredWidth2;
                        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, AbstractC36437HSs.A0G(layoutParams2, AbstractC36438HSt.A0H(this)), ((ViewGroup.LayoutParams) layoutParams2).height);
                        if (((ViewGroup.LayoutParams) layoutParams2).width != 0 || mode != 1073741824 ? (measuredWidth2 = measuredWidth2 + childAt3.getMeasuredWidth()) < 0 : measuredWidth2 <= 0) {
                            measuredWidth2 = 0;
                        }
                        AbstractC36436HSr.A19(childAt3, measuredWidth2, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING, childMeasureSpec);
                        iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt3.getMeasuredState() & (-16777216));
                    }
                    int i15 = this.mTotalLength;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    this.mTotalLength = zA1P ? i15 + AbstractC36437HSs.A0H(layoutParams2, measuredWidth3) : Math.max(i15, AbstractC36437HSs.A0H(layoutParams2, measuredWidth3 + i15));
                    if (mode2 != 1073741824) {
                        boolean z7 = ((ViewGroup.LayoutParams) layoutParams2).height == -1;
                        int i16 = ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                        int iA0O2 = AbstractC36435HSq.A0O(childAt3, i16);
                        iA0E = Math.max(iA0E, iA0O2);
                        if (!z7) {
                            i16 = iA0O2;
                        }
                        iMax4 = Math.max(iMax4, i16);
                        if (z5) {
                            z5 = ((ViewGroup.LayoutParams) layoutParams2).height == -1;
                            if (z2 && (baseline = childAt3.getBaseline()) != -1) {
                                int i17 = ((((layoutParams2.gravity < 0 ? this.mGravity : layoutParams2.gravity) & 112) >> 4) & (-2)) >> 1;
                                iArr2[i17] = Math.max(iArr2[i17], baseline);
                                iArr[i17] = AbstractC36435HSq.A0F(iA0O2, baseline, iArr[i17]);
                            }
                        }
                    }
                }
            }
            this.mTotalLength += AbstractC36438HSt.A0D(this);
            int i18 = iArr2[1];
            if (i18 != -1 || iArr2[0] != -1 || iArr2[2] != -1 || iArr2[3] != -1) {
                iA0E = AbstractC36435HSq.A0E(AbstractC36438HSt.A08(i18, iArr2[2], iArr2[0], iArr2[3]), AbstractC36438HSt.A08(iArr[1], iArr[2], iArr[0], iArr[3]), iA0E);
            }
        } else {
            iMax4 = Math.max(iMax4, iMax5);
            if (z3 && mode != 1073741824) {
                for (int i19 = 0; i19 < childCount; i19++) {
                    View childAt4 = getChildAt(i19);
                    if (childAt4 != null && childAt4.getVisibility() != 8 && ((LinearLayout.LayoutParams) childAt4.getLayoutParams()).weight > 0.0f) {
                        AbstractC36436HSr.A1A(childAt4, childAt4.getMeasuredHeight(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING, View.MeasureSpec.makeMeasureSpec(iMax3, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
                    }
                }
            }
        }
        if (z5 || mode2 == 1073741824) {
            iMax4 = iA0E;
        }
        setMeasuredDimension(iResolveSizeAndState | ((-16777216) & iCombineMeasuredStates), View.resolveSizeAndState(Math.max(iMax4 + AbstractC36438HSt.A0H(this), getSuggestedMinimumHeight()), i2, iCombineMeasuredStates << 16));
        if (z6) {
            forceUniformHeight(childCount, i);
        }
    }

    public int measureNullChild(int i) {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void measureVertical(int i, int i2) {
        int i3;
        int iMax;
        int i4;
        int iMax2;
        boolean z;
        this.mTotalLength = 0;
        int childCount = getChildCount();
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int i5 = this.mBaselineAlignedChildIndex;
        boolean z2 = this.mUseLargestChild;
        float f = 0.0f;
        int iCombineMeasuredStates = 0;
        int iMax3 = 0;
        int iMax4 = 0;
        int iMax5 = 0;
        int iMax6 = 0;
        boolean z3 = false;
        boolean z4 = true;
        boolean z5 = false;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt == null) {
                this.mTotalLength = this.mTotalLength;
            } else if (childAt.getVisibility() == 8) {
                continue;
            } else {
                if (hasDividerBeforeChildAt(i6)) {
                    this.mTotalLength += this.mDividerHeight;
                }
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
                f += layoutParams.weight;
                if (mode2 == 1073741824 && ((ViewGroup.LayoutParams) layoutParams).height == 0 && layoutParams.weight > 0.0f) {
                    int i7 = this.mTotalLength;
                    iMax2 = AbstractC36435HSq.A0E(((ViewGroup.MarginLayoutParams) layoutParams).topMargin + i7, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, i7);
                    this.mTotalLength = iMax2;
                    z3 = true;
                    mode2 = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
                } else {
                    if (((ViewGroup.LayoutParams) layoutParams).height != 0 || layoutParams.weight <= 0.0f) {
                        i4 = Integer.MIN_VALUE;
                    } else {
                        ((ViewGroup.LayoutParams) layoutParams).height = -2;
                        i4 = 0;
                    }
                    measureChildWithMargins(childAt, i, 0, i2, f == 0.0f ? this.mTotalLength : 0);
                    if (i4 != Integer.MIN_VALUE) {
                        ((ViewGroup.LayoutParams) layoutParams).height = i4;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    int i8 = this.mTotalLength;
                    iMax2 = Math.max(i8, AbstractC36437HSs.A0G(layoutParams, i8 + measuredHeight));
                    this.mTotalLength = iMax2;
                    if (z2) {
                        iMax4 = Math.max(measuredHeight, iMax4);
                    }
                }
                if (i5 >= 0 && i5 == i6 + 1) {
                    this.mBaselineChildTop = iMax2;
                }
                if (i6 < i5 && layoutParams.weight > 0.0f) {
                    throw AnonymousClass001.A0T("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                }
                if (mode == 1073741824 || ((ViewGroup.LayoutParams) layoutParams).width != -1) {
                    z = false;
                } else {
                    z = true;
                    z5 = true;
                }
                int i9 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                int measuredWidth = childAt.getMeasuredWidth() + i9;
                iMax3 = Math.max(iMax3, measuredWidth);
                iCombineMeasuredStates = AbstractC36437HSs.A0E(childAt, iCombineMeasuredStates);
                if (z4) {
                    z4 = ((ViewGroup.LayoutParams) layoutParams).width == -1;
                    if (layoutParams.weight > 0.0f) {
                        if (!z) {
                            i9 = measuredWidth;
                        }
                        iMax5 = Math.max(iMax5, i9);
                    } else {
                        if (!z) {
                            i9 = measuredWidth;
                        }
                        iMax6 = Math.max(iMax6, i9);
                    }
                }
            }
        }
        if (this.mTotalLength > 0 && hasDividerBeforeChildAt(childCount)) {
            this.mTotalLength += this.mDividerHeight;
        }
        if (z2 && (mode2 == Integer.MIN_VALUE || mode2 == 0)) {
            this.mTotalLength = 0;
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt2 = getChildAt(i10);
                if (childAt2 == null) {
                    iMax = this.mTotalLength;
                } else if (childAt2.getVisibility() != 8) {
                    ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(childAt2);
                    int i11 = this.mTotalLength;
                    iMax = Math.max(i11, AbstractC36437HSs.A0G(marginLayoutParamsA0i, i11 + iMax4));
                }
                this.mTotalLength = iMax;
            }
        }
        int iA0H = this.mTotalLength + AbstractC36438HSt.A0H(this);
        this.mTotalLength = iA0H;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(iA0H, getSuggestedMinimumHeight()), i2, 0);
        int i12 = (16777215 & iResolveSizeAndState) - this.mTotalLength;
        if (z3 || (i12 != 0 && f > 0.0f)) {
            float f2 = this.mWeightSum;
            if (f2 > 0.0f) {
                f = f2;
            }
            this.mTotalLength = 0;
            for (int i13 = 0; i13 < childCount; i13++) {
                View childAt3 = getChildAt(i13);
                if (childAt3.getVisibility() != 8) {
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) childAt3.getLayoutParams();
                    float f3 = layoutParams2.weight;
                    if (f3 > 0.0f) {
                        int iA0O = (int) ((i12 * f3) / f);
                        f -= f3;
                        i12 -= iA0O;
                        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, AbstractC36437HSs.A0H(layoutParams2, AbstractC36438HSt.A0D(this)), ((ViewGroup.LayoutParams) layoutParams2).width);
                        if (((ViewGroup.LayoutParams) layoutParams2).height != 0 || mode2 != 1073741824 ? (iA0O = AbstractC36435HSq.A0O(childAt3, iA0O)) < 0 : iA0O <= 0) {
                            iA0O = 0;
                        }
                        AbstractC36436HSr.A1A(childAt3, iA0O, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING, childMeasureSpec);
                        iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt3.getMeasuredState() & (-256));
                    }
                    int i14 = ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
                    int measuredWidth2 = childAt3.getMeasuredWidth() + i14;
                    iMax3 = Math.max(iMax3, measuredWidth2);
                    if (mode != 1073741824) {
                        i3 = -1;
                        if (((ViewGroup.LayoutParams) layoutParams2).width != -1) {
                        }
                        iMax6 = Math.max(iMax6, i14);
                        if (!z4) {
                            z4 = ((ViewGroup.LayoutParams) layoutParams2).width == i3;
                            int i15 = this.mTotalLength;
                            this.mTotalLength = Math.max(i15, AbstractC36437HSs.A0G(layoutParams2, AbstractC36435HSq.A0O(childAt3, i15)));
                        }
                    } else {
                        i3 = -1;
                    }
                    i14 = measuredWidth2;
                    iMax6 = Math.max(iMax6, i14);
                    if (!z4) {
                    }
                }
            }
            this.mTotalLength += AbstractC36438HSt.A0H(this);
        } else {
            iMax6 = Math.max(iMax6, iMax5);
            if (z2 && mode2 != 1073741824) {
                for (int i16 = 0; i16 < childCount; i16++) {
                    View childAt4 = getChildAt(i16);
                    if (childAt4 != null && childAt4.getVisibility() != 8 && ((LinearLayout.LayoutParams) childAt4.getLayoutParams()).weight > 0.0f) {
                        AbstractC36436HSr.A1A(childAt4, iMax4, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING, View.MeasureSpec.makeMeasureSpec(childAt4.getMeasuredWidth(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
                    }
                }
            }
        }
        if (z4 || mode == 1073741824) {
            iMax6 = iMax3;
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax6 + AbstractC36438HSt.A0D(this), getSuggestedMinimumWidth()), i, iCombineMeasuredStates), iResolveSizeAndState);
        if (z5) {
            forceUniformWidth(childCount, i2);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.mDivider != null) {
            if (this.mOrientation == 1) {
                drawDividersVertical(canvas);
            } else {
                drawDividersHorizontal(canvas);
            }
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(ACCESSIBILITY_CLASS_NAME);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(ACCESSIBILITY_CLASS_NAME);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.mOrientation == 1) {
            layoutVertical(i, i2, i3, i4);
        } else {
            layoutHorizontal(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (this.mOrientation == 1) {
            measureVertical(i, i2);
        } else {
            measureHorizontal(i, i2);
        }
    }

    public void setBaselineAligned(boolean z) {
        this.mBaselineAligned = z;
    }

    public void setBaselineAlignedChildIndex(int i) {
        if (i < 0 || i >= getChildCount()) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0i("base aligned child index out of range (0, ", ")", getChildCount()));
        }
        this.mBaselineAlignedChildIndex = i;
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable != this.mDivider) {
            this.mDivider = drawable;
            boolean z = false;
            if (drawable != null) {
                this.mDividerWidth = drawable.getIntrinsicWidth();
                this.mDividerHeight = drawable.getIntrinsicHeight();
            } else {
                this.mDividerWidth = 0;
                this.mDividerHeight = 0;
                z = true;
            }
            setWillNotDraw(z);
            requestLayout();
        }
    }

    public void setDividerPadding(int i) {
        this.mDividerPadding = i;
    }

    public void setGravity(int i) {
        if (this.mGravity != i) {
            if ((8388615 & i) == 0) {
                i |= 8388611;
            }
            if ((i & 112) == 0) {
                i |= 48;
            }
            this.mGravity = i;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i) {
        int i2 = i & 8388615;
        int i3 = this.mGravity;
        if ((8388615 & i3) != i2) {
            this.mGravity = i2 | ((-8388616) & i3);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z) {
        this.mUseLargestChild = z;
    }

    public void setOrientation(int i) {
        if (this.mOrientation != i) {
            this.mOrientation = i;
            requestLayout();
        }
    }

    public void setShowDividers(int i) {
        if (i != this.mShowDividers) {
            requestLayout();
        }
        this.mShowDividers = i;
    }

    public void setVerticalGravity(int i) {
        int i2 = i & 112;
        int i3 = this.mGravity;
        if ((i3 & 112) != i2) {
            this.mGravity = i2 | (i3 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f) {
        this.mWeightSum = Math.max(0.0f, f);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public LinearLayoutCompat(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup
    public C37321HnY generateLayoutParams(AttributeSet attributeSet) {
        return new C37321HnY(getContext(), attributeSet);
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
