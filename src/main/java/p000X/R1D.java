package p000X;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import java.util.List;

/* loaded from: classes10.dex */
public final class R1D implements InterfaceC55614Rlb, InterfaceC165237nb, InterfaceC165247nc {
    public float A00;
    public int A01;
    public Paint A02;
    public Path A03;
    public RectF A04;
    public AnonymousClass033 A05;
    public AnonymousClass033 A06;
    public C5MC A07;
    public AbstractC50930OhC A08;
    public AbstractC50930OhC A09;
    public AbstractC50930OhC A0A;
    public AbstractC50930OhC A0B;
    public AbstractC50930OhC A0C;
    public R1B A0D;
    public AbstractC50929OhB A0E;
    public Integer A0F;
    public String A0G;
    public List A0H;
    public boolean A0I;
    public AbstractC50930OhC A0J;
    public AnonymousClass600 A0K;

    private int[] A00(int[] iArr) {
        AnonymousClass600 anonymousClass600 = this.A0K;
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

    @Override // p000X.InterfaceC163447kT
    public void A7t(C50936OhI c50936OhI, Object obj) {
        R1B r1b;
        AbstractC50930OhC abstractC50930OhC;
        R1B r1b2;
        R1B r1b3;
        R1B r1b4;
        R1B r1b5;
        AbstractC50929OhB abstractC50929OhB;
        AbstractC50930OhC abstractC50930OhC2;
        if (obj != InterfaceC127285z9.A0c) {
            if (obj == InterfaceC127285z9.A01) {
                AbstractC50930OhC abstractC50930OhC3 = this.A0J;
                if (abstractC50930OhC3 != null) {
                    this.A0E.A0K.remove(abstractC50930OhC3);
                }
                if (c50936OhI == null) {
                    this.A0J = null;
                    return;
                }
                AnonymousClass600 anonymousClass600 = new AnonymousClass600(c50936OhI, null);
                this.A0J = anonymousClass600;
                anonymousClass600.A0B(this);
                abstractC50929OhB = this.A0E;
                abstractC50930OhC2 = this.A0J;
            } else if (obj == InterfaceC127285z9.A0f) {
                AnonymousClass600 anonymousClass6002 = this.A0K;
                if (anonymousClass6002 != null) {
                    this.A0E.A0K.remove(anonymousClass6002);
                }
                if (c50936OhI == null) {
                    this.A0K = null;
                    return;
                }
                this.A05.A08();
                this.A06.A08();
                AnonymousClass600 anonymousClass6003 = new AnonymousClass600(c50936OhI, null);
                this.A0K = anonymousClass6003;
                anonymousClass6003.A0B(this);
                abstractC50929OhB = this.A0E;
                abstractC50930OhC2 = this.A0K;
            } else if (obj == InterfaceC127285z9.A0B) {
                abstractC50930OhC = this.A08;
                if (abstractC50930OhC == null) {
                    AnonymousClass600 anonymousClass6004 = new AnonymousClass600(c50936OhI, null);
                    this.A08 = anonymousClass6004;
                    anonymousClass6004.A0B(this);
                    abstractC50929OhB = this.A0E;
                    abstractC50930OhC2 = this.A08;
                }
            } else if (obj == InterfaceC127285z9.A0b && (r1b5 = this.A0D) != null) {
                abstractC50930OhC = r1b5.A01;
            } else {
                if (obj == InterfaceC127285z9.A0F && (r1b4 = this.A0D) != null) {
                    r1b4.A01(c50936OhI);
                    return;
                }
                if (obj == InterfaceC127285z9.A0D && (r1b3 = this.A0D) != null) {
                    abstractC50930OhC = r1b3.A02;
                } else if (obj == InterfaceC127285z9.A0E && (r1b2 = this.A0D) != null) {
                    abstractC50930OhC = r1b2.A03;
                } else if (obj != InterfaceC127285z9.A0G || (r1b = this.A0D) == null) {
                    return;
                } else {
                    abstractC50930OhC = r1b.A04;
                }
            }
            abstractC50929OhB.A0A(abstractC50930OhC2);
            return;
        }
        abstractC50930OhC = this.A0B;
        abstractC50930OhC.A0C(c50936OhI);
    }

    @Override // p000X.InterfaceC165237nb
    public void APP(Canvas canvas, Matrix matrix, int i) {
        AnonymousClass033 anonymousClass033;
        long j;
        Shader radialGradient;
        BlurMaskFilter blurMaskFilter;
        if (this.A0I) {
            return;
        }
        Path path = this.A03;
        path.reset();
        int i2 = 0;
        while (true) {
            List list = this.A0H;
            if (i2 >= list.size()) {
                break;
            }
            InterfaceC56115RwF.A00(matrix, path, list, i2);
            i2++;
        }
        path.computeBounds(this.A04, false);
        Integer num = this.A0F;
        Integer num2 = C0RG.A00;
        float f = this.A0C.A01;
        float f2 = this.A01;
        int iA0A = AbstractC36435HSq.A0A(f, f2);
        int iA0A2 = AbstractC36435HSq.A0A(this.A0A.A01, f2);
        int iA0A3 = AbstractC36435HSq.A0A(this.A09.A01, f2);
        int i3 = iA0A != 0 ? 527 * iA0A : 17;
        if (iA0A2 != 0) {
            i3 = i3 * 31 * iA0A2;
        }
        if (iA0A3 != 0) {
            i3 = i3 * 31 * iA0A3;
        }
        if (num == num2) {
            anonymousClass033 = this.A05;
            j = i3;
            radialGradient = (Shader) anonymousClass033.A06(j);
            if (radialGradient == null) {
                PointF pointF = (PointF) this.A0C.A06();
                PointF pointF2 = (PointF) this.A0A.A06();
                C52847PuR c52847PuR = (C52847PuR) this.A09.A06();
                radialGradient = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, A00(c52847PuR.A01), c52847PuR.A00, Shader.TileMode.CLAMP);
                anonymousClass033.A0D(j, radialGradient);
            }
        } else {
            anonymousClass033 = this.A06;
            j = i3;
            radialGradient = (Shader) anonymousClass033.A06(j);
            if (radialGradient == null) {
                PointF pointF3 = (PointF) this.A0C.A06();
                PointF pointF4 = (PointF) this.A0A.A06();
                C52847PuR c52847PuR2 = (C52847PuR) this.A09.A06();
                int[] iArrA00 = A00(c52847PuR2.A01);
                float[] fArr = c52847PuR2.A00;
                float f3 = pointF3.x;
                float f4 = pointF3.y;
                float fHypot = (float) Math.hypot(pointF4.x - f3, pointF4.y - f4);
                if (fHypot <= 0.0f) {
                    fHypot = 0.001f;
                }
                radialGradient = new RadialGradient(f3, f4, fHypot, iArrA00, fArr, Shader.TileMode.CLAMP);
                anonymousClass033.A0D(j, radialGradient);
            }
        }
        radialGradient.setLocalMatrix(matrix);
        Paint paint = this.A02;
        paint.setShader(radialGradient);
        AbstractC50864Ofz.A1L(paint, this.A0J);
        AbstractC50930OhC abstractC50930OhC = this.A08;
        if (abstractC50930OhC != null) {
            float fA01 = AbstractC50930OhC.A01(abstractC50930OhC);
            if (fA01 != 0.0f) {
                blurMaskFilter = fA01 != this.A00 ? new BlurMaskFilter(fA01, BlurMaskFilter.Blur.NORMAL) : null;
                this.A00 = fA01;
            }
            paint.setMaskFilter(blurMaskFilter);
            this.A00 = fA01;
        }
        R1B r1b = this.A0D;
        if (r1b != null) {
            r1b.A00(paint);
        }
        PointF pointF5 = C5NB.A00;
        paint.setAlpha(AbstractC50864Ofz.A04(255, (int) ((((i / 255.0f) * AnonymousClass001.A01(this.A0B.A06())) / 100.0f) * 255.0f), 0));
        canvas.drawPath(path, paint);
    }

    @Override // p000X.InterfaceC165237nb
    public void AcQ(Matrix matrix, RectF rectF, boolean z) {
        Path path = this.A03;
        path.reset();
        int i = 0;
        while (true) {
            List list = this.A0H;
            if (i >= list.size()) {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            } else {
                InterfaceC56115RwF.A00(matrix, path, list, i);
                i++;
            }
        }
    }

    @Override // p000X.InterfaceC55614Rlb
    public void CdE() {
        this.A07.invalidateSelf();
    }

    @Override // p000X.InterfaceC163447kT
    public void CsI(C127275z8 c127275z8, C127275z8 c127275z82, List list, int i) {
        C5NB.A02(this, c127275z8, c127275z82, list, i);
    }

    @Override // p000X.InterfaceC163437kS
    public void Cxo(List list, List list2) {
        for (int i = 0; i < list2.size(); i++) {
            Object obj = list2.get(i);
            if (obj instanceof InterfaceC56115RwF) {
                this.A0H.add(obj);
            }
        }
    }

    @Override // p000X.InterfaceC163437kS
    public String getName() {
        return this.A0G;
    }
}
