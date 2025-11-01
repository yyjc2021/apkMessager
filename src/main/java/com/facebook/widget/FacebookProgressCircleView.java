package com.facebook.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import com.facebook.common.dextricks.StringTreeSet;
import p000X.AbstractC43441vY;
import p000X.C41601rw;
import p000X.EnumC41571rt;

/* loaded from: classes4.dex */
public class FacebookProgressCircleView extends View {
    public double A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public LinearGradient A06;
    public Paint A07;
    public RectF A08;
    public boolean A09;
    public int A0A;

    public FacebookProgressCircleView(Context context) {
        super(context);
        this.A00 = 0.0d;
        A00(context, null);
    }

    private final void A00(Context context, AttributeSet attributeSet) {
        int iA03 = C41601rw.A02.A03(getContext(), EnumC41571rt.A29);
        this.A02 = iA03;
        this.A04 = iA03;
        this.A01 = StringTreeSet.OFFSET_BASE_ENCODING;
        this.A03 = 255;
        this.A09 = false;
        Resources resources = getResources();
        this.A0A = (int) Math.ceil(TypedValue.applyDimension(1, 30.0f, resources.getDisplayMetrics()));
        this.A05 = (int) Math.ceil(TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()));
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A0r);
            int color = typedArrayObtainStyledAttributes.getColor(1, this.A02);
            this.A02 = color;
            this.A04 = typedArrayObtainStyledAttributes.getColor(3, color);
            this.A01 = typedArrayObtainStyledAttributes.getInt(0, this.A01);
            this.A03 = typedArrayObtainStyledAttributes.getInt(2, this.A03);
            this.A05 = (int) typedArrayObtainStyledAttributes.getDimension(5, this.A05);
            this.A0A = (int) typedArrayObtainStyledAttributes.getDimension(6, this.A0A);
            this.A09 = typedArrayObtainStyledAttributes.getBoolean(4, this.A09);
            typedArrayObtainStyledAttributes.recycle();
        }
        Paint paint = new Paint();
        this.A07 = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.A07.setAntiAlias(true);
        this.A07.setStrokeWidth(this.A05);
        this.A07.setColor(this.A02);
        float fCeil = (int) Math.ceil(this.A05 / 2.0d);
        float f = this.A0A;
        this.A08 = new RectF(fCeil, fCeil, f, f);
        if (this.A09) {
            A01(this);
        }
    }

    public static void A01(FacebookProgressCircleView facebookProgressCircleView) {
        if (facebookProgressCircleView.A09) {
            int i = facebookProgressCircleView.A02 & 16777215;
            float f = facebookProgressCircleView.A0A;
            float f2 = f / 3.0f;
            float f3 = f / 1.4f;
            facebookProgressCircleView.A06 = new LinearGradient(f2, f2, f3, f3, i | (-16777216), i, Shader.TileMode.CLAMP);
        }
    }

    public double getProgress() {
        return this.A00;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        boolean z;
        float f;
        RectF rectF;
        float f2;
        Paint paint;
        super.onDraw(canvas);
        double d = this.A00;
        float f3 = (((float) d) * 360.0f) / 100.0f;
        if (d > 0.0d) {
            boolean z2 = this.A09;
            Paint paint2 = this.A07;
            if (z2) {
                paint2.setColor(this.A02);
                this.A07.setAlpha(255);
                this.A07.setShader(this.A06);
                z = false;
                canvas.drawArc(this.A08, 270.0f, 90.0f, false, this.A07);
                this.A07.setShader(null);
                if (this.A00 > 90.0d) {
                    this.A07.setAlpha(this.A03);
                    rectF = this.A08;
                    f2 = f3 - 90.0f;
                    paint = this.A07;
                    f = 0.0f;
                }
            } else {
                paint2.setColor(this.A04);
                this.A07.setAlpha(this.A03);
                z = false;
                f = 270.0f;
                rectF = this.A08;
                f2 = f3;
                paint = this.A07;
            }
            canvas.drawArc(rectF, f, f2, z, paint);
        }
        if (this.A00 < 100.0d) {
            this.A07.setColor(this.A02);
            this.A07.setAlpha(this.A01);
            canvas.drawArc(this.A08, f3 + 270.0f, 360.0f - f3, false, this.A07);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3 = (this.A05 / 2) + this.A0A;
        setMeasuredDimension(i3, i3);
    }

    public void setProgress(double d) {
        if (d != this.A00) {
            this.A00 = Math.min(100.0d, Math.max(0.0d, d));
            invalidate();
        }
    }

    public void setSize(int i) {
        this.A0A = i;
        float fCeil = (int) Math.ceil(this.A05 / 2.0d);
        float f = i;
        this.A08 = new RectF(fCeil, fCeil, f, f);
    }

    public FacebookProgressCircleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A00 = 0.0d;
        A00(context, attributeSet);
    }

    public void setProgress(long j) {
        setProgress(j);
    }
}
