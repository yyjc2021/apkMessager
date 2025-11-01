package com.facebook.smartcapture.p109ui.view;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import java.util.Arrays;
import p000X.AbstractC165617oR;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC41984JtF;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.C37203HkL;

/* loaded from: classes8.dex */
public final class FaceCaptureProgressView extends FrameLayout {
    public static final Property A0J = new C37203HkL(Float.TYPE, 8);
    public static final int[] A0K;
    public float A00;
    public ObjectAnimator A01;
    public boolean A02;
    public boolean A03;
    public float A04;
    public float A05;
    public int A06;
    public Bitmap A07;
    public final Paint A08;
    public final float[] A09;
    public final float[] A0A;
    public final float[] A0B;
    public final Paint A0C;
    public final Paint A0D;
    public final Paint A0E;
    public final Paint A0F;
    public final Paint A0G;
    public final Paint A0H;
    public final RectF A0I;

    static {
        int[] iArr = new int[4];
        A0K = iArr;
        iArr[0] = 139;
        int i = 1;
        do {
            iArr[i] = iArr[i - 1] + 83 + 7;
            i++;
        } while (i < 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaceCaptureProgressView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A0G = AbstractC36435HSq.A0V(1);
        this.A0E = AbstractC36435HSq.A0V(1);
        this.A0F = AbstractC36435HSq.A0V(1);
        this.A0C = AbstractC36435HSq.A0V(1);
        this.A0H = AbstractC36435HSq.A0V(1);
        this.A0D = AbstractC36435HSq.A0V(1);
        this.A08 = AbstractC36435HSq.A0V(1);
        this.A0I = AbstractC36435HSq.A0a();
        this.A09 = new float[4];
        this.A0B = new float[4];
        this.A0A = new float[4];
        A01(context);
    }

    private final void A00(int i, Paint paint) {
        paint.setFlags(1);
        AbstractC36437HSs.A17(i, paint);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(this.A05);
    }

    private final void A01(Context context) throws Resources.NotFoundException {
        AbstractC36437HSs.A1E(this.A0E, PorterDuff.Mode.CLEAR);
        this.A06 = AbstractC41984JtF.A01(context, R.attr._name_removed__res_0x7f040ba2);
        this.A0G.setColor(context.getResources().getColor(C01872._name_removed__res_0x7f180395, context.getTheme()));
        this.A05 = context.getResources().getDimension(C01882._name_removed__res_0x7f190004);
        Context context2 = getContext();
        this.A04 = AbstractC36436HSr.A01(context2.getResources());
        A00(AbstractC41984JtF.A01(context, R.attr._name_removed__res_0x7f040be6), this.A0F);
        A00(AbstractC41984JtF.A01(context, R.attr._name_removed__res_0x7f040be0), this.A0C);
        A00(AbstractC41984JtF.A01(context, R.attr._name_removed__res_0x7f040be8), this.A0H);
        A00(AbstractC41984JtF.A01(context, R.attr._name_removed__res_0x7f040be4), this.A0D);
        A00(AbstractC41984JtF.A01(context, R.attr._name_removed__res_0x7f040be5), this.A08);
        AbstractC165617oR.A11(this, AbstractC41984JtF.A01(context2, R.attr._name_removed__res_0x7f040bdf));
    }

    private final void A02(Canvas canvas, Paint paint, float[] fArr) {
        int[] iArr = A0K;
        int i = 0;
        do {
            if (fArr != null) {
                AbstractC36435HSq.A1P(fArr[i] * 255.0f, this.A00, paint);
            }
            canvas.drawArc(this.A0I, iArr[i], 83.0f, false, paint);
            i++;
            if (i >= 4) {
                return;
            }
        } while (i != 3);
    }

    public final void A03() {
        Arrays.fill(this.A09, 0.0f);
        Arrays.fill(this.A0B, 0.0f);
        Arrays.fill(this.A0A, 0.0f);
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.dispatchDraw(canvas);
        Bitmap bitmap = this.A07;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
        float fA04 = AbstractC36435HSq.A04(this);
        float fA05 = AbstractC36435HSq.A05(this);
        float f = this.A05 / 2.0f;
        RectF rectF = this.A0I;
        rectF.set(f, f, fA04 - f, fA05 - f);
        if (this.A02) {
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), AbstractC36438HSt.A06(rectF), this.A08);
            return;
        }
        if (this.A03) {
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), AbstractC36438HSt.A06(rectF) - (this.A04 + this.A05), this.A0G);
        }
        A02(canvas, this.A0F, null);
        A02(canvas, this.A0C, this.A09);
        A02(canvas, this.A0D, this.A0A);
        int[] iArr = A0K;
        int i = 0;
        do {
            float f2 = this.A0B[i];
            if (f2 != 0.0f) {
                float f3 = 83.0f * f2;
                Paint paint = this.A0H;
                AbstractC36435HSq.A1P(this.A00, 255.0f, paint);
                canvas.drawArc(rectF, (iArr[i] + 41.5f) - (f3 / 2.0f), f3, false, paint);
            }
            i++;
        } while (i < 4);
    }

    public final float getDrawingAlpha() {
        return this.A00;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode == 0) {
            size = mode2 == 0 ? (int) (AbstractC36438HSt.A05(getContext()) * 320.0f) : size2;
        } else if (mode2 != 0) {
            size = Math.min(size, size2);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(size, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(-1644439632);
        if (i > 0 && i2 > 0 && (i != i3 || i2 != i4)) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            this.A07 = bitmapCreateBitmap;
            float f = this.A04 + this.A05;
            float f2 = i * 0.5f;
            float f3 = i2 * 0.5f;
            float fMin = Math.min(f2 - f, f3 - f);
            bitmapCreateBitmap.eraseColor(0);
            Canvas canvasA0S = AbstractC36435HSq.A0S(bitmapCreateBitmap);
            canvasA0S.drawColor(this.A06);
            canvasA0S.drawCircle(f2, f3, fMin, this.A0E);
        }
        super.onSizeChanged(i, i2, i3, i4);
        C0DX.A0C(1582408847, iA06);
    }

    public final void setDrawingAlpha(float f) {
        this.A00 = f;
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FaceCaptureProgressView(Context context) {
        this(context, null, 0, 0);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaceCaptureProgressView(Context context, AttributeSet attributeSet, int i, int i2) throws Resources.NotFoundException {
        super(context, attributeSet, i, i2);
        C24750yX.A0G(context, 1);
        this.A0G = AbstractC36435HSq.A0V(1);
        this.A0E = AbstractC36435HSq.A0V(1);
        this.A0F = AbstractC36435HSq.A0V(1);
        this.A0C = AbstractC36435HSq.A0V(1);
        this.A0H = AbstractC36435HSq.A0V(1);
        this.A0D = AbstractC36435HSq.A0V(1);
        this.A08 = AbstractC36435HSq.A0V(1);
        this.A0I = AbstractC36435HSq.A0a();
        this.A09 = new float[4];
        this.A0B = new float[4];
        this.A0A = new float[4];
        A01(context);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FaceCaptureProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0);
        C24750yX.A0G(context, 1);
    }
}
