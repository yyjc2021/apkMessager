package p000X;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jsh */
/* loaded from: classes8.dex */
public final class C41970Jsh {
    public ValueAnimator A00;
    public ColorFilter A01;
    public Rect A02;
    public JZA A03;
    public C53V A04;
    public AbstractC40272J7r A05;
    public Function1 A06;
    public Function0 A07;
    public Function0 A08;
    public final ValueAnimator.AnimatorUpdateListener A09;
    public final Paint A0A;
    public final JRP A0B;

    public C41970Jsh(Function0 function0, Function0 function02) {
        this.A07 = function0;
        this.A08 = function02;
        JRP jrp = new JRP();
        jrp.A02 = null;
        jrp.A01 = AbstractC36435HSq.A0T();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0B = jrp;
        this.A0A = AbstractC36435HSq.A0U();
        this.A09 = new C36458HTw(this, 11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final CWD A00(RectF rectF, C53V c53v, float f) {
        C37954I1y c37954I1y;
        if (c53v == null) {
            C37954I1y c37954I1y2 = new C37954I1y();
            c37954I1y2.A00 = rectF;
            c37954I1y = c37954I1y2;
        } else if (c53v.A02) {
            float fCenterX = rectF.centerX();
            float fCenterY = rectF.centerY();
            float fMin = Math.min(rectF.width(), rectF.height()) / 2.0f;
            Boolean boolValueOf = Boolean.valueOf(c53v.A01);
            I20 i20 = new I20();
            i20.A00 = fCenterX;
            i20.A01 = fCenterY;
            i20.A02 = fMin;
            i20.A03 = boolValueOf;
            c37954I1y = i20;
        } else {
            float f2 = c53v.A00;
            if (f2 != 0.0f || c53v.A04 != null) {
                if (f2 == 0.0f) {
                    float[] fArr = c53v.A04;
                    if (fArr == null) {
                        throw AnonymousClass002.A05(c53v, "Malformed rounding options ", AnonymousClass001.A0k());
                    }
                    if (f != 0.0f) {
                        float[] fArr2 = new float[8];
                        int length = fArr.length;
                        for (int i = 0; i < length; i++) {
                            fArr2[i] = fArr[i] + f;
                        }
                        fArr = fArr2;
                    }
                    Path pathA0W = AbstractC36435HSq.A0W();
                    pathA0W.addRoundRect(rectF, fArr, Path.Direction.CW);
                    pathA0W.setFillType(Path.FillType.WINDING);
                    C37953I1x c37953I1x = new C37953I1x();
                    c37953I1x.A00 = pathA0W;
                    c37954I1y = c37953I1x;
                } else {
                    float f3 = f2 + f;
                    C37955I1z c37955I1z = new C37955I1z();
                    c37955I1z.A02 = rectF;
                    c37955I1z.A00 = f3;
                    c37955I1z.A01 = f3;
                    c37954I1y = c37955I1z;
                }
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37954I1y;
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(ColorFilter colorFilter, Rect rect, C41970Jsh c41970Jsh, C40714JPh c40714JPh, JZA jza, C53V c53v, AbstractC40272J7r abstractC40272J7r) {
        float f;
        float f2;
        CWD cwdA00;
        Matrix matrix;
        Object c29979E3u;
        int iA01;
        RectF rectF;
        CWD cwdA002;
        int iA00;
        RectF rectF2;
        float f3;
        float f4;
        AbstractC40272J7r abstractC40272J7r2 = abstractC40272J7r;
        C29738DxW c29738DxW = null;
        if (!C24750yX.areEqual(abstractC40272J7r2, c41970Jsh.A05)) {
            AbstractC40272J7r abstractC40272J7r3 = c41970Jsh.A05;
            if (abstractC40272J7r3 != null) {
                if (abstractC40272J7r3 instanceof C37949I1t) {
                    C37949I1t c37949I1t = (C37949I1t) abstractC40272J7r3;
                    if (c37949I1t.A01) {
                        c37949I1t.A00.stop();
                    }
                }
                if (abstractC40272J7r3 instanceof C37952I1w) {
                    ((C37952I1w) abstractC40272J7r3).A02.setCallback(null);
                }
            }
            if (abstractC40272J7r != null) {
                Function0 function0 = c41970Jsh.A07;
                Drawable.Callback callback = function0 != null ? (Drawable.Callback) function0.invoke() : null;
                if (abstractC40272J7r2 instanceof C37952I1w) {
                    ((C37952I1w) abstractC40272J7r2).A02.setCallback(callback);
                }
                if (abstractC40272J7r2 instanceof C37949I1t) {
                    C37949I1t c37949I1t2 = (C37949I1t) abstractC40272J7r2;
                    if (c37949I1t2.A01) {
                        c37949I1t2.A00.start();
                    }
                }
            } else {
                abstractC40272J7r2 = null;
            }
            c41970Jsh.A05 = abstractC40272J7r2;
        }
        c41970Jsh.A04 = c53v;
        c41970Jsh.A03 = jza;
        c41970Jsh.A02 = rect;
        c41970Jsh.A01 = colorFilter;
        JRP jrp = c41970Jsh.A0B;
        jrp.A02 = c40714JPh;
        c41970Jsh.A06 = null;
        if (rect != null) {
            AbstractC40272J7r abstractC40272J7r4 = c41970Jsh.A05;
            if (abstractC40272J7r4 != null) {
                c41970Jsh.A02 = rect;
                int iA012 = abstractC40272J7r4.A01();
                int iA002 = abstractC40272J7r4.A00();
                Matrix matrix2 = null;
                if (iA012 > 0 && iA002 > 0 && c40714JPh != null) {
                    matrix2 = jrp.A01;
                    C24750yX.A0G(matrix2, 0);
                    InterfaceC84623wX interfaceC84623wX = c40714JPh.A01;
                    PointF pointF = c40714JPh.A00;
                    if (pointF != null) {
                        f3 = pointF.x;
                        f4 = pointF.y;
                    } else {
                        f3 = 0.5f;
                        f4 = 0.5f;
                    }
                    interfaceC84623wX.BKr(matrix2, rect, f3, f4, iA012, iA002);
                }
                jrp.A00 = matrix2;
                Paint paint = c41970Jsh.A0A;
                paint.setColorFilter(c41970Jsh.A01);
                boolean z = abstractC40272J7r4 instanceof C37951I1v;
                paint.setFlags(z ? 6 : 1);
                C53V c53v2 = c41970Jsh.A04;
                JZA jza2 = c41970Jsh.A03;
                Matrix matrix3 = jrp.A00;
                if (jza2 != null) {
                    f = jza2.A00;
                    f2 = jza2.A01;
                } else {
                    f = 0.0f;
                    f2 = 0.0f;
                }
                boolean zA1T = C18O.A1T((f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1)));
                boolean z2 = jza2 != null ? jza2.A03 : false;
                RectF rectF3 = new RectF(rect);
                float f5 = f2 + f;
                if (zA1T) {
                    if (z2) {
                        rectF2 = new RectF(rectF3);
                        rectF2.inset(f5, f5);
                    } else {
                        if (f != 0.0f) {
                            rectF2 = new RectF(rectF3);
                            rectF2.inset(f2, f2);
                        }
                        cwdA00 = A00(rectF3, c53v2, -f5);
                        matrix = matrix3;
                        if (z) {
                        }
                    }
                    Matrix matrixA0T = AbstractC36435HSq.A0T();
                    matrixA0T.setRectToRect(rectF3, rectF2, Matrix.ScaleToFit.FILL);
                    matrix = new Matrix(matrix3);
                    matrix.postConcat(matrixA0T);
                    cwdA00 = A00(rectF2, c53v2, -f5);
                    if (z) {
                    }
                } else {
                    cwdA00 = A00(rectF3, c53v2, -f5);
                    matrix = matrix3;
                    if (z) {
                        C37951I1v c37951I1v = (C37951I1v) abstractC40272J7r4;
                        if ((cwdA00 instanceof C37954I1y) || ((cwdA00 instanceof I20) && c37951I1v.A03)) {
                            c29979E3u = new C29972E3n(26, matrix, c37951I1v.A02, paint);
                            iA01 = abstractC40272J7r4.A01();
                            if (iA01 > 0 || (iA00 = abstractC40272J7r4.A00()) <= 0) {
                                rectF = null;
                            } else {
                                rectF = new RectF(0.0f, 0.0f, iA01, iA00);
                                if (matrix != null) {
                                    matrix.mapRect(rectF);
                                }
                            }
                            if (zA1T) {
                                cwdA002 = null;
                            } else {
                                float f6 = f2 / 2.0f;
                                RectF rectF4 = new RectF(rectF3);
                                rectF4.inset(f6, f6);
                                cwdA002 = A00(rectF4, c53v2, -f6);
                            }
                            c29738DxW = new C29738DxW(rect, rectF, c29979E3u, cwdA002, jza2, 255, 0);
                        } else {
                            Bitmap bitmap = c37951I1v.A02;
                            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                            paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
                            paint.getShader().setLocalMatrix(matrix);
                            c29979E3u = new C43993Koo(40, cwdA00, paint);
                            iA01 = abstractC40272J7r4.A01();
                            if (iA01 > 0) {
                                rectF = null;
                                if (zA1T) {
                                }
                                c29738DxW = new C29738DxW(rect, rectF, c29979E3u, cwdA002, jza2, 255, 0);
                            }
                        }
                    } else if (abstractC40272J7r4 instanceof C37950I1u) {
                        int i = ((C37950I1u) abstractC40272J7r4).A00;
                        int alpha = paint.getAlpha();
                        if (alpha == 0) {
                            i &= 16777215;
                        } else if (alpha != 255) {
                            i = (i & 16777215) | ((((i >>> 24) * (alpha + (alpha >> 7))) >> 8) << 24);
                        }
                        paint.setColor(i);
                        c29979E3u = new C43993Koo(40, cwdA00, paint);
                        iA01 = abstractC40272J7r4.A01();
                        if (iA01 > 0) {
                        }
                    } else {
                        if (!(abstractC40272J7r4 instanceof C37952I1w)) {
                            throw C18N.A16();
                        }
                        c29979E3u = new C29979E3u(cwdA00 instanceof C37954I1y ? 2 : 3, matrix, paint, abstractC40272J7r4, cwdA00);
                        iA01 = abstractC40272J7r4.A01();
                        if (iA01 > 0) {
                        }
                    }
                }
            }
            c41970Jsh.A06 = c29738DxW;
        }
    }

    public final void A02(int i) {
        this.A0A.setAlpha(i);
        Function0 function0 = this.A08;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void A03(boolean z) {
        ValueAnimator valueAnimator;
        this.A0B.A02 = null;
        AbstractC40272J7r abstractC40272J7r = this.A05;
        if (abstractC40272J7r != null) {
            if (abstractC40272J7r instanceof C37949I1t) {
                C37949I1t c37949I1t = (C37949I1t) abstractC40272J7r;
                if (c37949I1t.A01) {
                    c37949I1t.A00.stop();
                }
            }
            if (abstractC40272J7r instanceof C37952I1w) {
                ((C37952I1w) abstractC40272J7r).A02.setCallback(null);
            }
        }
        this.A05 = null;
        this.A04 = null;
        this.A03 = null;
        this.A06 = null;
        this.A02 = null;
        this.A0A.reset();
        this.A01 = null;
        if (z && (valueAnimator = this.A00) != null) {
            valueAnimator.end();
        }
        this.A00 = null;
    }

    public C41970Jsh() {
        this(null, null);
    }
}
