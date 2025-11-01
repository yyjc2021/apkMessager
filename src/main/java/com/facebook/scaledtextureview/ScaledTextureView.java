package com.facebook.scaledtextureview;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import com.google.common.base.Preconditions;
import p000X.AbstractC165607oQ;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C207159sF;
import p000X.C271818c;
import p000X.C9Y3;

/* loaded from: classes5.dex */
public class ScaledTextureView extends TextureView {
    public double A00;
    public double A01;
    public double A02;
    public float A03;
    public float A04;
    public Integer A05;
    public int A06;
    public C0M4 A07;
    public C9Y3 A08;

    public ScaledTextureView(Context context) {
        this(context, null);
    }

    private float A00() {
        if (this.A03 == 0.0f) {
            return 0.0f;
        }
        C0M4 c0m4 = this.A07;
        Preconditions.checkNotNull(c0m4);
        C207159sF c207159sF = (C207159sF) c0m4.get();
        Point point = new Point();
        c207159sF.A01.getDefaultDisplay().getSize(point);
        return point.x <= point.y ? this.A03 : 1.0f / this.A03;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0046, code lost:
    
        if (r8 != false) goto L60;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Integer A01(float f, float f2) {
        Integer num = this.A05;
        if (num != C0RG.A0N) {
            return num;
        }
        boolean z = false;
        if (f2 > 0.0f) {
            double d = this.A00;
            if (this.A04 > 0.0f && AbstractC165607oQ.A01(r1, f2) / f2 <= this.A02) {
                d = this.A01;
            }
            if (AbstractC165607oQ.A01(f, f2) / f2 <= d) {
                z = true;
            }
        }
        int iOrdinal = this.A08.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                if (z) {
                    return C0RG.A0j;
                }
                return C0RG.A0Y;
            }
            if (iOrdinal != 0) {
                return num;
            }
            if (!z) {
                return C0RG.A00;
            }
            return C0RG.A01;
        }
    }

    public static void A02(ScaledTextureView scaledTextureView) {
        Matrix matrix;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float fA00 = scaledTextureView.A00();
        float f6 = 0.0f;
        if (fA00 != 0.0f) {
            float width = scaledTextureView.getWidth();
            float height = scaledTextureView.getHeight();
            float f7 = height / width;
            Integer numA01 = scaledTextureView.A01(fA00, f7);
            if (numA01 == C0RG.A00) {
                if (f7 > fA00) {
                    f5 = fA00 * width;
                    f4 = width;
                } else {
                    f4 = height / fA00;
                    f5 = height;
                }
                matrix = new Matrix();
                matrix.setScale(f4 / width, f5 / height);
                matrix.postTranslate((width - f4) / 2.0f, (height - f5) / 2.0f);
            } else if (numA01 == C0RG.A01) {
                if (f7 > fA00) {
                    f3 = height / fA00;
                    f2 = height;
                } else {
                    f2 = fA00 * width;
                    f3 = width;
                }
                matrix = new Matrix();
                matrix.setScale(f3 / width, f2 / height, (int) (width / 2.0f), (int) (height / 2.0f));
            } else if (numA01 == C0RG.A0C) {
                matrix = new Matrix();
                if (width / height > fA00) {
                    float f8 = fA00 * height;
                    matrix.setRectToRect(new RectF(0.0f, 0.0f, f8, height), new RectF(0.0f, 0.0f, width, height), Matrix.ScaleToFit.CENTER);
                    f6 = (f8 - width) / 2.0f;
                    f = 0.0f;
                } else {
                    float f9 = width / fA00;
                    f = (f9 - height) / 2.0f;
                    matrix.setRectToRect(new RectF(0.0f, 0.0f, width, f9), new RectF(0.0f, 0.0f, width, height), Matrix.ScaleToFit.CENTER);
                }
                matrix.postTranslate(f6, f);
            } else {
                matrix = null;
            }
            scaledTextureView.A06 = scaledTextureView.getResources().getConfiguration().orientation;
            scaledTextureView.setTransform(matrix);
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (configuration.orientation != this.A06) {
            A02(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x005a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        float fA00 = A00();
        boolean z = false;
        if (size <= 0 || fA00 <= 0.0f) {
            i3 = size;
            i4 = size2;
        } else {
            float f = size2;
            float f2 = size;
            if (A01(fA00, f / f2) == C0RG.A0Y) {
                z = true;
                i3 = (int) (f / fA00);
                i4 = (int) (f2 * fA00);
            }
        }
        if (mode != 1073741824) {
            size = mode == Integer.MIN_VALUE ? Math.min(i3, size) : i3;
        }
        if (mode2 != 1073741824) {
            size2 = mode2 == Integer.MIN_VALUE ? Math.min(i4, size2) : i4;
        }
        if (size != 0 && z) {
            float f3 = size2;
            float f4 = size;
            if (f3 / f4 > fA00) {
                size2 = (int) (f4 * fA00);
            } else {
                size = (int) (f3 / fA00);
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.TextureView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(-1535265084);
        super.onSizeChanged(i, i2, i3, i4);
        A02(this);
        C0DX.A0C(-1798504451, iA06);
    }

    public ScaledTextureView(Context context, AttributeSet attributeSet, C9Y3 c9y3) {
        this(context, attributeSet, c9y3, 0.12d);
    }

    public ScaledTextureView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C9Y3.CROP_FIT);
    }

    public ScaledTextureView(Context context, AttributeSet attributeSet, C9Y3 c9y3, double d) {
        super(context, attributeSet);
        this.A07 = C271818c.A00(69465);
        this.A05 = C0RG.A0N;
        this.A08 = c9y3;
        this.A00 = d;
    }
}
