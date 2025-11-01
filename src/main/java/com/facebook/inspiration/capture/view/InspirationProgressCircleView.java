package com.facebook.inspiration.capture.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.orca.R$color.C01872;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165647oU;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36438HSt;
import p000X.AbstractC43441vY;
import p000X.AnonymousClass001;
import p000X.C0CS;
import p000X.C0DX;
import p000X.C24750yX;

/* loaded from: classes8.dex */
public final class InspirationProgressCircleView extends View {
    public float A00;
    public int A01;
    public float A02;
    public int A03;
    public Paint A04;
    public Paint A05;
    public final RectF A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InspirationProgressCircleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A06 = AbstractC36435HSq.A0a();
        TypedArray typedArrayA0H = AbstractC36436HSr.A0H(context, attributeSet, AbstractC43441vY.A1d);
        this.A00 = typedArrayA0H.getDimensionPixelSize(2, C0CS.A00(context, 2.0f));
        this.A03 = typedArrayA0H.getColor(0, C01872._name_removed__res_0x7f180003);
        this.A01 = typedArrayA0H.getColor(1, C01872._name_removed__res_0x7f1801b0);
        typedArrayA0H.recycle();
        A00(this);
    }

    public static final void A00(InspirationProgressCircleView inspirationProgressCircleView) {
        int i = inspirationProgressCircleView.A03;
        Paint paintA0U = AbstractC36435HSq.A0U();
        paintA0U.setColor(i);
        float f = inspirationProgressCircleView.A00;
        paintA0U.setStrokeWidth(f);
        Paint.Style style = Paint.Style.STROKE;
        paintA0U.setStyle(style);
        paintA0U.setAntiAlias(true);
        inspirationProgressCircleView.A04 = paintA0U;
        int i2 = inspirationProgressCircleView.A01;
        Paint paintA0U2 = AbstractC36435HSq.A0U();
        paintA0U2.setColor(i2);
        paintA0U2.setStrokeWidth(f);
        paintA0U2.setStyle(style);
        paintA0U2.setAntiAlias(true);
        paintA0U2.setStrokeCap(Paint.Cap.ROUND);
        inspirationProgressCircleView.A05 = paintA0U2;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        RectF rectF = this.A06;
        Paint paint = this.A04;
        if (paint == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        canvas.drawArc(rectF, 0.0f, 360.0f, false, paint);
        float f = this.A02;
        float f2 = 360.0f * f;
        if (f > 0.0f) {
            Paint paint2 = this.A05;
            if (paint2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            canvas.drawArc(rectF, 270.0f, f2, false, paint2);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(-1527114798);
        super.onSizeChanged(i, i2, i3, i4);
        float f = this.A00 / 2.0f;
        AbstractC36438HSt.A15(this.A06, AbstractC36435HSq.A04(this) / 2.0f, (AbstractC36438HSt.A0C(this) / 2.0f) - f, AbstractC36436HSr.A02(this));
        C0DX.A0C(806455538, iA06);
    }

    public final void setProgress(float f) {
        float f2 = this.A02;
        if (f2 > 1.0f) {
            f = 1.0f;
        } else if (f2 < 0.0f) {
            f = 0.0f;
        }
        this.A02 = f;
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InspirationProgressCircleView(Context context) {
        this(context, null);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ InspirationProgressCircleView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i));
    }
}
