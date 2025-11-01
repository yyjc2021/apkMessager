package com.facebook.smartcapture.components;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.orca.R$dimen.C01882;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.RunnableC42965KSr;

/* loaded from: classes8.dex */
public final class RectDetectionVisualizerView extends View {
    public Handler A00;
    public int[] A01;
    public int[] A02;
    public final Paint A03;
    public final Path A04;
    public final Path A05;
    public final Paint A06;
    public final Paint A07;
    public final Runnable A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RectDetectionVisualizerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A04 = AbstractC36435HSq.A0W();
        this.A05 = AbstractC36435HSq.A0W();
        Paint paintA0U = AbstractC36435HSq.A0U();
        AbstractC36435HSq.A1R(paintA0U);
        A00(paintA0U);
        this.A07 = paintA0U;
        Paint paintA0U2 = AbstractC36435HSq.A0U();
        AbstractC36435HSq.A1Q(paintA0U2);
        paintA0U2.setStrokeWidth(getResources().getDimension(C01882._name_removed__res_0x7f190008));
        A00(paintA0U2);
        this.A06 = paintA0U2;
        Paint paintA0U3 = AbstractC36435HSq.A0U();
        AbstractC36435HSq.A1R(paintA0U3);
        A00(paintA0U3);
        this.A03 = paintA0U3;
        this.A08 = new RunnableC42965KSr(this);
    }

    private final void A00(Paint paint) {
        paint.setColor(0);
        paint.setDither(true);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setPathEffect(new CornerPathEffect(AbstractC36436HSr.A01(getResources())));
        paint.setAntiAlias(true);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-1497981615);
        super.onAttachedToWindow();
        Handler handler = new Handler();
        handler.post(this.A08);
        this.A00 = handler;
        C0DX.A0C(-428774044, iA06);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-237318060);
        super.onDetachedFromWindow();
        Handler handler = this.A00;
        if (handler != null) {
            handler.removeCallbacks(this.A08);
        }
        this.A00 = null;
        C0DX.A0C(-455829498, iA06);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
    }

    public final void setColor(int i, boolean z) {
        this.A02 = new int[]{Color.red(i), Color.green(i), Color.blue(i)};
        postInvalidate();
    }

    public final void setProgress(int i) {
        postInvalidate();
    }
}
