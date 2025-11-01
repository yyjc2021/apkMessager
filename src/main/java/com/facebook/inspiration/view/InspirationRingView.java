package com.facebook.inspiration.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165647oU;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC43441vY;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.ECK;

/* loaded from: classes8.dex */
public final class InspirationRingView extends View {
    public final Paint A00;
    public final RectF A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InspirationRingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        TypedArray typedArrayA0I = AbstractC36436HSr.A0I(context, attributeSet, AbstractC43441vY.A1e, i, 0);
        int dimensionPixelSize = typedArrayA0I.getDimensionPixelSize(1, 0);
        int color = typedArrayA0I.getColor(0, 0);
        Paint paintA0U = AbstractC36435HSq.A0U();
        this.A00 = paintA0U;
        AbstractC36435HSq.A1Q(paintA0U);
        paintA0U.setStrokeCap(Paint.Cap.BUTT);
        paintA0U.setStrokeWidth(dimensionPixelSize);
        paintA0U.setColor(color);
        typedArrayA0I.recycle();
        this.A01 = AbstractC36435HSq.A0a();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        Paint paint = this.A00;
        if (paint == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        float strokeWidth = paint.getStrokeWidth();
        RectF rectF = this.A01;
        if (rectF == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        float f = strokeWidth / 2.0f;
        rectF.set(getLeft() + f, getTop() + f, getRight() - f, getBottom() - f);
        canvas.drawArc(rectF, 0.0f, 360.0f, false, paint);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InspirationRingView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ InspirationRingView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InspirationRingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
