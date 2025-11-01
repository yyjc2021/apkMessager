package p000X;

import android.graphics.Matrix;
import android.graphics.PointF;
import java.util.Collections;

/* renamed from: X.5zt */
/* loaded from: classes4.dex */
public final class C127665zt {
    public AbstractC50930OhC A00;
    public AbstractC50930OhC A01;
    public AbstractC50930OhC A02;
    public AbstractC50930OhC A03;
    public AbstractC50930OhC A04;
    public AbstractC50930OhC A05;
    public AbstractC50930OhC A06;
    public C127705zx A07;
    public C127705zx A08;
    public final float[] A09;
    public final Matrix A0A = new Matrix();
    public final Matrix A0B;
    public final Matrix A0C;
    public final Matrix A0D;
    public final boolean A0E;

    public C127665zt(C5N9 c5n9) {
        C5N4 c5n4 = c5n9.A07;
        this.A00 = c5n4 == null ? null : c5n4.AJX();
        InterfaceC164097lZ interfaceC164097lZ = c5n9.A09;
        this.A03 = interfaceC164097lZ == null ? null : interfaceC164097lZ.AJX();
        C5N7 c5n7 = c5n9.A08;
        this.A05 = c5n7 == null ? null : c5n7.AJX();
        C5N0 c5n0 = c5n9.A02;
        this.A04 = c5n0 == null ? null : new C127705zx(c5n0.A00);
        C5N0 c5n02 = c5n9.A03;
        C127705zx c127705zx = c5n02 == null ? null : new C127705zx(c5n02.A00);
        this.A07 = c127705zx;
        this.A0E = c5n9.A00;
        if (c127705zx != null) {
            this.A0B = new Matrix();
            this.A0C = new Matrix();
            this.A0D = new Matrix();
            this.A09 = new float[9];
        }
        C5N0 c5n03 = c5n9.A04;
        this.A08 = c5n03 == null ? null : new C127705zx(c5n03.A00);
        C112075My c112075My = c5n9.A06;
        if (c112075My != null) {
            this.A02 = new AnonymousClass602(c112075My.A00);
        }
        C5N0 c5n04 = c5n9.A05;
        if (c5n04 != null) {
            this.A06 = new C127705zx(c5n04.A00);
        } else {
            this.A06 = null;
        }
        C5N0 c5n05 = c5n9.A01;
        if (c5n05 != null) {
            this.A01 = new C127705zx(c5n05.A00);
        } else {
            this.A01 = null;
        }
    }

    public Matrix A00() {
        float fA00;
        PointF pointF;
        C5N6 c5n6;
        float[] fArr;
        PointF pointF2;
        Matrix matrix = this.A0A;
        matrix.reset();
        AbstractC50930OhC abstractC50930OhC = this.A03;
        if (abstractC50930OhC != null && (pointF2 = (PointF) abstractC50930OhC.A06()) != null) {
            float f = pointF2.x;
            if (f != 0.0f || pointF2.y != 0.0f) {
                matrix.preTranslate(f, pointF2.y);
            }
        }
        if (!this.A0E) {
            AbstractC50930OhC abstractC50930OhC2 = this.A04;
            if (abstractC50930OhC2 != null) {
                fA00 = abstractC50930OhC2 instanceof AnonymousClass600 ? C18N.A00(abstractC50930OhC2.A06()) : ((C127705zx) abstractC50930OhC2).A0D();
                if (fA00 != 0.0f) {
                    matrix.preRotate(fA00);
                }
            }
        } else if (abstractC50930OhC != null) {
            float f2 = abstractC50930OhC.A01;
            PointF pointF3 = (PointF) abstractC50930OhC.A06();
            float f3 = pointF3.x;
            float f4 = pointF3.y;
            abstractC50930OhC.A0A(1.0E-4f + f2);
            PointF pointF4 = (PointF) abstractC50930OhC.A06();
            abstractC50930OhC.A0A(f2);
            fA00 = (float) Math.toDegrees(Math.atan2(pointF4.y - f4, pointF4.x - f3));
            matrix.preRotate(fA00);
        }
        if (this.A07 != null) {
            float fCos = this.A08 == null ? 0.0f : (float) Math.cos(Math.toRadians((-r0.A0D()) + 90.0f));
            float fSin = this.A08 == null ? 1.0f : (float) Math.sin(Math.toRadians((-r0.A0D()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(r2.A0D()));
            int i = 0;
            do {
                fArr = this.A09;
                fArr[i] = 0.0f;
                i++;
            } while (i < 9);
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f5 = -fSin;
            fArr[3] = f5;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            Matrix matrix2 = this.A0B;
            matrix2.setValues(fArr);
            int i2 = 0;
            do {
                fArr[i2] = 0.0f;
                i2++;
            } while (i2 < 9);
            fArr[0] = 1.0f;
            fArr[3] = fTan;
            fArr[4] = 1.0f;
            fArr[8] = 1.0f;
            Matrix matrix3 = this.A0C;
            matrix3.setValues(fArr);
            int i3 = 0;
            do {
                fArr[i3] = 0.0f;
                i3++;
            } while (i3 < 9);
            fArr[0] = fCos;
            fArr[1] = f5;
            fArr[3] = fSin;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            Matrix matrix4 = this.A0D;
            matrix4.setValues(fArr);
            matrix3.preConcat(matrix2);
            matrix4.preConcat(matrix3);
            matrix.preConcat(matrix4);
        }
        AbstractC50930OhC abstractC50930OhC3 = this.A05;
        if (abstractC50930OhC3 != null && (c5n6 = (C5N6) abstractC50930OhC3.A06()) != null) {
            float f6 = c5n6.A00;
            if (f6 != 1.0f || c5n6.A01 != 1.0f) {
                matrix.preScale(f6, c5n6.A01);
            }
        }
        AbstractC50930OhC abstractC50930OhC4 = this.A00;
        if (abstractC50930OhC4 != null && (pointF = (PointF) abstractC50930OhC4.A06()) != null) {
            float f7 = pointF.x;
            if (f7 != 0.0f || pointF.y != 0.0f) {
                matrix.preTranslate(-f7, -pointF.y);
            }
        }
        return matrix;
    }

    public Matrix A01(float f) {
        float f2;
        AbstractC50930OhC abstractC50930OhC = this.A03;
        PointF pointF = abstractC50930OhC == null ? null : (PointF) abstractC50930OhC.A06();
        AbstractC50930OhC abstractC50930OhC2 = this.A05;
        C5N6 c5n6 = abstractC50930OhC2 == null ? null : (C5N6) abstractC50930OhC2.A06();
        Matrix matrix = this.A0A;
        matrix.reset();
        if (pointF != null) {
            matrix.preTranslate(pointF.x * f, pointF.y * f);
        }
        if (c5n6 != null) {
            double d = f;
            matrix.preScale((float) Math.pow(c5n6.A00, d), (float) Math.pow(c5n6.A01, d));
        }
        AbstractC50930OhC abstractC50930OhC3 = this.A04;
        if (abstractC50930OhC3 != null) {
            float fA00 = C18N.A00(abstractC50930OhC3.A06());
            AbstractC50930OhC abstractC50930OhC4 = this.A00;
            PointF pointF2 = abstractC50930OhC4 != null ? (PointF) abstractC50930OhC4.A06() : null;
            float f3 = fA00 * f;
            float f4 = 0.0f;
            if (pointF2 == null) {
                f2 = 0.0f;
            } else {
                f2 = pointF2.x;
                f4 = pointF2.y;
            }
            matrix.preRotate(f3, f2, f4);
        }
        return matrix;
    }

    public void A02(InterfaceC55614Rlb interfaceC55614Rlb) {
        AbstractC50930OhC abstractC50930OhC = this.A02;
        if (abstractC50930OhC != null) {
            abstractC50930OhC.A0B(interfaceC55614Rlb);
        }
        AbstractC50930OhC abstractC50930OhC2 = this.A06;
        if (abstractC50930OhC2 != null) {
            abstractC50930OhC2.A0B(interfaceC55614Rlb);
        }
        AbstractC50930OhC abstractC50930OhC3 = this.A01;
        if (abstractC50930OhC3 != null) {
            abstractC50930OhC3.A0B(interfaceC55614Rlb);
        }
        AbstractC50930OhC abstractC50930OhC4 = this.A00;
        if (abstractC50930OhC4 != null) {
            abstractC50930OhC4.A0B(interfaceC55614Rlb);
        }
        AbstractC50930OhC abstractC50930OhC5 = this.A03;
        if (abstractC50930OhC5 != null) {
            abstractC50930OhC5.A0B(interfaceC55614Rlb);
        }
        AbstractC50930OhC abstractC50930OhC6 = this.A05;
        if (abstractC50930OhC6 != null) {
            abstractC50930OhC6.A0B(interfaceC55614Rlb);
        }
        AbstractC50930OhC abstractC50930OhC7 = this.A04;
        if (abstractC50930OhC7 != null) {
            abstractC50930OhC7.A0B(interfaceC55614Rlb);
        }
        C127705zx c127705zx = this.A07;
        if (c127705zx != null) {
            c127705zx.A0B(interfaceC55614Rlb);
        }
        C127705zx c127705zx2 = this.A08;
        if (c127705zx2 != null) {
            c127705zx2.A0B(interfaceC55614Rlb);
        }
    }

    public void A03(AbstractC50929OhB abstractC50929OhB) {
        abstractC50929OhB.A0A(this.A02);
        abstractC50929OhB.A0A(this.A06);
        abstractC50929OhB.A0A(this.A01);
        abstractC50929OhB.A0A(this.A00);
        abstractC50929OhB.A0A(this.A03);
        abstractC50929OhB.A0A(this.A05);
        abstractC50929OhB.A0A(this.A04);
        abstractC50929OhB.A0A(this.A07);
        abstractC50929OhB.A0A(this.A08);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v11, types: [X.OhC] */
    /* JADX WARN: Type inference failed for: r3v4, types: [X.OhC] */
    /* JADX WARN: Type inference failed for: r3v5, types: [X.OhC] */
    /* JADX WARN: Type inference failed for: r3v6, types: [X.OhC] */
    /* JADX WARN: Type inference failed for: r3v7, types: [X.OhC] */
    /* JADX WARN: Type inference failed for: r3v8, types: [X.OhC] */
    /* JADX WARN: Type inference failed for: r3v9, types: [X.OhC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A04(C50936OhI c50936OhI, Object obj) {
        C127715zy c127715zy;
        C127705zx c127705zx;
        if (obj == InterfaceC127285z9.A06) {
            ?? r3 = this.A00;
            c127705zx = r3;
            if (r3 == 0) {
                this.A00 = new AnonymousClass600(c50936OhI, new PointF());
                return true;
            }
        } else if (obj == InterfaceC127285z9.A07) {
            ?? r32 = this.A03;
            c127705zx = r32;
            if (r32 == 0) {
                this.A03 = new AnonymousClass600(c50936OhI, new PointF());
                return true;
            }
        } else {
            if (obj == InterfaceC127285z9.A0U) {
                AbstractC50930OhC abstractC50930OhC = this.A03;
                if (abstractC50930OhC instanceof C127715zy) {
                    c127715zy = (C127715zy) abstractC50930OhC;
                    C50936OhI c50936OhI2 = c127715zy.A00;
                    if (c50936OhI2 != null) {
                        c50936OhI2.A00 = null;
                    }
                    c127715zy.A00 = c50936OhI;
                }
                if (c50936OhI != null) {
                    return true;
                }
                c50936OhI.A00 = c127715zy;
                return true;
            }
            if (obj == InterfaceC127285z9.A0V) {
                AbstractC50930OhC abstractC50930OhC2 = this.A03;
                if (abstractC50930OhC2 instanceof C127715zy) {
                    c127715zy = (C127715zy) abstractC50930OhC2;
                    C50936OhI c50936OhI3 = c127715zy.A01;
                    if (c50936OhI3 != null) {
                        c50936OhI3.A00 = null;
                    }
                    c127715zy.A01 = c50936OhI;
                    if (c50936OhI != null) {
                    }
                }
            }
            if (obj == InterfaceC127285z9.A09) {
                ?? r33 = this.A05;
                c127705zx = r33;
                if (r33 == 0) {
                    this.A05 = new AnonymousClass600(c50936OhI, new C5N6());
                    return true;
                }
            } else if (obj == InterfaceC127285z9.A0W) {
                ?? r34 = this.A04;
                c127705zx = r34;
                if (r34 == 0) {
                    this.A04 = new AnonymousClass600(c50936OhI, Float.valueOf(0.0f));
                    return true;
                }
            } else if (obj == InterfaceC127285z9.A0e) {
                ?? r35 = this.A02;
                c127705zx = r35;
                if (r35 == 0) {
                    this.A02 = new AnonymousClass600(c50936OhI, 100);
                    return true;
                }
            } else if (obj == InterfaceC127285z9.A0Z) {
                ?? r36 = this.A06;
                c127705zx = r36;
                if (r36 == 0) {
                    this.A06 = new AnonymousClass600(c50936OhI, Float.valueOf(100.0f));
                    return true;
                }
            } else if (obj == InterfaceC127285z9.A0T) {
                ?? r37 = this.A01;
                c127705zx = r37;
                if (r37 == 0) {
                    this.A01 = new AnonymousClass600(c50936OhI, Float.valueOf(100.0f));
                    return true;
                }
            } else if (obj == InterfaceC127285z9.A0X) {
                C127705zx c127705zx2 = this.A07;
                c127705zx = c127705zx2;
                if (c127705zx2 == null) {
                    C127705zx c127705zx3 = new C127705zx(Collections.singletonList(new C112065Mx(Float.valueOf(0.0f))));
                    this.A07 = c127705zx3;
                    c127705zx = c127705zx3;
                }
            } else {
                if (obj != InterfaceC127285z9.A0Y) {
                    return false;
                }
                C127705zx c127705zx4 = this.A08;
                c127705zx = c127705zx4;
                if (c127705zx4 == null) {
                    C127705zx c127705zx5 = new C127705zx(Collections.singletonList(new C112065Mx(Float.valueOf(0.0f))));
                    this.A08 = c127705zx5;
                    c127705zx = c127705zx5;
                }
            }
        }
        c127705zx.A0C(c50936OhI);
        return true;
    }
}
