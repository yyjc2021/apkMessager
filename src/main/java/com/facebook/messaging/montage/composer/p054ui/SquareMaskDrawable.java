package com.facebook.messaging.montage.composer.p054ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165647oU;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22360AkL;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.C09670Ly;
import p000X.C24750yX;
import p000X.C2CI;
import p000X.C2D2;
import p000X.C4KU;
import p000X.ECK;

/* loaded from: classes8.dex */
public final class SquareMaskDrawable extends FrameLayout {
    public C2D2 A00;
    public final C4KU A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SquareMaskDrawable(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A01 = C2CI.A00().A05();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.dispatchDraw(canvas);
        C2D2 c2d2A03 = this.A00;
        if (c2d2A03 == null) {
            c2d2A03 = this.A01.A03(getWidth(), getHeight());
            Canvas canvasA0D = AbstractC22360AkL.A0D(c2d2A03);
            RectF rectF = new RectF(0.0f, 0.0f, AbstractC36435HSq.A04(this), AbstractC36435HSq.A05(this));
            Paint paintA0V = AbstractC36435HSq.A0V(1);
            canvasA0D.drawRect(rectF, paintA0V);
            paintA0V.setColor(0);
            AbstractC36437HSs.A1E(paintA0V, PorterDuff.Mode.SRC_OUT);
            Paint paintA0V2 = AbstractC36435HSq.A0V(1);
            paintA0V2.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, 225.0f, new int[]{Color.argb(C09670Ly.A01(178.5f), 0, 0, 0), Color.argb(0, 0, 0, 0)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            canvasA0D.drawRect(rectF, paintA0V2);
            float width = getWidth() / 2;
            float height = getHeight() / 2;
            float fA04 = AbstractC36435HSq.A04(this) * 0.73f;
            float f = fA04 / 2.0f;
            float f2 = width - f;
            float f3 = height - f;
            RectF rectFA0b = AbstractC36435HSq.A0b(f2, f3, f2 + fA04, f3 + fA04);
            Paint paintA0V3 = AbstractC36435HSq.A0V(1);
            AbstractC36437HSs.A17(Color.argb(C09670Ly.A01(127.5f), 0, 0, 0), paintA0V3);
            paintA0V3.setStrokeWidth(2.0f);
            float f4 = fA04 * 0.1f;
            canvasA0D.drawRoundRect(rectFA0b, f4, f4, paintA0V);
            canvasA0D.drawRoundRect(rectFA0b, f4, f4, paintA0V3);
            this.A00 = c2d2A03;
        }
        c2d2A03.A09();
        Paint paintA0T = AbstractC36437HSs.A0T();
        paintA0T.setColor(Color.argb(C09670Ly.A01(140.25f), 0, 0, 0));
        canvas.drawBitmap(AbstractC22353AkE.A0D(c2d2A03), 0.0f, 0.0f, paintA0T);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.A00 = null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SquareMaskDrawable(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ SquareMaskDrawable(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SquareMaskDrawable(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
