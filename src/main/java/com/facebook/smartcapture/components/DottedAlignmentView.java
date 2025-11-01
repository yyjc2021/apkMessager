package com.facebook.smartcapture.components;

import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC41984JtF;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.C36458HTw;

/* loaded from: classes8.dex */
public final class DottedAlignmentView extends View {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public ValueAnimator A05;
    public Bitmap A06;
    public float A07;
    public final float A08;
    public final float A09;
    public final float A0A;
    public final Paint A0B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DottedAlignmentView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        Paint paintA0V = AbstractC36435HSq.A0V(1);
        this.A0B = paintA0V;
        paintA0V.setColor(AbstractC41984JtF.A01(context, R.attr._name_removed__res_0x7f040b77));
        Resources resources = getResources();
        float dimension = resources.getDimension(C01882._name_removed__res_0x7f190004);
        this.A09 = dimension;
        this.A0A = dimension / 2.0f;
        this.A08 = AbstractC36436HSr.A01(resources);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        int height = (int) this.A07;
        int i = this.A04;
        for (int i2 = 0; i2 < i; i2++) {
            Paint paint = this.A0B;
            int i3 = this.A02;
            if (i3 <= i2) {
                i3 += this.A04;
            }
            int i4 = i3 - i2;
            paint.setAlpha(i4 >= this.A04 / 2 ? StringTreeSet.OFFSET_BASE_ENCODING : 255 - ((int) (i4 * this.A00)));
            Bitmap bitmap = this.A06;
            if (bitmap != null) {
                canvas.drawBitmap(bitmap, 0.0f, height, paint);
                height += bitmap.getHeight();
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(715410182);
        super.onSizeChanged(i, i2, i3, i4);
        float f = this.A09;
        float f2 = this.A08;
        float f3 = f + (2.0f * f2);
        int i5 = (int) f3;
        int i6 = i / i5;
        this.A03 = i6;
        int i7 = i2 / i5;
        this.A04 = i7;
        float f4 = i7;
        this.A00 = 127.5f / (f4 / 2.0f);
        this.A01 = (i - (i6 * f3)) / 2.0f;
        this.A07 = (i2 - (f4 * f3)) / 2.0f;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i5, Bitmap.Config.ARGB_8888);
        C24750yX.A0C(bitmapCreateBitmap);
        Canvas canvasA0S = AbstractC36435HSq.A0S(bitmapCreateBitmap);
        this.A06 = bitmapCreateBitmap;
        float f5 = this.A01 + f2;
        float f6 = this.A0A;
        float f7 = f5 + f6;
        float f8 = f2 + f6;
        Paint paintA0V = AbstractC36435HSq.A0V(1);
        paintA0V.setColor(-1);
        int i8 = this.A03;
        for (int i9 = 0; i9 < i8; i9++) {
            canvasA0S.drawCircle(f7, f8, f6, paintA0V);
            f7 += f3;
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setRepeatMode(1);
        valueAnimator.setRepeatCount(-1);
        valueAnimator.setDuration(700L);
        valueAnimator.setValues(PropertyValuesHolder.ofInt("animation_property", 0, this.A04 + 1));
        C36458HTw.A03(valueAnimator, this, 43);
        this.A05 = valueAnimator;
        C0DX.A0C(-2002386928, iA06);
    }
}
