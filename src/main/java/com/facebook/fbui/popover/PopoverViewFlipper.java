package com.facebook.fbui.popover;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.orca.R;
import p000X.AbstractC272018e;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C113465Tw;
import p000X.C113475Ty;
import p000X.C271818c;
import p000X.C39029If1;
import p000X.C39050IfM;
import p000X.C42378K5g;
import p000X.C865641e;
import p000X.InterfaceC44427KwV;
import p000X.InterfaceC44549KyV;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class PopoverViewFlipper extends FrameLayout {
    public static final C865641e A0B = C865641e.A02(15.0d, 5.0d);
    public static final C865641e A0C = C865641e.A01();
    public int A00;
    public Drawable A01;
    public Drawable A02;
    public InterfaceC44427KwV A03;
    public InterfaceC44549KyV A04;
    public C0M4 A05;
    public Integer A06;
    public Integer A07;
    public C39050IfM A08;
    public C113475Ty A09;
    public C113465Tw A0A;

    public PopoverViewFlipper(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A00 = 0;
        A00();
    }

    private void A00() {
        C113465Tw c113465Tw = (C113465Tw) AbstractC272018e.A05(49282);
        C271818c c271818cA00 = C271818c.A00(114840);
        this.A0A = c113465Tw;
        this.A05 = c271818cA00;
        Integer num = C0RG.A00;
        this.A07 = num;
        C113475Ty c113475Ty = new C113475Ty(c113465Tw);
        c113475Ty.A09(A0B);
        c113475Ty.A0A(new C39029If1(this));
        c113475Ty.A06(0.0d);
        c113475Ty.A07(0.0d);
        c113475Ty.A02();
        C42378K5g c42378K5g = new C42378K5g();
        c42378K5g.A00 = c113475Ty;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = c42378K5g;
        this.A08 = new C39050IfM(this);
        C113475Ty c113475Ty2 = new C113475Ty(this.A0A);
        c113475Ty2.A09(A0C);
        c113475Ty2.A05 = true;
        c113475Ty2.A06(0.0d);
        c113475Ty2.A07(0.0d);
        c113475Ty2.A02();
        this.A09 = c113475Ty2;
        c113475Ty2.A0A(this.A08);
        this.A06 = num;
        Context context = getContext();
        Resources.Theme theme = context.getTheme();
        TypedValue typedValueA0g = AbstractC36435HSq.A0g();
        theme.resolveAttribute(R.attr._name_removed__res_0x7f040abf, typedValueA0g, true);
        int i = typedValueA0g.resourceId;
        if (i > 0) {
            this.A01 = context.getDrawable(i);
        } else {
            this.A01 = null;
        }
        theme.resolveAttribute(R.attr._name_removed__res_0x7f040ac0, typedValueA0g, true);
        int i2 = typedValueA0g.resourceId;
        if (i2 > 0) {
            this.A02 = context.getDrawable(i2);
        } else {
            this.A02 = null;
        }
        setWillNotDraw(false);
    }

    public static void A01(View view, View view2, PopoverViewFlipper popoverViewFlipper) {
        if (popoverViewFlipper.A07 == C0RG.A00) {
            view.setVisibility(8);
            view2.setVisibility(0);
            popoverViewFlipper.requestLayout();
        } else {
            popoverViewFlipper.A09.A06(0.0d);
            C39050IfM c39050IfM = popoverViewFlipper.A08;
            c39050IfM.A05 = view;
            c39050IfM.A04 = view2;
            popoverViewFlipper.A09.A04();
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        if (getChildCount() != 1) {
            view.setVisibility(8);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(1017053284);
        super.onAttachedToWindow();
        this.A04.CUI(this);
        C0DX.A0C(-356898874, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1433774556);
        super.onDetachedFromWindow();
        this.A09.A08.A01();
        C0DX.A0C(1317722678, iA06);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Drawable drawable;
        if (this.A06 != C0RG.A00) {
            canvas.save();
            Integer num = this.A06;
            if (num != C0RG.A01) {
                if (num == C0RG.A0C) {
                    drawable = this.A02;
                }
                canvas.restore();
            }
            drawable = this.A01;
            if (drawable != null) {
                drawable.draw(canvas);
            }
            canvas.restore();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        View childAt;
        super.onMeasure(i, i2);
        if (!this.A09.A0C() || (childAt = getChildAt(this.A00)) == null) {
            return;
        }
        setMeasuredDimension(Math.min(childAt.getMeasuredWidth(), AbstractC36437HSs.A0X(this).widthPixels) + getPaddingLeft() + getPaddingRight(), childAt.getMeasuredHeight() + getPaddingBottom() + getPaddingTop());
    }

    public PopoverViewFlipper(Context context) {
        super(context);
        this.A00 = 0;
        A00();
    }

    public PopoverViewFlipper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A00 = 0;
        A00();
    }
}
