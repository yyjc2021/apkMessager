package com.facebook.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Looper;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.facebook.mobileconfig.init.MobileConfigSessionlessInit;
import com.facebook.orca.R$color.C01872;
import com.google.common.base.Preconditions;
import p000X.AbstractC165617oR;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.AbstractC43441vY;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0OO;
import p000X.C18P;
import p000X.C40672JNp;
import p000X.HandlerC37151HjV;

/* loaded from: classes8.dex */
public class CountdownRingContainer extends FrameLayout {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public long A05;
    public Paint A06;
    public Paint A07;
    public Paint A08;
    public RectF A09;
    public C0M4 A0A;
    public C40672JNp A0B;
    public HandlerC37151HjV A0C;
    public boolean A0D;

    public CountdownRingContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        HandlerC37151HjV handlerC37151HjV = new HandlerC37151HjV(Looper.getMainLooper());
        handlerC37151HjV.A00 = AbstractC93734aB.A1C(this);
        this.A0C = handlerC37151HjV;
        this.A0A = AbstractC93744aC.A0H();
        setWillNotDraw(false);
        if (attributeSet == null) {
            this.A00 = (int) (AbstractC165617oR.A00(getResources(), 2.0f) + 0.5d);
            this.A04 = 3000L;
            this.A01 = 0;
            this.A02 = -1;
            this.A03 = context.getColor(C01872._name_removed__res_0x7f180031);
        } else {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, AbstractC43441vY.A0O, 0, 0);
            try {
                this.A00 = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, (int) (AbstractC165617oR.A00(getResources(), 2.0f) + 0.5d));
                this.A04 = typedArrayObtainStyledAttributes.getInt(1, MobileConfigSessionlessInit.SYNC_UPDATE_WAIT_TIME_MS);
                this.A01 = typedArrayObtainStyledAttributes.getColor(0, 0);
                this.A02 = typedArrayObtainStyledAttributes.getColor(2, -1);
                this.A03 = AbstractC36437HSs.A0A(getContext(), typedArrayObtainStyledAttributes, C01872._name_removed__res_0x7f180031, 3);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        this.A06 = AbstractC36435HSq.A0U();
        this.A07 = AbstractC36435HSq.A0U();
        this.A08 = AbstractC36435HSq.A0U();
        Paint paint = this.A06;
        C0OO.A00(paint);
        paint.setColor(this.A01);
        AbstractC36435HSq.A1R(this.A06);
        this.A06.setAntiAlias(true);
        Paint paint2 = this.A07;
        C0OO.A00(paint2);
        paint2.setColor(this.A02);
        this.A07.setStrokeWidth(this.A00);
        Paint paint3 = this.A07;
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        this.A07.setAntiAlias(true);
        Paint paint4 = this.A08;
        C0OO.A00(paint4);
        paint4.setColor(this.A03);
        this.A08.setStrokeWidth(this.A00);
        this.A08.setStyle(style);
        this.A08.setAntiAlias(true);
    }

    private void A00() {
        float f = this.A00 * 0.5f;
        this.A09 = new RectF(f, f, AbstractC36435HSq.A04(this) - f, AbstractC36435HSq.A05(this) - f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1838683910);
        super.onDetachedFromWindow();
        this.A0C.removeMessages(1);
        C0DX.A0C(1691775568, iA06);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float fA04 = AbstractC36435HSq.A04(this) * 0.5f;
        float f = fA04 - this.A00;
        Paint paint = this.A06;
        C0OO.A00(paint);
        canvas.drawCircle(fA04, fA04, f, paint);
        if (this.A09 == null) {
            A00();
        }
        RectF rectF = this.A09;
        Preconditions.checkNotNull(rectF);
        Paint paint2 = this.A07;
        C0OO.A00(paint2);
        canvas.drawArc(rectF, 0.0f, 360.0f, false, paint2);
        if (this.A0D) {
            if (this.A09 == null) {
                A00();
            }
            float fMin = Math.min(360.0f, (360.0f / this.A04) * (C18P.A0D(this.A0A) - this.A05));
            RectF rectF2 = this.A09;
            Preconditions.checkNotNull(rectF2);
            Paint paint3 = this.A08;
            C0OO.A00(paint3);
            canvas.drawArc(rectF2, -90.0f, fMin, false, paint3);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(376365619);
        super.onSizeChanged(i, i2, i3, i4);
        A00();
        C0DX.A0C(-1863972453, iA06);
    }

    public CountdownRingContainer(Context context) {
        this(context, null);
    }
}
