package com.facebook.payments.auth.dynamicdescriptor.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165647oU;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36438HSt;
import p000X.AbstractC43441vY;
import p000X.C24750yX;
import p000X.ECK;

/* loaded from: classes8.dex */
public final class StepProgressIndicator extends View {
    public int A00;
    public int A01;
    public final Paint A02;
    public final float A03;
    public final Path A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepProgressIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A02 = AbstractC36435HSq.A0V(1);
        this.A04 = AbstractC36435HSq.A0W();
        float dimensionPixelSize = getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19002f);
        TypedArray typedArrayA0I = AbstractC36436HSr.A0I(context, attributeSet, AbstractC43441vY.A2I, i, 0);
        this.A02.setColor(typedArrayA0I.getColor(1, -16226561));
        invalidate();
        float f = typedArrayA0I.getFloat(0, dimensionPixelSize);
        this.A03 = f;
        GradientDrawable gradientDrawableA0c = AbstractC36435HSq.A0c();
        gradientDrawableA0c.setColor(typedArrayA0I.getColor(2, 419430400));
        gradientDrawableA0c.setCornerRadius(f);
        setBackground(gradientDrawableA0c);
        typedArrayA0I.recycle();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        int i = this.A01;
        if (i > 0) {
            if (this.A00 > i) {
                this.A00 = i;
                invalidate();
                return;
            }
            float width = ((getWidth() - r2) - getPaddingRight()) / (this.A01 * 1.0f);
            float paddingLeft = getPaddingLeft();
            float paddingTop = getPaddingTop();
            float fA0F = AbstractC36438HSt.A0F(this);
            Path path = this.A04;
            path.reset();
            RectF rectFA0b = AbstractC36435HSq.A0b(paddingLeft, paddingTop, (width * this.A00) + paddingLeft, fA0F);
            float f = this.A03;
            path.addRoundRect(rectFA0b, f, f, Path.Direction.CW);
            canvas.drawPath(path, this.A02);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StepProgressIndicator(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ StepProgressIndicator(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StepProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
