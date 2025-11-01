package com.facebook.messaging.avatar.avatarprofile.camera.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165647oU;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22360AkL;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.C24750yX;
import p000X.C2CI;
import p000X.C2D2;
import p000X.C4KU;
import p000X.ECK;

/* loaded from: classes8.dex */
public final class CircleMaskDrawable extends FrameLayout {
    public C2D2 A00;
    public final float A01;
    public final C4KU A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircleMaskDrawable(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A02 = C2CI.A00().A05();
        this.A01 = TypedValue.applyDimension(1, 16.0f, AbstractC36437HSs.A0X(this));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.dispatchDraw(canvas);
        C2D2 c2d2A03 = this.A00;
        if (c2d2A03 == null) {
            c2d2A03 = this.A02.A03(getWidth(), getHeight());
            Canvas canvasA0D = AbstractC22360AkL.A0D(c2d2A03);
            RectF rectF = new RectF(0.0f, 0.0f, AbstractC36435HSq.A04(this), AbstractC36435HSq.A05(this));
            Paint paintA0T = AbstractC36437HSs.A0T();
            paintA0T.setColor(-16777216);
            paintA0T.setAlpha(128);
            canvasA0D.drawRect(rectF, paintA0T);
            paintA0T.setColor(0);
            AbstractC36437HSs.A1E(paintA0T, PorterDuff.Mode.SRC_OUT);
            canvasA0D.drawCircle(AbstractC36435HSq.A0M(this), getHeight() / 2, (AbstractC36438HSt.A0C(this) / 2) - this.A01, paintA0T);
            this.A00 = c2d2A03;
        }
        canvas.drawBitmap(AbstractC22353AkE.A0D(c2d2A03), 0.0f, 0.0f, (Paint) null);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.A00 = null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CircleMaskDrawable(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ CircleMaskDrawable(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CircleMaskDrawable(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
