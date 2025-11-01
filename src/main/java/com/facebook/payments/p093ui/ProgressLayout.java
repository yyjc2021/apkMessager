package com.facebook.payments.p093ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.orca.R$color.C01872;
import com.facebook.tigon.tigonhuc.HucClient;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC43441vY;
import p000X.C0DX;
import p000X.C37098HiV;
import p000X.HTS;

/* loaded from: classes8.dex */
public class ProgressLayout extends HTS {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public final C37098HiV A07;

    public ProgressLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A07 = new C37098HiV();
        this.A00 = AbstractC36437HSs.A0X(this).density;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A1z, i, 0);
        this.A03 = (int) typedArrayObtainStyledAttributes.getDimension(2, this.A00 * 16.0f);
        this.A04 = (int) typedArrayObtainStyledAttributes.getDimension(3, this.A00 * 4.0f);
        this.A05 = (int) typedArrayObtainStyledAttributes.getDimension(4, this.A00 * 16.0f);
        Context context2 = getContext();
        this.A02 = AbstractC36437HSs.A0A(context2, typedArrayObtainStyledAttributes, C01872._name_removed__res_0x7f180001, 1);
        this.A01 = AbstractC36437HSs.A0A(context2, typedArrayObtainStyledAttributes, C01872._name_removed__res_0x7f180186, 0);
        C37098HiV c37098HiV = this.A07;
        int i2 = this.A05;
        if (c37098HiV.A01 != i2) {
            c37098HiV.A01 = i2;
            c37098HiV.invalidateSelf();
        }
        if (!c37098HiV.A05) {
            c37098HiV.A05 = true;
            c37098HiV.invalidateSelf();
        }
        int i3 = this.A05 / 2;
        if (c37098HiV.A04 != i3) {
            c37098HiV.A04 = i3;
            c37098HiV.invalidateSelf();
        }
        int i4 = this.A02;
        if (c37098HiV.A02 != i4) {
            c37098HiV.A02 = i4;
            c37098HiV.invalidateSelf();
        }
        int i5 = this.A01;
        if (c37098HiV.A00 != i5) {
            c37098HiV.A00 = i5;
            c37098HiV.invalidateSelf();
        }
        if (c37098HiV.A03 != 0) {
            c37098HiV.A03 = 0;
            c37098HiV.invalidateSelf();
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // p000X.HTS, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.A07.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(1835685503);
        ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(view);
        view.measure(ViewGroup.getChildMeasureSpec(i, AbstractC36437HSs.A0H(marginLayoutParamsA0i, i2), ((ViewGroup.LayoutParams) marginLayoutParamsA0i).width), ViewGroup.getChildMeasureSpec(i3, AbstractC36437HSs.A0G(marginLayoutParamsA0i, i4), ((ViewGroup.LayoutParams) marginLayoutParamsA0i).height));
        C0DX.A0C(-710184826, iA06);
    }

    @Override // p000X.HTS, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.A05;
        int i6 = this.A03;
        int paddingTop = getPaddingTop() + this.A04;
        int paddingLeft = getPaddingLeft() + i6;
        int paddingLeft2 = getPaddingLeft() + i5 + (i6 * 2);
        int paddingTop2 = getPaddingTop();
        this.A07.setBounds(paddingLeft, paddingTop, i5 + paddingLeft, this.A06 + paddingTop);
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(childAt);
                int marginStart = marginLayoutParamsA0i.getMarginStart();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i8 = marginStart + paddingLeft2;
                int i9 = paddingTop2 + marginLayoutParamsA0i.topMargin;
                childAt.layout(i8, i9, measuredWidth + i8, i9 + measuredHeight);
                paddingTop2 = i9 + measuredHeight + marginLayoutParamsA0i.bottomMargin;
            }
        }
    }

    @Override // p000X.HTS, android.view.View
    public void onMeasure(int i, int i2) {
        int iA0D = AbstractC36438HSt.A0D(this);
        int iA0H = AbstractC36438HSt.A0H(this);
        int i3 = iA0D + this.A05 + (this.A03 * 2);
        int iA07 = AbstractC36438HSt.A07(i, i3);
        int iA072 = AbstractC36438HSt.A07(i2, iA0H);
        int childCount = getChildCount();
        int iA0E = 0;
        int iA0O = 0;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(childAt);
                int i5 = marginLayoutParamsA0i.leftMargin + marginLayoutParamsA0i.rightMargin;
                int i6 = marginLayoutParamsA0i.topMargin + marginLayoutParamsA0i.bottomMargin;
                measureChildWithMargins(childAt, iA07, 0, iA072, 0);
                iA0E = AbstractC36435HSq.A0E(childAt.getMeasuredWidth(), i5, iA0E);
                iA0O += AbstractC36435HSq.A0O(childAt, i6);
            }
        }
        int iMax = Math.max(0, iA0E);
        int iMax2 = Math.max(0, iA0O) + iA0H;
        int iMax3 = Math.max(iMax + i3, getSuggestedMinimumWidth());
        int iMax4 = Math.max(iMax2, getSuggestedMinimumHeight());
        this.A06 = iMax4 - (this.A04 * 2);
        setMeasuredDimension(View.resolveSize(iMax3, i), View.resolveSize(iMax4, i2));
    }

    public void setProgress(int i) {
        this.A07.setLevel((Math.min(getChildCount(), i) * HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS) / getChildCount());
        invalidate();
    }

    public ProgressLayout(Context context) {
        this(context, null);
    }

    public ProgressLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
