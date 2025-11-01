package com.facebook.messaging.montage.composer.cameracore.view;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165647oU;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC43441vY;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.ECK;

/* loaded from: classes8.dex */
public final class CameraRingView extends View {
    public final int A00;
    public final int A01;
    public final Paint A02;
    public final RectF A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraRingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        TypedArray typedArrayA0I = AbstractC36436HSr.A0I(context, attributeSet, AbstractC43441vY.A0E, i, 0);
        int dimensionPixelSize = typedArrayA0I.getDimensionPixelSize(1, 0);
        int color = typedArrayA0I.getColor(0, -16777216);
        Paint paintA0U = AbstractC36435HSq.A0U();
        this.A02 = paintA0U;
        AbstractC36435HSq.A1Q(paintA0U);
        paintA0U.setStrokeCap(Paint.Cap.BUTT);
        paintA0U.setStrokeWidth(dimensionPixelSize);
        paintA0U.setColor(color);
        typedArrayA0I.recycle();
        this.A03 = AbstractC36435HSq.A0a();
        Resources resources = getResources();
        this.A01 = AbstractC36436HSr.A07(resources);
        this.A00 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19002f);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        canvas.drawOval(this.A03, this.A02);
    }

    public final void setProgress(float f) {
        float f2 = ((1.0f - 1.2f) * f) + 1.2f;
        setScaleX(f2);
        setScaleY(f2);
        setAlpha(0.5f * f);
        float fA0A = AbstractC36435HSq.A0A(this.A00 - r1, f) + this.A01;
        if (fA0A <= 0.0f) {
            throw AnonymousClass001.A0P("Please set a positive thickness");
        }
        this.A02.setStrokeWidth(fA0A);
        float f3 = fA0A / 2.0f;
        this.A03.set(getLeft() + f3, getTop() + f3, getRight() - f3, getBottom() - f3);
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CameraRingView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ CameraRingView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CameraRingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
