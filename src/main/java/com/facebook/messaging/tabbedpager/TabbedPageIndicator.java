package com.facebook.messaging.tabbedpager;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.facebook.orca.R$color.C01872;
import p000X.AbstractC165617oR;
import p000X.AbstractC22352AkD;
import p000X.AbstractC36437HSs;
import p000X.AbstractC43441vY;
import p000X.C0X5;
import p000X.InterfaceC12370Yv;

/* loaded from: classes8.dex */
public class TabbedPageIndicator extends View implements InterfaceC12370Yv {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public RecyclerView A06;
    public InterfaceC12370Yv A07;
    public ViewPager A08;
    public int A09;
    public final Paint A0A;

    public TabbedPageIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A0A = AbstractC36437HSs.A0T();
        A00(context, attributeSet);
    }

    private void A00(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A0g);
        this.A02 = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.A03 = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
        this.A04 = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
        Context context2 = getContext();
        this.A09 = AbstractC36437HSs.A0A(context2, typedArrayObtainStyledAttributes, C01872._name_removed__res_0x7f180117, 0);
        this.A01 = AbstractC36437HSs.A0A(context2, typedArrayObtainStyledAttributes, C01872._name_removed__res_0x7f180118, 1);
        typedArrayObtainStyledAttributes.recycle();
        AbstractC165617oR.A11(this, this.A09);
        Paint paint = this.A0A;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setColor(this.A01);
    }

    @Override // p000X.InterfaceC12370Yv
    public void CJ4(int i) {
        InterfaceC12370Yv interfaceC12370Yv = this.A07;
        if (interfaceC12370Yv != null) {
            interfaceC12370Yv.CJ4(i);
        }
    }

    @Override // p000X.InterfaceC12370Yv
    public void CJ5(int i, float f, int i2) {
        invalidate();
        this.A05 = i;
        this.A00 = f;
        InterfaceC12370Yv interfaceC12370Yv = this.A07;
        if (interfaceC12370Yv != null) {
            interfaceC12370Yv.CJ5(i, f, i2);
        }
    }

    @Override // p000X.InterfaceC12370Yv
    public void CJ6(int i) {
        InterfaceC12370Yv interfaceC12370Yv = this.A07;
        if (interfaceC12370Yv != null) {
            interfaceC12370Yv.CJ6(i);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float measuredWidth;
        float measuredWidth2;
        C0X5 c0x5A0J;
        C0X5 c0x5A0J2;
        super.onDraw(canvas);
        ViewPager viewPager = this.A08;
        if (viewPager != null) {
            int iA0D = viewPager.A0J().A0D();
            if (iA0D == 0) {
                measuredWidth = 0.0f;
            } else {
                measuredWidth = this.A02;
                if (measuredWidth == 0.0f) {
                    measuredWidth = ((getMeasuredWidth() - this.A03) - this.A04) / iA0D;
                }
            }
            float f = this.A03;
            ViewPager viewPager2 = this.A08;
            float f2 = f + ((((viewPager2 == null || (c0x5A0J2 = viewPager2.A0J()) == null || c0x5A0J2.A0D() == 0) ? 0.0f : this.A00) + this.A05) * measuredWidth);
            RecyclerView recyclerView = this.A06;
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.A0K;
            float fMax = Math.max(f2 - (recyclerView.getChildAt(0) != null ? (r3.getWidth() * linearLayoutManager.A1r()) - r3.getLeft() : 0.0f), this.A03);
            int iA0D2 = this.A08.A0J().A0D();
            if (iA0D2 == 0) {
                measuredWidth2 = 0.0f;
            } else {
                measuredWidth2 = this.A02;
                if (measuredWidth2 == 0.0f) {
                    measuredWidth2 = ((getMeasuredWidth() - this.A03) - this.A04) / iA0D2;
                }
            }
            float f3 = this.A03;
            ViewPager viewPager3 = this.A08;
            float f4 = f3 + ((((viewPager3 == null || (c0x5A0J = viewPager3.A0J()) == null || c0x5A0J.A0D() == 0) ? 0.0f : this.A00) + 1.0f + this.A05) * measuredWidth2);
            RecyclerView recyclerView2 = this.A06;
            LinearLayoutManager linearLayoutManager2 = (LinearLayoutManager) recyclerView2.A0K;
            canvas.drawRect(fMax, 0.0f, Math.min(f4 - (recyclerView2.getChildAt(0) != null ? (r2.getWidth() * linearLayoutManager2.A1r()) - r2.getLeft() : 0.0f), getMeasuredWidth() - this.A04), getMeasuredHeight(), this.A0A);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        setBackgroundDrawable(i == 0 ? AbstractC22352AkD.A06(this.A09) : AbstractC22352AkD.A06(i));
    }

    public TabbedPageIndicator(Context context) {
        super(context);
        this.A0A = AbstractC36437HSs.A0T();
        A00(context, null);
    }

    public TabbedPageIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A0A = AbstractC36437HSs.A0T();
        A00(context, attributeSet);
    }
}
