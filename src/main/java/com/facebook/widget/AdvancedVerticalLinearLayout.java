package com.facebook.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.facebook.media.attachment.Kaleidoscope;
import com.google.common.base.Preconditions;
import p000X.AbstractC43441vY;
import p000X.C0RU;
import p000X.C79703n6;

/* loaded from: classes4.dex */
public class AdvancedVerticalLinearLayout extends ViewGroup {
    public int A00;
    public int A01;
    public int A02;
    public boolean A03;

    public AdvancedVerticalLinearLayout(Context context) {
        super(context);
        this.A03 = false;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C79703n6;
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C79703n6(-1, -2);
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        C79703n6 c79703n6 = new C79703n6(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A01);
        c79703n6.A02 = typedArrayObtainStyledAttributes.getBoolean(1, false);
        c79703n6.A00 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0);
        c79703n6.A01 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return c79703n6;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        int i5 = this.A00 & 112;
        int paddingTop = getPaddingTop();
        if (i5 == 16) {
            paddingTop += ((((i4 - i2) - this.A02) - getPaddingTop()) - getPaddingBottom()) / 2;
        }
        int paddingLeft = getPaddingLeft();
        int right = ((getRight() - getLeft()) - paddingLeft) - getPaddingRight();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt != null && childAt.getVisibility() != 8) {
                C79703n6 c79703n6 = (C79703n6) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i7 = ((((right - measuredWidth) / 2) + paddingLeft) + ((ViewGroup.MarginLayoutParams) c79703n6).leftMargin) - ((ViewGroup.MarginLayoutParams) c79703n6).rightMargin;
                if (this.A03 && c79703n6.A02) {
                    z2 = true;
                    measuredHeight = 0;
                } else {
                    z2 = false;
                    paddingTop += ((ViewGroup.MarginLayoutParams) c79703n6).topMargin - c79703n6.A00;
                    if (c79703n6.A01 && paddingTop + measuredHeight + ((ViewGroup.MarginLayoutParams) c79703n6).bottomMargin > i4) {
                        paddingTop = i4 - (((ViewGroup.MarginLayoutParams) c79703n6).bottomMargin + measuredHeight);
                    }
                }
                childAt.layout(i7, paddingTop, measuredWidth + i7, paddingTop + measuredHeight);
                if (!z2) {
                    paddingTop += measuredHeight + ((ViewGroup.MarginLayoutParams) c79703n6).bottomMargin;
                }
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int iMakeMeasureSpec;
        int measuredHeight;
        int childCount = getChildCount();
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        boolean z = mode == 1073741824;
        String str = "Expected widthMeasureSpec to have a mode of EXACTLY but got %s";
        String string = View.MeasureSpec.toString(i);
        if (z) {
            z = mode2 == 1073741824;
            str = "Expected heightMeasureSpec to have a mode of EXACTLY but got %s";
            string = View.MeasureSpec.toString(i2);
            if (z) {
                int size = View.MeasureSpec.getSize(i2);
                int size2 = View.MeasureSpec.getSize(i);
                this.A03 = size <= this.A01;
                int iMax = 0;
                float f = 0.0f;
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = getChildAt(i3);
                    if (childAt != null && childAt.getVisibility() != 8) {
                        C79703n6 c79703n6 = (C79703n6) childAt.getLayoutParams();
                        if (this.A03 && c79703n6.A02) {
                            measureChildWithMargins(childAt, i, 0, View.MeasureSpec.makeMeasureSpec(0, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), 0);
                        } else {
                            f += ((LinearLayout.LayoutParams) c79703n6).weight;
                            if (((ViewGroup.LayoutParams) c79703n6).height != 0 || ((LinearLayout.LayoutParams) c79703n6).weight <= 0.0f) {
                                measureChildWithMargins(childAt, i, 0, i2, f == 0.0f ? iMax - c79703n6.A00 : 0);
                                measuredHeight = (((childAt.getMeasuredHeight() + iMax) + ((ViewGroup.MarginLayoutParams) c79703n6).topMargin) + ((ViewGroup.MarginLayoutParams) c79703n6).bottomMargin) - c79703n6.A00;
                            } else {
                                measuredHeight = ((ViewGroup.MarginLayoutParams) c79703n6).topMargin + iMax + ((ViewGroup.MarginLayoutParams) c79703n6).bottomMargin;
                            }
                            iMax = Math.max(iMax, measuredHeight);
                        }
                    }
                }
                this.A02 = iMax;
                int paddingTop = ((size - iMax) - getPaddingTop()) - getPaddingBottom();
                if (paddingTop != 0 && f > 0.0f) {
                    int measuredHeight2 = 0;
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt2 = getChildAt(i4);
                        if (childAt2.getVisibility() != 8) {
                            C79703n6 c79703n62 = (C79703n6) childAt2.getLayoutParams();
                            if (!this.A03 || !c79703n62.A02) {
                                float f2 = ((LinearLayout.LayoutParams) c79703n62).weight;
                                if (f2 > 0.0f) {
                                    int i5 = (int) ((paddingTop * f2) / f);
                                    f -= f2;
                                    paddingTop -= i5;
                                    int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + ((ViewGroup.MarginLayoutParams) c79703n62).leftMargin + ((ViewGroup.MarginLayoutParams) c79703n62).rightMargin, ((ViewGroup.LayoutParams) c79703n62).width);
                                    if (((ViewGroup.LayoutParams) c79703n62).height != 0) {
                                        int measuredHeight3 = childAt2.getMeasuredHeight() + i5;
                                        if (measuredHeight3 < 0) {
                                            measuredHeight3 = 0;
                                        }
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight3, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                                    } else {
                                        if (i5 <= 0) {
                                            i5 = 0;
                                        }
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i5, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                                    }
                                    childAt2.measure(childMeasureSpec, iMakeMeasureSpec);
                                    measuredHeight2 += childAt2.getMeasuredHeight();
                                }
                            }
                        }
                    }
                    this.A02 = measuredHeight2;
                }
                setMeasuredDimension(size2, size);
                return;
            }
        }
        Preconditions.checkState(z, str, string);
        throw C0RU.createAndThrow();
    }

    public AdvancedVerticalLinearLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A03 = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A00);
        this.A01 = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.A00 = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C79703n6(layoutParams);
    }

    public AdvancedVerticalLinearLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
