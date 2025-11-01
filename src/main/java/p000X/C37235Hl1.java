package p000X;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.SizeF;
import android.view.View;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.Hl1, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37235Hl1 extends View {
    public static final List A0C;
    public static final float[] A0D;
    public static final int[] A0E;
    public static final int[] A0F;
    public static final SizeF A0G;
    public static final float[] A0H;
    public static final int[] A0I;
    public float A00;
    public ValueAnimator A01;
    public ValueAnimator A02;
    public Matrix A03;
    public Paint A04;
    public Paint A05;
    public Path A06;
    public PointF A07;
    public RectF A08;
    public List A09;
    public List A0A;
    public List A0B;

    static {
        SizeF sizeF = new SizeF(272.18f, 302.99f);
        Integer numA0s = AbstractC22354AkF.A0s();
        Integer numA0m = AbstractC36436HSr.A0m();
        JZJ jzj = new JZJ(sizeF, ECG.A18(new Integer[]{0, numA0s, 4, 7, 8, 10, 11, 12, 14, 15, 16, 18, 21, 22, 24}), 126.0f, 1.0f, 0.70422536f);
        JZJ jzj2 = new JZJ(new SizeF(292.07f, 325.13f), ECG.A18(new Integer[]{numA0m, numA0s, 7, 14, 15, 18, 20}), 134.0f, 0.78617156f, 0.60819465f);
        JZJ jzj3 = new JZJ(new SizeF(311.93f, 347.23f), ECG.A18(new Integer[]{numA0m, 5, 17, 23}), 143.0f, 0.6056338f, 0.53137004f);
        SizeF sizeF2 = new SizeF(331.79f, 369.35f);
        C18170lm c18170lm = C18170lm.A00;
        List listA1H = AbstractC16250gj.A1H(jzj, jzj2, jzj3, new JZJ(sizeF2, c18170lm, 152.0f, 0.6056338f, 0.44814342f), new JZJ(new SizeF(351.66f, 391.47f), c18170lm, 163.0f, 0.6056338f, 0.3841229f));
        A0C = listA1H;
        A0G = new SizeF((((JZJ) AbstractC12100Xa.A0W(listA1H)).A02.A03.getWidth() + 7.445f) * 1.03f, (((JZJ) AbstractC12100Xa.A0W(listA1H)).A02.A03.getHeight() + 7.445f) * 1.03f);
        A0D = new float[]{0.0f, 0.24f, 0.73f, 1.0f};
        int color = Color.parseColor("#FFFFFF");
        A0E = new int[]{color, color, color, color};
        A0F = new int[]{color, color, color, color};
        A0H = new float[]{0.0f, 0.92f, 0.96f, 1.0f};
        A0I = new int[]{Color.parseColor("#00FFFFFF"), Color.parseColor("#00FFFFFF"), Color.parseColor("#B3FFFFFF"), Color.parseColor("#FFFFFFFF")};
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01f0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0124 A[SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDraw(Canvas canvas) {
        float width;
        float fSin;
        double d;
        float height;
        double dCos;
        PointF pointFA0X;
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        int i = 0;
        for (Object obj : A0C) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            JZJ jzj = (JZJ) obj;
            float fA00 = C18N.A00(this.A0A.get(i));
            Set set = jzj.A03;
            float f = fA00 * (set.contains(Integer.valueOf(i)) ? jzj.A01 : jzj.A00) * this.A00 * 7.445f;
            Iterator it = new C066307b(0, 24).iterator();
            while (it.hasNext()) {
                int iA03 = AbstractC22352AkD.A03(it);
                float f2 = this.A00;
                float f3 = 1.0f / 25.0f;
                float f4 = iA03;
                float f5 = (AnonymousClass001.A1O(i % 2) ? 0.0f : f3 / 2.0f) + (f3 * f4);
                JZQ jzq = jzj.A02;
                SizeF sizeF = jzq.A03;
                SizeF sizeF2 = new SizeF(sizeF.getWidth() * f2, sizeF.getHeight() * f2);
                float f6 = jzq.A00;
                JZQ jzq2 = new JZQ(sizeF2, f6 * f2);
                float f7 = f5 * jzq2.A02;
                SizeF sizeF3 = jzq2.A04;
                float width2 = sizeF3.getWidth() / 2.0f;
                float fCos = 0.0f;
                if (f7 < width2) {
                    width = jzq2.A03.getWidth() / 2.0f;
                } else {
                    float f8 = f7 - width2;
                    float f9 = jzq2.A01;
                    if (f8 <= f9) {
                        float f10 = jzq2.A00;
                        if (f10 > 0.0f) {
                            double d2 = (f8 / f9) * 1.5707963267948966d;
                            double d3 = f10;
                            pointFA0X = AbstractC36435HSq.A0X((jzq2.A03.getWidth() - f10) + ((float) (Math.sin(d2) * d3)), f10 - ((float) (Math.cos(d2) * d3)));
                        } else {
                            float f11 = f8 - f9;
                            if (f11 <= sizeF3.getHeight()) {
                                fCos = jzq2.A03.getWidth();
                                fSin = jzq2.A00 + f11;
                            } else {
                                float height2 = f11 - sizeF3.getHeight();
                                if (height2 <= f9) {
                                    float f12 = jzq2.A00;
                                    if (f12 > 0.0f) {
                                        double d4 = (height2 / f9) * 1.5707963267948966d;
                                        SizeF sizeF4 = jzq2.A03;
                                        d = f12;
                                        fCos = (sizeF4.getWidth() - f12) + ((float) (Math.cos(d4) * d));
                                        height = sizeF4.getHeight() - f12;
                                        dCos = Math.sin(d4);
                                    } else {
                                        float f13 = height2 - f9;
                                        if (f13 <= sizeF3.getWidth()) {
                                            SizeF sizeF5 = jzq2.A03;
                                            fCos = sizeF5.getWidth() - (jzq2.A00 + f13);
                                            fSin = sizeF5.getHeight();
                                        } else {
                                            float width3 = f13 - sizeF3.getWidth();
                                            if (width3 <= f9) {
                                                float f14 = jzq2.A00;
                                                if (f14 > 0.0f) {
                                                    double d5 = (width3 / f9) * 1.5707963267948966d;
                                                    d = f14;
                                                    fCos = f14 - ((float) (Math.sin(d5) * d));
                                                    height = jzq2.A03.getHeight() - f14;
                                                    dCos = Math.cos(d5);
                                                }
                                            }
                                            float f15 = width3 - f9;
                                            if (f15 <= sizeF3.getHeight()) {
                                                fSin = (jzq2.A03.getHeight() - jzq2.A00) - f15;
                                            } else {
                                                float height3 = f15 - sizeF3.getHeight();
                                                if (height3 <= f9) {
                                                    float f16 = jzq2.A00;
                                                    if (f16 > 0.0f) {
                                                        double d6 = (height3 / f9) * 1.5707963267948966d;
                                                        double d7 = f16;
                                                        fCos = f16 - ((float) (Math.cos(d6) * d7));
                                                        fSin = f16 - ((float) (Math.sin(d6) * d7));
                                                    }
                                                }
                                                f7 = height3 - f9;
                                                width = jzq2.A00;
                                            }
                                        }
                                    }
                                    fSin = height + ((float) (dCos * d));
                                }
                            }
                            pointFA0X = AbstractC36435HSq.A0X(fCos, fSin);
                        }
                    }
                    float fA002 = C18N.A00(this.A0B.get(i)) * f6 * this.A00;
                    float f17 = 6.2831855f / 25.0f;
                    double d8 = (i % 2 != 0 ? 0.0f : f17 / 2.0f) + (f17 * f4);
                    float fSin2 = ((float) Math.sin(d8)) * fA002;
                    float f18 = fA002 * (-((float) Math.cos(d8)));
                    PointF pointF = this.A07;
                    pointF.x = AbstractC36436HSr.A00(AbstractC36435HSq.A04(this), sizeF.getWidth() * this.A00) + fSin2;
                    pointF.y = ((AbstractC36435HSq.A05(this) - (sizeF.getHeight() * this.A00)) / 2.0f) + f18;
                    PointF pointFA0X2 = AbstractC36435HSq.A0X(pointFA0X.x, pointFA0X.y);
                    pointFA0X2.offset(pointF.x, pointF.y);
                    if (set.contains(Integer.valueOf(iA03))) {
                        canvas.drawCircle(pointFA0X2.x, pointFA0X2.y, f, this.A05);
                    } else {
                        Matrix matrix = this.A03;
                        matrix.reset();
                        Path path = AbstractC40578JJu.A00;
                        float fA003 = C18N.A00(this.A09.get(i));
                        Path path2 = this.A06;
                        C24750yX.A0G(path2, 1);
                        path2.reset();
                        path2.moveTo(0.0f, 50.0f);
                        List list = AbstractC40578JJu.A01;
                        int size = list.size();
                        for (int i3 = 0; i3 < size; i3++) {
                            JZZ jzz = (JZZ) list.get(i3);
                            JZZ jzz2 = (JZZ) AbstractC40578JJu.A02.get(i3);
                            float f19 = 1.0f - fA003;
                            path2.cubicTo((jzz.A00 * f19) + (jzz2.A00 * fA003), (jzz.A03 * f19) + (jzz2.A03 * fA003), (jzz.A01 * f19) + (jzz2.A01 * fA003), (jzz.A04 * f19) + (jzz2.A04 * fA003), (jzz.A02 * f19) + (jzz2.A02 * fA003), (jzz.A05 * f19) + (jzz2.A05 * fA003));
                        }
                        path2.close();
                        RectF rectF = this.A08;
                        path2.computeBounds(rectF, false);
                        float f20 = 2.0f * f;
                        matrix.postScale(f20 / rectF.width(), f20 / rectF.width(), rectF.centerX(), rectF.centerY());
                        matrix.postTranslate(pointFA0X2.x - (rectF.width() / 2.0f), pointFA0X2.y - (rectF.height() / 2.0f));
                        path2.transform(matrix);
                        canvas.drawPath(path2, this.A05);
                    }
                }
                pointFA0X = AbstractC36435HSq.A0X(width + f7, 0.0f);
                float fA0022 = C18N.A00(this.A0B.get(i)) * f6 * this.A00;
                float f172 = 6.2831855f / 25.0f;
                double d82 = (i % 2 != 0 ? 0.0f : f172 / 2.0f) + (f172 * f4);
                float fSin22 = ((float) Math.sin(d82)) * fA0022;
                float f182 = fA0022 * (-((float) Math.cos(d82)));
                PointF pointF2 = this.A07;
                pointF2.x = AbstractC36436HSr.A00(AbstractC36435HSq.A04(this), sizeF.getWidth() * this.A00) + fSin22;
                pointF2.y = ((AbstractC36435HSq.A05(this) - (sizeF.getHeight() * this.A00)) / 2.0f) + f182;
                PointF pointFA0X22 = AbstractC36435HSq.A0X(pointFA0X.x, pointFA0X.y);
                pointFA0X22.offset(pointF2.x, pointF2.y);
                if (set.contains(Integer.valueOf(iA03))) {
                }
            }
            i = i2;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(1496283814);
        super.onSizeChanged(i, i2, i3, i4);
        this.A00 = AbstractC36435HSq.A04(this) / A0G.getWidth();
        float height = (getHeight() * 3) / 4.0f;
        Paint paint = this.A05;
        float fA05 = AbstractC36435HSq.A05(this) - height;
        float fA04 = AbstractC36435HSq.A04(this) - height;
        int[] iArr = A0E;
        float[] fArr = A0D;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new LinearGradient(height, fA05, fA04, height, iArr, fArr, tileMode));
        this.A04.setShader(new RadialGradient(AbstractC36435HSq.A04(this) / 2.0f, AbstractC36436HSr.A02(this), AbstractC36435HSq.A04(this) / 2.0f, A0I, A0H, tileMode));
        C0DX.A0C(1745986600, iA06);
    }
}
