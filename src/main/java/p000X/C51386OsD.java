package p000X;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import com.facebook.media.attachment.Kaleidoscope;

/* renamed from: X.OsD, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51386OsD extends View {
    public static final Interpolator A0Q = new PathInterpolator(1.0f, 0.25f, 1.0f, 0.25f);
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public long A0A;
    public long A0B;
    public LinearGradient A0C;
    public Matrix A0D;
    public Paint A0E;
    public Paint A0F;
    public Paint A0G;
    public Paint A0H;
    public Picture A0I;
    public RectF A0J;
    public AccelerateDecelerateInterpolator A0K;
    public C4KU A0L;
    public Integer A0M;
    public int[] A0N;
    public int[] A0O;
    public C52592Ppz[] A0P;

    private final float A00() {
        if (this.A0B == -1) {
            return 0.0f;
        }
        return this.A0K.getInterpolation((float) Math.max(Math.min(AbstractC50863Ofy.A0I(r3) / 500.0f, 1.0d), 0.0d));
    }

    private final int A01() {
        if (this.A0B != -1) {
            return AbstractC36435HSq.A0A(1.0f - A00(), 255.0f);
        }
        return 255;
    }

    private final Paint A02() {
        boolean z;
        Paint paint;
        if (0 == this.A08) {
            z = true;
            paint = this.A0G;
        } else {
            z = false;
            paint = 0 == this.A07 ? this.A0F : this.A0E;
        }
        paint.setStrokeWidth((this.A09 == 0 && z) ? this.A02 : this.A00);
        return paint;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A03(Canvas canvas, float f, float f2, float f3) {
        int i;
        int i2;
        Paint paintA02;
        float f4;
        RectF rectF;
        float f5;
        float interpolation;
        int i3;
        boolean z;
        LinearGradient linearGradient = this.A0C;
        Matrix matrix = this.A0D;
        linearGradient.getLocalMatrix(matrix);
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.A0A;
        float f6 = ((jElapsedRealtime / f2) * 360.0f) % 360.0f;
        this.A01 = f6;
        matrix.setRotate(f6, getWidth() / 2.0f, getHeight() / 2.0f);
        this.A0C.setLocalMatrix(matrix);
        this.A03 = ((jElapsedRealtime / f3) * 360.0f) % 360.0f;
        A02().setAlpha(A01());
        Paint paint = this.A0H;
        paint.setAlpha(this.A0B != -1 ? AbstractC36435HSq.A0A(A00(), 255.0f) : 0);
        int i4 = 0;
        boolean z2 = false;
        do {
            C52592Ppz c52592Ppz = this.A0P[i4];
            if (c52592Ppz != null) {
                int i5 = this.A09;
                if (i5 == this.A05) {
                    paintA02 = A02();
                    f4 = this.A03;
                    rectF = this.A0J;
                    f5 = this.A00;
                    z = true;
                    C24750yX.A0G(rectF, 5);
                    float f7 = c52592Ppz.A01;
                    if (f7 < 0.0f) {
                        f7 += f;
                        c52592Ppz.A01 = f7;
                    }
                    if (f7 > 0.0f) {
                        c52592Ppz.A00 += f7;
                        c52592Ppz.A01 = 0.0f;
                    } else if (f7 == 0.0f) {
                        c52592Ppz.A00 += f;
                    }
                    float f8 = c52592Ppz.A00;
                    if (f8 > 1.0f) {
                        int i6 = c52592Ppz.A02;
                        if (i6 > 0) {
                            i6--;
                            c52592Ppz.A02 = i6;
                        }
                        f8 = i6 != 0 ? f8 % 1.0f : 1.0f;
                        c52592Ppz.A00 = f8;
                    }
                    if (f8 < 0.0f) {
                        interpolation = 0.0f;
                    } else {
                        float f9 = f8 * 2.0f;
                        interpolation = f8 < 0.5f ? 1.0f - A0Q.getInterpolation(1.0f - f9) : A0Q.getInterpolation(1.0f - (f9 - 1.0f));
                    }
                    i3 = c52592Ppz.A03;
                } else {
                    if (i5 == this.A04) {
                        paintA02 = A02();
                        f4 = this.A03;
                        rectF = this.A0J;
                        f5 = this.A00;
                        C24750yX.A0G(rectF, 5);
                        float f10 = c52592Ppz.A01;
                        if (f10 < 0.0f) {
                            f10 += f;
                            c52592Ppz.A01 = f10;
                        }
                        if (f10 > 0.0f) {
                            c52592Ppz.A00 += f10;
                            c52592Ppz.A01 = 0.0f;
                            f10 = 0.0f;
                        } else if (f10 == 0.0f) {
                            c52592Ppz.A00 += f;
                        }
                        float f11 = c52592Ppz.A00;
                        if (f11 > 1.0f) {
                            int i7 = c52592Ppz.A02;
                            if (i7 > 0) {
                                i7--;
                                c52592Ppz.A02 = i7;
                            }
                            f11 = i7 != 0 ? f11 % 1.0f : 1.0f;
                            c52592Ppz.A00 = f11;
                        }
                        if (f10 >= 0.0f) {
                            float interpolation2 = f11 * 2.0f;
                            if (f11 >= 0.5f) {
                                interpolation2 = A0Q.getInterpolation(1.0f - (interpolation2 - 1.0f));
                            }
                            interpolation = 1.0f - interpolation2;
                            i3 = c52592Ppz.A03;
                            z = false;
                        }
                    }
                    if (c52592Ppz.A02 == 0 || c52592Ppz.A00 != 1.0f) {
                        z2 = true;
                    }
                }
                A04(canvas, paintA02, paint, rectF, f5, f4, interpolation, i3, z);
                if (c52592Ppz.A02 == 0) {
                    z2 = true;
                }
            }
            i4++;
        } while (i4 < 30);
        if (!z2 && (i = this.A09) != 0 && i != (i2 = this.A06)) {
            this.A0A = SystemClock.elapsedRealtime();
            this.A09 = i2;
            invalidate();
        }
        postInvalidateOnAnimation();
    }

    public static final void A04(Canvas canvas, Paint paint, Paint paint2, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        float f4 = 360.0f / 30.0f;
        float fMax = (1.0f - f3) * f4;
        if (!z) {
            fMax = (float) Math.max(fMax, 0.1d);
        }
        float f5 = f2 + ((((i * f4) + 270.0f) - (f4 / 2.0f)) - (fMax / 2.0f));
        if (z) {
            float fWidth = ((float) ((rectF.width() / 2.0f) * 6.283185307179586d)) * (fMax / 360.0f);
            if (fWidth < f) {
                paint.setStrokeWidth(fWidth);
            } else {
                paint.setStrokeWidth(f);
            }
        }
        canvas.drawArc(rectF, f5, fMax, false, paint);
        if (paint2.getAlpha() > 0) {
            canvas.drawArc(rectF, f5, fMax, false, paint2);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        Picture picture = this.A0I;
        Canvas canvasBeginRecording = picture.beginRecording(getWidth(), getHeight());
        C24750yX.A0C(canvasBeginRecording);
        int i = this.A09;
        if (i == this.A05) {
            A03(canvasBeginRecording, 0.0083335f, 8000.0f, 8000.0f);
        } else if (i == this.A06) {
            LinearGradient linearGradient = this.A0C;
            Matrix matrix = this.A0D;
            linearGradient.getLocalMatrix(matrix);
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.A0A;
            float fA00 = AbstractC36435HSq.A00(360.0f, this.A01 % 360.0f, jElapsedRealtime / 1000.0f);
            matrix.setRotate(fA00, getWidth() / 2.0f, getHeight() / 2.0f);
            this.A0C.setLocalMatrix(matrix);
            this.A03 = ((jElapsedRealtime / 8000.0f) * 360.0f) % 360.0f;
            A02().setAlpha(A01());
            Paint paint = this.A0H;
            paint.setAlpha(this.A0B != -1 ? AbstractC36435HSq.A0A(A00(), 255.0f) : 0);
            int i2 = 0;
            boolean z = false;
            do {
                C52592Ppz c52592Ppz = this.A0P[i2];
                if (c52592Ppz != null) {
                    Paint paintA02 = A02();
                    float f = this.A03;
                    RectF rectF = this.A0J;
                    float f2 = this.A00;
                    C24750yX.A0G(rectF, 5);
                    float f3 = c52592Ppz.A00;
                    if (f3 < 0.5f) {
                        f3 = 1.0f - f3;
                        c52592Ppz.A00 = f3;
                    }
                    float f4 = f3 + 0.0083335f;
                    c52592Ppz.A00 = f4;
                    if (f4 > 1.0f) {
                        c52592Ppz.A00 = 1.0f;
                        f4 = 1.0f;
                    }
                    A04(canvasBeginRecording, paintA02, paint, rectF, f2, f, A0Q.getInterpolation(1.0f - ((f4 * 2.0f) - 1.0f)), c52592Ppz.A03, true);
                    if (c52592Ppz.A00 != 1.0f) {
                        z = true;
                    }
                }
                i2++;
            } while (i2 < 30);
            if (!z && fA00 >= 360.0f) {
                if (this.A09 != 0) {
                    this.A09 = 0;
                    invalidate();
                }
                this.A01 = 0.0f;
                matrix.setRotate(0.0f, getWidth() / 2.0f, getHeight() / 2.0f);
                this.A0C.setLocalMatrix(matrix);
            }
            postInvalidateOnAnimation();
        } else if (i == 0) {
            Paint paintA022 = A02();
            paintA022.setAlpha(A01());
            RectF rectF2 = this.A0J;
            canvasBeginRecording.drawArc(rectF2, 0.0f, 360.0f, false, paintA022);
            Paint paint2 = this.A0H;
            paint2.setAlpha(this.A0B != -1 ? AbstractC36435HSq.A0A(A00(), 255.0f) : 0);
            if (paint2.getAlpha() > 0) {
                canvasBeginRecording.drawArc(rectF2, 0.0f, 360.0f, false, paint2);
            }
        } else if (i == this.A04) {
            A03(canvasBeginRecording, 0.002083375f, 22000.0f, 15000.0f);
        }
        if (this.A0B != -1) {
            if (A00() < 1.0f) {
                postInvalidateOnAnimation();
            } else {
                this.A0B = -1L;
                this.A0E.setShader(AbstractC53099Q1u.A00(this.A0O, getMeasuredWidth(), getMeasuredHeight()));
            }
        }
        canvas.drawPicture(picture);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        if ((mode != Integer.MIN_VALUE && mode != 1073741824) || size >= size2) {
            size = size2;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
        LinearGradient linearGradientA00 = AbstractC53099Q1u.A00(this.A0N, getMeasuredWidth(), getMeasuredHeight());
        this.A0C = linearGradientA00;
        this.A0E.setShader(linearGradientA00);
        float fMax = (float) (Math.max(this.A00, this.A02) / 2.0d);
        this.A0J.set(getPaddingLeft() + fMax, getPaddingTop() + fMax, (r7 - getPaddingRight()) - fMax, (r6 - getPaddingBottom()) - fMax);
    }
}
