package p000X;

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;

/* renamed from: X.5wL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C125955wL {
    public final C125965wM[] A09 = new C125965wM[4];
    public final Matrix[] A07 = new Matrix[4];
    public final Matrix[] A08 = new Matrix[4];
    public final PointF A03 = new PointF();
    public final Path A02 = new Path();
    public final Path A00 = new Path();
    public final C125965wM A04 = new C125965wM();
    public final float[] A05 = new float[2];
    public final float[] A06 = new float[2];
    public final Path A01 = new Path();
    public final Path A0A = new Path();

    public C125955wL() {
        int i = 0;
        do {
            this.A09[i] = new C125965wM();
            this.A07[i] = new Matrix();
            this.A08[i] = new Matrix();
            i++;
        } while (i < 4);
    }

    private boolean A00(Path path, int i) {
        Path path2 = this.A0A;
        path2.reset();
        this.A09[i].A03(this.A07[i], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0149 A[EDGE_INSN: B:67:0x0149->B:40:0x0149 BREAK  A[LOOP:0: B:3:0x001e->B:68:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(Path path, RectF rectF, C5Z5 c5z5, InterfaceC161637hR interfaceC161637hR, float f) {
        C125965wM[] c125965wMArr;
        Matrix[] matrixArr;
        float f2;
        float f3;
        float[] fArr;
        Matrix[] matrixArr2;
        path.rewind();
        Path path2 = this.A02;
        path2.rewind();
        Path path3 = this.A00;
        path3.rewind();
        path3.addRect(rectF, Path.Direction.CW);
        int i = 0;
        int i2 = 0;
        while (true) {
            InterfaceC163307kE interfaceC163307kE = c5z5.A03;
            while (true) {
                C7ND c7nd = i2 != 1 ? i2 != 2 ? i2 != 3 ? c5z5.A07 : c5z5.A06 : c5z5.A04 : c5z5.A05;
                c125965wMArr = this.A09;
                C125965wM c125965wM = c125965wMArr[i2];
                float fAgi = interfaceC163307kE.Agi(rectF);
                if (c7nd instanceof C5Z8) {
                    c125965wM.A02(fAgi * f, 180.0f, 180.0f - 90.0f);
                    float f4 = fAgi * 2.0f * f;
                    C126015wR c126015wR = new C126015wR();
                    c126015wR.A01 = 0.0f;
                    c126015wR.A05 = 0.0f;
                    c126015wR.A02 = f4;
                    c126015wR.A00 = f4;
                    c126015wR.A03 = 180.0f;
                    c126015wR.A04 = 90.0f;
                    c125965wM.A05.add(c126015wR);
                    C126025wS c126025wS = new C126025wS(c126015wR);
                    float f5 = 90.0f + 180.0f;
                    C125965wM.A00(c125965wM, 180.0f);
                    c125965wM.A06.add(c126025wS);
                    c125965wM.A00 = f5;
                    float f6 = (0.0f + f4) * 0.5f;
                    float f7 = (f4 - 0.0f) / 2.0f;
                    double radians = Math.toRadians(f5);
                    c125965wM.A02 = (f7 * ((float) Math.cos(radians))) + f6;
                    c125965wM.A03 = f6 + (f7 * ((float) Math.sin(radians)));
                } else {
                    c125965wM.A02(fAgi * f, 180.0f, 180.0f - 90.0f);
                    double d = fAgi;
                    double d2 = f;
                    c125965wM.A01((float) (Math.sin(Math.toRadians(90.0d)) * d * d2), (float) (Math.sin(Math.toRadians(90.0f - 90.0f)) * d * d2));
                }
                int i3 = i2 + 1;
                float f8 = i3 * 90;
                matrixArr = this.A07;
                matrixArr[i2].reset();
                PointF pointF = this.A03;
                if (i2 == 1) {
                    f2 = rectF.right;
                } else if (i2 != 2) {
                    f2 = i2 != 3 ? rectF.right : rectF.left;
                    f3 = rectF.top;
                    pointF.set(f2, f3);
                    matrixArr[i2].setTranslate(pointF.x, pointF.y);
                    matrixArr[i2].preRotate(f8);
                    fArr = this.A05;
                    C125965wM c125965wM2 = c125965wMArr[i2];
                    fArr[0] = c125965wM2.A02;
                    fArr[1] = c125965wM2.A03;
                    matrixArr[i2].mapPoints(fArr);
                    matrixArr2 = this.A08;
                    matrixArr2[i2].reset();
                    matrixArr2[i2].setTranslate(fArr[0], fArr[1]);
                    matrixArr2[i2].preRotate((i2 + 1) * 90);
                    i2 = i3;
                    if (i3 < 4) {
                        break;
                    }
                    if (i3 == 1) {
                        interfaceC163307kE = c5z5.A01;
                    } else if (i3 == 2) {
                        interfaceC163307kE = c5z5.A00;
                    } else if (i3 == 3) {
                        interfaceC163307kE = c5z5.A02;
                    }
                } else {
                    f2 = rectF.left;
                }
                f3 = rectF.bottom;
                pointF.set(f2, f3);
                matrixArr[i2].setTranslate(pointF.x, pointF.y);
                matrixArr[i2].preRotate(f8);
                fArr = this.A05;
                C125965wM c125965wM22 = c125965wMArr[i2];
                fArr[0] = c125965wM22.A02;
                fArr[1] = c125965wM22.A03;
                matrixArr[i2].mapPoints(fArr);
                matrixArr2 = this.A08;
                matrixArr2[i2].reset();
                matrixArr2[i2].setTranslate(fArr[0], fArr[1]);
                matrixArr2[i2].preRotate((i2 + 1) * 90);
                i2 = i3;
                if (i3 < 4) {
                }
            }
        }
        do {
            C125965wM c125965wM3 = c125965wMArr[i];
            fArr[0] = 0.0f;
            fArr[1] = c125965wM3.A04;
            matrixArr[i].mapPoints(fArr);
            float f9 = fArr[0];
            float f10 = fArr[1];
            if (i == 0) {
                path.moveTo(f9, f10);
            } else {
                path.lineTo(f9, f10);
            }
            c125965wMArr[i].A03(matrixArr[i], path);
            if (interfaceC161637hR != null) {
                C125965wM c125965wM4 = c125965wMArr[i];
                Matrix matrix = matrixArr[i];
                C125895wF c125895wF = ((C125975wN) interfaceC161637hR).A00;
                Paint paint = C125895wF.A0M;
                c125895wF.A0F.set(i, false);
                AbstractC125925wI[] abstractC125925wIArr = c125895wF.A0G;
                C125965wM.A00(c125965wM4, c125965wM4.A01);
                abstractC125925wIArr[i] = new C126055wV(new Matrix(matrix), c125965wM4, new ArrayList(c125965wM4.A06));
            }
            int i4 = (i + 1) % 4;
            C125965wM c125965wM5 = c125965wMArr[i];
            fArr[0] = c125965wM5.A02;
            fArr[1] = c125965wM5.A03;
            matrixArr[i].mapPoints(fArr);
            float[] fArr2 = this.A06;
            C125965wM c125965wM6 = c125965wMArr[i4];
            fArr2[0] = 0.0f;
            fArr2[1] = c125965wM6.A04;
            matrixArr[i4].mapPoints(fArr2);
            float fMax = Math.max(((float) Math.hypot(fArr[0] - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
            C125965wM c125965wM7 = c125965wMArr[i];
            fArr[0] = c125965wM7.A02;
            fArr[1] = c125965wM7.A03;
            matrixArr[i].mapPoints(fArr);
            if (i == 1 || i == 3) {
                rectF.centerX();
            } else {
                rectF.centerY();
            }
            C125965wM c125965wM8 = this.A04;
            c125965wM8.A02(0.0f, 270.0f, 0.0f);
            c125965wM8.A01(fMax, 0.0f);
            Path path4 = this.A01;
            path4.reset();
            c125965wM8.A03(matrixArr2[i], path4);
            if (A00(path4, i) || A00(path4, i4)) {
                path4.op(path4, path3, Path.Op.DIFFERENCE);
                fArr[0] = 0.0f;
                fArr[1] = c125965wM8.A04;
                matrixArr2[i].mapPoints(fArr);
                path2.moveTo(fArr[0], fArr[1]);
                c125965wM8.A03(matrixArr2[i], path2);
            } else {
                c125965wM8.A03(matrixArr2[i], path);
            }
            if (interfaceC161637hR != null) {
                Matrix matrix2 = matrixArr2[i];
                C125895wF c125895wF2 = ((C125975wN) interfaceC161637hR).A00;
                Paint paint2 = C125895wF.A0M;
                c125895wF2.A0F.set(i + 4, false);
                AbstractC125925wI[] abstractC125925wIArr2 = c125895wF2.A0H;
                C125965wM.A00(c125965wM8, c125965wM8.A01);
                abstractC125925wIArr2[i] = new C126055wV(new Matrix(matrix2), c125965wM8, new ArrayList(c125965wM8.A06));
            }
            i++;
        } while (i < 4);
        path.close();
        path2.close();
        if (path2.isEmpty()) {
            return;
        }
        path.op(path2, Path.Op.UNION);
    }
}
