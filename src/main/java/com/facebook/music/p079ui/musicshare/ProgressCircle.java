package com.facebook.music.p079ui.musicshare;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.orca.R$dimen.C01882;
import p000X.AbstractC36435HSq;
import p000X.C24750yX;

/* loaded from: classes8.dex */
public final class ProgressCircle extends View {
    public float A00;
    public Paint A01;
    public RectF A02;

    public ProgressCircle(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00();
    }

    private final void A00() {
        Resources resources = getResources();
        A01(-1, resources.getDimension(2132344911), resources.getDimension(C01882._name_removed__res_0x7f190027));
    }

    public final void A01(int i, float f, float f2) {
        Paint paintA0U = AbstractC36435HSq.A0U();
        this.A01 = paintA0U;
        paintA0U.setAntiAlias(true);
        Paint paint = this.A01;
        C24750yX.A0F(paint);
        AbstractC36435HSq.A1Q(paint);
        Paint paint2 = this.A01;
        C24750yX.A0F(paint2);
        paint2.setStrokeWidth(f);
        Paint paint3 = this.A01;
        C24750yX.A0F(paint3);
        paint3.setColor(i);
        float f3 = f / 2.0f;
        float f4 = ((3.0f * f) / 2.0f) + (f2 - (2.0f * f));
        this.A02 = new RectF(f3, f3, f4, f4);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        if (this.A00 != 360.0f) {
            RectF rectF = this.A02;
            C24750yX.A0F(rectF);
            float f = this.A00;
            Paint paint = this.A01;
            C24750yX.A0F(paint);
            canvas.drawArc(rectF, 270.0f, f, false, paint);
        }
    }

    public ProgressCircle(Context context) {
        super(context);
        A00();
    }

    public ProgressCircle(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }
}
