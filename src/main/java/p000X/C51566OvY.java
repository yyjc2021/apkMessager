package p000X;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;

/* renamed from: X.OvY, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51566OvY extends R1C {
    public int A00;
    public RectF A01;
    public AnonymousClass033 A02;
    public AnonymousClass033 A03;
    public AbstractC50930OhC A04;
    public AbstractC50930OhC A05;
    public AbstractC50930OhC A06;
    public Integer A07;
    public String A08;
    public boolean A09;
    public AnonymousClass600 A0A;

    private int[] A00(int[] iArr) {
        AnonymousClass600 anonymousClass600 = this.A0A;
        if (anonymousClass600 != null) {
            Integer[] numArr = (Integer[]) anonymousClass600.A06();
            int length = iArr.length;
            int length2 = numArr.length;
            int i = 0;
            if (length != length2) {
                iArr = new int[length2];
                while (i < length2) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            } else {
                while (i < length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            }
        }
        return iArr;
    }

    @Override // p000X.R1C, p000X.InterfaceC163447kT
    public void A7t(C50936OhI c50936OhI, Object obj) {
        super.A7t(c50936OhI, obj);
        if (obj == InterfaceC127285z9.A0f) {
            AnonymousClass600 anonymousClass600 = this.A0A;
            if (anonymousClass600 != null) {
                this.A0G.A0K.remove(anonymousClass600);
            }
            if (c50936OhI == null) {
                this.A0A = null;
                return;
            }
            AnonymousClass600 anonymousClass6002 = new AnonymousClass600(c50936OhI, null);
            this.A0A = anonymousClass6002;
            anonymousClass6002.A0B(this);
            this.A0G.A0A(this.A0A);
        }
    }

    @Override // p000X.R1C, p000X.InterfaceC165237nb
    public void APP(Canvas canvas, Matrix matrix, int i) {
        AnonymousClass033 anonymousClass033;
        long j;
        Shader radialGradient;
        if (this.A09) {
            return;
        }
        AcQ(matrix, this.A01, false);
        Integer num = this.A07;
        Integer num2 = C0RG.A00;
        float f = this.A06.A01;
        float f2 = this.A00;
        int iA0A = AbstractC36435HSq.A0A(f, f2);
        int iA0A2 = AbstractC36435HSq.A0A(this.A05.A01, f2);
        int iA0A3 = AbstractC36435HSq.A0A(this.A04.A01, f2);
        int i2 = iA0A != 0 ? 527 * iA0A : 17;
        if (iA0A2 != 0) {
            i2 = i2 * 31 * iA0A2;
        }
        if (iA0A3 != 0) {
            i2 = i2 * 31 * iA0A3;
        }
        if (num == num2) {
            anonymousClass033 = this.A02;
            j = i2;
            radialGradient = (Shader) anonymousClass033.A06(j);
            if (radialGradient == null) {
                PointF pointF = (PointF) this.A06.A06();
                PointF pointF2 = (PointF) this.A05.A06();
                C52847PuR c52847PuR = (C52847PuR) this.A04.A06();
                radialGradient = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, A00(c52847PuR.A01), c52847PuR.A00, Shader.TileMode.CLAMP);
                anonymousClass033.A0D(j, radialGradient);
            }
        } else {
            anonymousClass033 = this.A03;
            j = i2;
            radialGradient = (Shader) anonymousClass033.A06(j);
            if (radialGradient == null) {
                PointF pointF3 = (PointF) this.A06.A06();
                PointF pointF4 = (PointF) this.A05.A06();
                C52847PuR c52847PuR2 = (C52847PuR) this.A04.A06();
                int[] iArrA00 = A00(c52847PuR2.A01);
                float[] fArr = c52847PuR2.A00;
                radialGradient = new RadialGradient(pointF3.x, pointF3.y, (float) Math.hypot(pointF4.x - r10, pointF4.y - r11), iArrA00, fArr, Shader.TileMode.CLAMP);
                anonymousClass033.A0D(j, radialGradient);
            }
        }
        radialGradient.setLocalMatrix(matrix);
        super.A04.setShader(radialGradient);
        super.APP(canvas, matrix, i);
    }

    @Override // p000X.InterfaceC163437kS
    public String getName() {
        return this.A08;
    }
}
