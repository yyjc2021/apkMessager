package com.facebook.messaging.photos.editing;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.messaging.montage.composer.ColorAdjustmentGLSurfaceView;
import com.facebook.orca.R$dimen.C01882;
import java.util.EnumMap;
import p000X.AbstractC165627oS;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36438HSt;
import p000X.C39191IiG;
import p000X.C40620JLo;
import p000X.C42349K4c;
import p000X.EnumC39885IwU;
import p000X.J7F;
import p000X.JNV;
import p000X.JWC;
import p000X.JYV;

/* loaded from: classes8.dex */
public class ColorAdjustmentSliderView extends SeekBar implements SeekBar.OnSeekBarChangeListener {
    public JNV A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public Paint A07;
    public RectF A08;

    public ColorAdjustmentSliderView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00();
    }

    private void A00() {
        Context context = getContext();
        this.A05 = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000e);
        this.A06 = AbstractC165627oS.A02(context);
        this.A04 = context.getResources().getDimensionPixelSize(2132344911);
        this.A03 = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190129);
        this.A02 = AbstractC36436HSr.A09(context.getResources());
        this.A01 = AbstractC36438HSt.A09(context);
        setOnSeekBarChangeListener(this);
        Paint paintA0U = AbstractC36435HSq.A0U();
        this.A07 = paintA0U;
        paintA0U.setColor(-1);
        AbstractC36435HSq.A1R(this.A07);
        this.A08 = AbstractC36435HSq.A0a();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onDraw(Canvas canvas) {
        int width = getWidth() - (this.A05 * 2);
        int iA0M = AbstractC36435HSq.A0M(this);
        float progress = (float) (this.A05 + ((width * (((getProgress() - 100.0d) / 100.0d) + 1.0d)) / 2.0d));
        this.A07.setAlpha(StringTreeSet.OFFSET_BASE_ENCODING);
        RectF rectF = this.A08;
        rectF.left = this.A05;
        rectF.top = (AbstractC36435HSq.A05(this) / 2.0f) - (this.A04 / 2.0f);
        RectF rectF2 = this.A08;
        rectF2.right = this.A05 + width;
        rectF2.bottom = AbstractC36436HSr.A02(this) + (this.A04 / 2.0f);
        RectF rectF3 = this.A08;
        float f = this.A03;
        canvas.drawRoundRect(rectF3, f, f, this.A07);
        this.A07.setAlpha(255);
        float f2 = iA0M;
        RectF rectF4 = this.A08;
        if (progress < f2) {
            rectF4.left = progress;
            rectF4.right = f2;
        } else {
            rectF4.left = f2;
            rectF4.right = progress;
        }
        canvas.drawRect(rectF4, this.A07);
        canvas.drawCircle(progress, AbstractC36436HSr.A02(this), this.A06, this.A07);
        RectF rectF5 = this.A08;
        float f3 = this.A02 / 2.0f;
        rectF5.left = f2 - f3;
        rectF5.top = 0.0f;
        rectF5.right = f2 + f3;
        rectF5.bottom = AbstractC36435HSq.A05(this);
        RectF rectF6 = this.A08;
        float f4 = this.A01;
        canvas.drawRoundRect(rectF6, f4, f4, this.A07);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        ColorAdjustmentControlsLayout colorAdjustmentControlsLayout;
        ColorAdjustmentGLSurfaceView colorAdjustmentGLSurfaceView;
        JNV jnv = this.A00;
        if (jnv != null) {
            if (z) {
                int i2 = i - 100;
                JWC jwc = jnv.A00.A03;
                if (jwc != null) {
                    C39191IiG c39191IiG = jwc.A01;
                    ColorAdjustmentControlsLayout colorAdjustmentControlsLayout2 = c39191IiG.A01;
                    if (colorAdjustmentControlsLayout2 != null) {
                        c39191IiG.A02.put((EnumMap) colorAdjustmentControlsLayout2.A02, (EnumC39885IwU) Integer.valueOf(i2));
                    }
                    C40620JLo c40620JLo = c39191IiG.A00;
                    if (c40620JLo != null && (colorAdjustmentControlsLayout = c39191IiG.A01) != null) {
                        EnumC39885IwU enumC39885IwU = colorAdjustmentControlsLayout.A02;
                        JYV jyv = c40620JLo.A00.A0T;
                        if (jyv != null) {
                            C42349K4c c42349K4c = jyv.A00;
                            CallerContext callerContext = C42349K4c.A1j;
                            J7F j7f = c42349K4c.A15;
                            if (j7f != null) {
                                int iOrdinal = enumC39885IwU.ordinal();
                                if (iOrdinal == 1) {
                                    colorAdjustmentGLSurfaceView = j7f.A01;
                                    if (colorAdjustmentGLSurfaceView != null) {
                                        colorAdjustmentGLSurfaceView.A00.A00 = i2 / 100.0f;
                                        colorAdjustmentGLSurfaceView.requestRender();
                                    }
                                } else if (iOrdinal == 2) {
                                    colorAdjustmentGLSurfaceView = j7f.A01;
                                    if (colorAdjustmentGLSurfaceView != null) {
                                        colorAdjustmentGLSurfaceView.A00.A01 = i2 / 100.0f;
                                        colorAdjustmentGLSurfaceView.requestRender();
                                    }
                                } else if (iOrdinal == 3) {
                                    colorAdjustmentGLSurfaceView = j7f.A01;
                                    if (colorAdjustmentGLSurfaceView != null) {
                                        colorAdjustmentGLSurfaceView.A00.A02 = i2 / 100.0f;
                                        colorAdjustmentGLSurfaceView.requestRender();
                                    }
                                } else if (iOrdinal == 4 && (colorAdjustmentGLSurfaceView = j7f.A01) != null) {
                                    colorAdjustmentGLSurfaceView.A00.A03 = i2 / 100.0f;
                                    colorAdjustmentGLSurfaceView.requestRender();
                                }
                            }
                        }
                    }
                }
            }
            this.A00.A00.A0U(i - 100);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        JWC jwc;
        JNV jnv = this.A00;
        if (jnv == null || (jwc = jnv.A00.A03) == null) {
            return;
        }
        C39191IiG.A00(jwc.A01);
    }

    @Override // android.widget.ProgressBar
    public void setProgress(int i) {
        super.setProgress(i);
    }

    public ColorAdjustmentSliderView(Context context) {
        super(context);
        A00();
    }

    public ColorAdjustmentSliderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }
}
