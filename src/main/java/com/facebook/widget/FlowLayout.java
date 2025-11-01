package com.facebook.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.Arrays;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36441HSw;
import p000X.AbstractC43441vY;
import p000X.AnonymousClass001;
import p000X.C37242Hlc;

/* loaded from: classes8.dex */
public class FlowLayout extends ViewGroup {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public boolean A07;
    public boolean A08;
    public int[] A09;
    public int[] A0A;

    public FlowLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        AbstractC36441HSw.A0g(this);
        A00(context, attributeSet);
    }

    private void A00(Context context, AttributeSet attributeSet) {
        int i = this.A03;
        this.A0A = new int[i];
        this.A09 = new int[i];
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A1S);
            try {
                this.A01 = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, this.A01);
                this.A04 = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, this.A04);
                this.A08 = typedArrayObtainStyledAttributes.getBoolean(1, this.A08);
                this.A02 = typedArrayObtainStyledAttributes.getInteger(5, this.A02);
                this.A07 = typedArrayObtainStyledAttributes.getBoolean(0, this.A07);
                typedArrayObtainStyledAttributes.recycle();
                typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.gravity});
                this.A00 = typedArrayObtainStyledAttributes.getInteger(0, this.A00);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C37242Hlc;
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        C37242Hlc c37242Hlc = new C37242Hlc(-2, -2);
        c37242Hlc.A00 = 51;
        return c37242Hlc;
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        C37242Hlc c37242Hlc = new C37242Hlc(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.layout_gravity});
        try {
            c37242Hlc.A00 = typedArrayObtainStyledAttributes.getInteger(0, 51);
            return c37242Hlc;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00cc  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth;
        int measuredWidth2;
        int measuredWidth3;
        int i5;
        int i6;
        int paddingTop = getPaddingTop();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        boolean zA1O = AnonymousClass001.A1O(getLayoutDirection());
        int childCount = getChildCount();
        int measuredWidth4 = paddingRight;
        if (zA1O) {
            measuredWidth4 = paddingLeft;
        }
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                C37242Hlc c37242Hlc = (C37242Hlc) childAt.getLayoutParams();
                if (c37242Hlc.A01 != i7) {
                    i7 = c37242Hlc.A01;
                    measuredWidth4 = paddingRight;
                    if (zA1O) {
                        measuredWidth4 = paddingLeft;
                    }
                }
                c37242Hlc.A02 = measuredWidth4;
                int i9 = this.A00 & 7;
                if (i9 != 1) {
                    if (i9 != 3) {
                        if (i9 == 5) {
                            if (zA1O) {
                                measuredWidth = (getMeasuredWidth() - this.A0A[c37242Hlc.A01]) - paddingRight;
                                measuredWidth3 = (measuredWidth - paddingLeft) + measuredWidth4;
                            }
                        }
                        int i10 = this.A00 & 112;
                        int measuredHeight = i10 != 16 ? i10 != 80 ? 0 : ((getMeasuredHeight() - this.A06) - paddingTop) - paddingBottom : ((getMeasuredHeight() - this.A06) / 2) - paddingTop;
                        i5 = c37242Hlc.A00 & 112;
                        if (i5 != 16) {
                            if (i5 == 80) {
                                measuredHeight += this.A09[c37242Hlc.A01] - childAt.getMeasuredHeight();
                            }
                            i6 = 0;
                        } else {
                            i6 = 0;
                            c37242Hlc.A03 = 0;
                            measuredHeight = AbstractC36435HSq.A0G(this.A09[c37242Hlc.A01], childAt.getMeasuredHeight(), measuredHeight);
                        }
                        c37242Hlc.A03 += Math.max(i6, measuredHeight);
                        measuredWidth4 += this.A01 + childAt.getMeasuredWidth();
                        int i11 = c37242Hlc.A02;
                        childAt.layout(i11, c37242Hlc.A03, i11 + childAt.getMeasuredWidth(), c37242Hlc.A03 + childAt.getMeasuredHeight());
                    } else if (!zA1O) {
                        measuredWidth2 = getMeasuredWidth();
                        measuredWidth3 = (measuredWidth2 - measuredWidth4) - childAt.getMeasuredWidth();
                    }
                    c37242Hlc.A02 = measuredWidth4;
                    int i102 = this.A00 & 112;
                    if (i102 != 16) {
                    }
                    i5 = c37242Hlc.A00 & 112;
                    if (i5 != 16) {
                    }
                    c37242Hlc.A03 += Math.max(i6, measuredHeight);
                    measuredWidth4 += this.A01 + childAt.getMeasuredWidth();
                    int i112 = c37242Hlc.A02;
                    childAt.layout(i112, c37242Hlc.A03, i112 + childAt.getMeasuredWidth(), c37242Hlc.A03 + childAt.getMeasuredHeight());
                } else {
                    measuredWidth = (getMeasuredWidth() - this.A0A[c37242Hlc.A01]) / 2;
                    if (!zA1O) {
                        measuredWidth2 = (getMeasuredWidth() - measuredWidth) + paddingLeft;
                        measuredWidth3 = (measuredWidth2 - measuredWidth4) - childAt.getMeasuredWidth();
                    }
                    measuredWidth3 = (measuredWidth - paddingLeft) + measuredWidth4;
                }
                c37242Hlc.A02 = measuredWidth3;
                int i1022 = this.A00 & 112;
                if (i1022 != 16) {
                }
                i5 = c37242Hlc.A00 & 112;
                if (i5 != 16) {
                }
                c37242Hlc.A03 += Math.max(i6, measuredHeight);
                measuredWidth4 += this.A01 + childAt.getMeasuredWidth();
                int i1122 = c37242Hlc.A02;
                childAt.layout(i1122, c37242Hlc.A03, i1122 + childAt.getMeasuredWidth(), c37242Hlc.A03 + childAt.getMeasuredHeight());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0050  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        boolean z;
        int iA0J = AbstractC36438HSt.A0J(this, View.MeasureSpec.getSize(i));
        boolean zA1N = AnonymousClass001.A1N(View.MeasureSpec.getMode(i));
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        this.A05 = 0;
        this.A06 = 0;
        int childCount = getChildCount();
        if (this.A08) {
            int i3 = 0;
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                if (childAt.getVisibility() != 8) {
                    measureChild(childAt, i, i2);
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (measuredWidth > 0 && measuredHeight > 0) {
                        i3 += measuredWidth;
                    }
                }
            }
            z = i3 > iA0J;
        }
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i5 < childCount) {
            View childAt2 = getChildAt(i5);
            if (childAt2.getVisibility() != 8) {
                i6++;
                if (!this.A08) {
                    measureChild(childAt2, i, i2);
                }
                int measuredWidth2 = childAt2.getMeasuredWidth();
                int measuredHeight2 = childAt2.getMeasuredHeight();
                if (measuredWidth2 > 0 && measuredHeight2 > 0) {
                    int i8 = this.A02;
                    if (i8 == -1 || i7 < i8 - 1) {
                        if (z) {
                            if ((i6 > 2 && this.A07) || (zA1N && paddingLeft + measuredWidth2 > iA0J)) {
                                paddingTop += this.A09[i7] + this.A04;
                                paddingLeft = getPaddingLeft();
                                i7++;
                                if (this.A03 <= i7) {
                                    int i9 = i7 + 1;
                                    this.A03 = i9;
                                    int[] iArr = new int[i9];
                                    int[] iArr2 = this.A0A;
                                    System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
                                    this.A0A = iArr;
                                    int[] iArr3 = new int[this.A03];
                                    int[] iArr4 = this.A09;
                                    System.arraycopy(iArr4, 0, iArr3, 0, iArr4.length);
                                    this.A09 = iArr3;
                                }
                            }
                            C37242Hlc c37242Hlc = (C37242Hlc) childAt2.getLayoutParams();
                            c37242Hlc.A03 = paddingTop;
                            c37242Hlc.A01 = i7;
                            int i10 = this.A01;
                            paddingLeft += measuredWidth2 + i10;
                            this.A0A[i7] = (paddingLeft - i10) - getPaddingLeft();
                            this.A05 = Math.max(this.A05, this.A0A[i7]);
                            int[] iArr5 = this.A09;
                            iArr5[i7] = Math.max(iArr5[i7], measuredHeight2);
                        }
                    } else if (z || (i6 <= 2 && this.A07)) {
                        if (i7 == i8) {
                            break;
                        }
                        if (z) {
                        }
                    } else {
                        if (zA1N && paddingLeft + measuredWidth2 > iA0J) {
                            break;
                        }
                        if (i6 > 2) {
                            paddingTop += this.A09[i7] + this.A04;
                            paddingLeft = getPaddingLeft();
                            i7++;
                            if (this.A03 <= i7) {
                            }
                            C37242Hlc c37242Hlc2 = (C37242Hlc) childAt2.getLayoutParams();
                            c37242Hlc2.A03 = paddingTop;
                            c37242Hlc2.A01 = i7;
                            int i102 = this.A01;
                            paddingLeft += measuredWidth2 + i102;
                            this.A0A[i7] = (paddingLeft - i102) - getPaddingLeft();
                            this.A05 = Math.max(this.A05, this.A0A[i7]);
                            int[] iArr52 = this.A09;
                            iArr52[i7] = Math.max(iArr52[i7], measuredHeight2);
                        } else {
                            paddingTop += this.A09[i7] + this.A04;
                            paddingLeft = getPaddingLeft();
                            i7++;
                            if (this.A03 <= i7) {
                            }
                            C37242Hlc c37242Hlc22 = (C37242Hlc) childAt2.getLayoutParams();
                            c37242Hlc22.A03 = paddingTop;
                            c37242Hlc22.A01 = i7;
                            int i1022 = this.A01;
                            paddingLeft += measuredWidth2 + i1022;
                            this.A0A[i7] = (paddingLeft - i1022) - getPaddingLeft();
                            this.A05 = Math.max(this.A05, this.A0A[i7]);
                            int[] iArr522 = this.A09;
                            iArr522[i7] = Math.max(iArr522[i7], measuredHeight2);
                        }
                    }
                }
            }
            i5++;
        }
        if (this.A02 != -1) {
            removeViews(i5, childCount - i5);
        }
        if (i6 == 0) {
            Arrays.fill(this.A09, 0);
            Arrays.fill(this.A0A, 0);
        }
        this.A06 = (this.A09[i7] + paddingTop) - getPaddingTop();
        getPaddingRight();
        setMeasuredDimension(View.resolveSize(this.A05 + getPaddingLeft() + getPaddingRight(), i), View.resolveSize(paddingTop + this.A09[i7] + getPaddingBottom(), i2));
    }

    public FlowLayout(Context context) {
        super(context);
        AbstractC36441HSw.A0g(this);
        A00(context, null);
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        C37242Hlc c37242Hlc = new C37242Hlc(layoutParams.width, layoutParams.height);
        c37242Hlc.A00 = 51;
        return c37242Hlc;
    }

    public FlowLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC36441HSw.A0g(this);
        A00(context, attributeSet);
    }
}
