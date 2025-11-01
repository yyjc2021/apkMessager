package com.facebook.inspiration.slider.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.SeekBar;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36438HSt;
import p000X.C0AH;
import p000X.C0DX;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C37407Hpz;
import p000X.InterfaceC44509Kxr;
import p000X.K1Y;

/* loaded from: classes8.dex */
public final class InspirationScaleBar extends SeekBar {
    public InterfaceC44509Kxr A00;
    public Function0 A01;
    public float A02;
    public int A03;
    public int A04;
    public final Paint A05;
    public final Paint A06;
    public final Path A07;
    public final SeekBar.OnSeekBarChangeListener A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InspirationScaleBar(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        C18P.A1I(context, attributeSet);
        this.A05 = AbstractC36435HSq.A0U();
        this.A06 = AbstractC36435HSq.A0U();
        this.A07 = AbstractC36435HSq.A0W();
        this.A08 = new K1Y(this, 1);
        A00();
    }

    private final void A00() throws Resources.NotFoundException {
        setProgressDrawable(null);
        setThumb(null);
        setOnSeekBarChangeListener(this.A08);
        Context context = getContext();
        Resources resources = context.getResources();
        int iA09 = AbstractC36436HSr.A09(resources);
        int dimensionPixelSize = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19002f);
        int color = context.getColor(C01872._name_removed__res_0x7f180046);
        setLayerType(1, null);
        Paint paint = this.A05;
        paint.setAntiAlias(true);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        AbstractC36436HSr.A0w(context, paint, C01872._name_removed__res_0x7f1801ff);
        float f = iA09;
        float f2 = dimensionPixelSize;
        paint.setShadowLayer(f, 0.0f, f2, color);
        this.A04 = AbstractC36436HSr.A0A(resources);
        this.A03 = AbstractC36436HSr.A09(resources);
        Paint paint2 = this.A06;
        paint2.setAntiAlias(true);
        paint2.setStyle(style);
        AbstractC36436HSr.A0w(context, paint2, C01872._name_removed__res_0x7f180003);
        paint2.setShadowLayer(f, 0.0f, f2, color);
        float dimensionPixelSize2 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19000d);
        this.A02 = dimensionPixelSize2;
        setThumbOffset((int) dimensionPixelSize2);
        C0AH.A0B(this, new C37407Hpz(this, 3));
    }

    private final void A01(MotionEvent motionEvent) {
        setProgress(getMax() - ((int) AbstractC36436HSr.A04(this, getMax() * motionEvent.getY())));
        onSizeChanged(getWidth(), getHeight(), 0, 0);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        float fA0M = AbstractC36435HSq.A0M(this);
        float fA0F = AbstractC36438HSt.A0F(this) - getThumbOffset();
        float paddingTop = getPaddingTop() + getThumbOffset();
        int i = this.A04 / 2;
        int i2 = this.A03 / 2;
        Path path = this.A07;
        path.reset();
        float f = i;
        path.moveTo(fA0M - f, paddingTop);
        float f2 = i2;
        path.lineTo(fA0M - f2, fA0F);
        path.lineTo(f2 + fA0M, fA0F);
        path.lineTo(f + fA0M, paddingTop);
        path.close();
        canvas.drawPath(path, this.A05);
        canvas.drawCircle(fA0M, paddingTop + ((fA0F - paddingTop) * (1.0f - (getProgress() / 100.0f))), this.A02, this.A06);
        canvas.rotate(-90.0f);
        canvas.translate(-AbstractC36435HSq.A05(this), 0.0f);
        super.onDraw(canvas);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public synchronized void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(-323720609);
        super.onSizeChanged(i2, i, i4, i3);
        C0DX.A0C(-1284208809, iA06);
    }

    @Override // android.widget.AbsSeekBar, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int iA05 = C0DX.A05(281535489);
        boolean z = false;
        C24750yX.A0G(motionEvent, 0);
        if (isEnabled()) {
            int action = motionEvent.getAction();
            z = true;
            if (action == 0) {
                A01(motionEvent);
                InterfaceC44509Kxr interfaceC44509Kxr = this.A00;
                if (interfaceC44509Kxr != null) {
                    interfaceC44509Kxr.CW5();
                }
            } else if (action == 1) {
                A01(motionEvent);
                InterfaceC44509Kxr interfaceC44509Kxr2 = this.A00;
                if (interfaceC44509Kxr2 != null) {
                    getProgress();
                    interfaceC44509Kxr2.C2x();
                }
            } else if (action == 2) {
                A01(motionEvent);
            }
            i = -221814678;
        } else {
            i = 1914594461;
        }
        C0DX.A0B(i, iA05);
        return z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InspirationScaleBar(Context context) throws Resources.NotFoundException {
        super(context);
        C24750yX.A0G(context, 1);
        this.A05 = AbstractC36435HSq.A0U();
        this.A06 = AbstractC36435HSq.A0U();
        this.A07 = AbstractC36435HSq.A0W();
        this.A08 = new K1Y(this, 1);
        A00();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InspirationScaleBar(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        C18P.A1I(context, attributeSet);
        this.A05 = AbstractC36435HSq.A0U();
        this.A06 = AbstractC36435HSq.A0U();
        this.A07 = AbstractC36435HSq.A0W();
        this.A08 = new K1Y(this, 1);
        A00();
    }
}
