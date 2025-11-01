package p000X;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.MotionEvent;

/* renamed from: X.Jrh */
/* loaded from: classes8.dex */
public abstract class AbstractC41917Jrh {
    public static final RectF A0B = new RectF(0.0f, 0.0f, 1.0f, 1.0f);
    public Matrix A00;
    public Matrix A01;
    public Matrix A02;
    public RectF A03;
    public RectF A04;
    public RectF A05;
    public RectF A06;
    public JQW A07;
    public InterfaceC44535KyH A08;
    public boolean A09;
    public float[] A0A;

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0020, code lost:
    
        if (r8 < ((r6 + r7) / 2.0f)) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static float A00(float f, float f2, float f3, float f4, float f5) {
        float f6 = f2 - f;
        float f7 = f4 - f3;
        if (f6 < Math.min(f5 - f3, f4 - f5) * 2.0f) {
            return f5 - ((f2 + f) / 2.0f);
        }
        if (f6 >= f7) {
            if (f <= f3) {
                if (f2 >= f4) {
                    return 0.0f;
                }
                return f4 - f2;
            }
            return f3 - f;
        }
    }

    public static void A01(AbstractC41917Jrh abstractC41917Jrh) {
        Matrix matrix = abstractC41917Jrh.A00;
        matrix.mapRect(abstractC41917Jrh.A05, abstractC41917Jrh.A03);
        InterfaceC44535KyH interfaceC44535KyH = abstractC41917Jrh.A08;
        if (interfaceC44535KyH == null || !abstractC41917Jrh.A09) {
            return;
        }
        interfaceC44535KyH.CbP(matrix);
    }

    public void A02() {
        C41861Jqh c41861Jqh = this.A07.A00;
        int i = 0;
        c41861Jqh.A02 = false;
        c41861Jqh.A00 = 0;
        do {
            c41861Jqh.A07[i] = -1;
            i++;
        } while (i < 2);
        this.A02.reset();
        this.A00.reset();
        A01(this);
    }

    public void A03(JQW jqw) {
        this.A02.set(this.A00);
        InterfaceC44535KyH interfaceC44535KyH = this.A08;
        if (interfaceC44535KyH == null || !this.A09) {
            return;
        }
        interfaceC44535KyH.CbO(this.A00);
    }

    public void A04(JQW jqw) {
        float fHypot;
        boolean z;
        Matrix matrix = this.A00;
        JQW jqw2 = this.A07;
        matrix.set(this.A02);
        C41861Jqh c41861Jqh = jqw2.A00;
        int i = c41861Jqh.A00;
        if (i < 2) {
            fHypot = 1.0f;
        } else {
            float[] fArr = c41861Jqh.A05;
            float f = fArr[1] - fArr[0];
            float[] fArr2 = c41861Jqh.A06;
            float f2 = fArr2[1] - fArr2[0];
            float[] fArr3 = c41861Jqh.A03;
            float f3 = fArr3[1] - fArr3[0];
            float[] fArr4 = c41861Jqh.A04;
            fHypot = ((float) Math.hypot(f3, fArr4[1] - fArr4[0])) / ((float) Math.hypot(f, f2));
        }
        matrix.postScale(fHypot, fHypot, JQW.A00(c41861Jqh.A05, i), JQW.A00(c41861Jqh.A06, i));
        C41861Jqh c41861Jqh2 = jqw2.A00;
        float[] fArr5 = c41861Jqh2.A05;
        int i2 = c41861Jqh2.A00;
        float fA00 = JQW.A00(fArr5, i2);
        float fA002 = JQW.A00(c41861Jqh2.A06, i2);
        boolean z2 = false;
        float[] fArr6 = this.A0A;
        matrix.getValues(fArr6);
        float f4 = fArr6[0];
        float fA01 = AbstractC36437HSs.A01(1.0f, f4, 2.0f);
        if (fA01 != f4) {
            float f5 = fA01 / f4;
            matrix.postScale(f5, f5, fA00, fA002);
            z2 = true;
        }
        C41861Jqh c41861Jqh3 = jqw2.A00;
        float[] fArr7 = c41861Jqh3.A03;
        int i3 = c41861Jqh3.A00;
        matrix.postTranslate(JQW.A00(fArr7, i3) - JQW.A00(c41861Jqh3.A05, i3), JQW.A00(c41861Jqh3.A04, i3) - JQW.A00(c41861Jqh3.A06, i3));
        RectF rectF = this.A04;
        RectF rectF2 = this.A03;
        rectF.set(rectF2);
        matrix.mapRect(rectF);
        float f6 = rectF.left;
        float f7 = rectF.right;
        RectF rectF3 = this.A06;
        float fA003 = A00(f6, f7, rectF3.left, rectF3.right, rectF2.centerX());
        float f8 = rectF.top;
        float f9 = rectF.bottom;
        RectF rectF4 = this.A06;
        float fA004 = A00(f8, f9, rectF4.top, rectF4.bottom, rectF2.centerY());
        if (fA003 == 0.0f && fA004 == 0.0f) {
            z = false;
        } else {
            matrix.postTranslate(fA003, fA004);
            z = true;
        }
        boolean z3 = z | z2;
        A01(this);
        if (z3) {
            C41861Jqh c41861Jqh4 = this.A07.A00;
            if (c41861Jqh4.A02) {
                C41861Jqh.A01(c41861Jqh4);
                int i4 = 0;
                do {
                    c41861Jqh4.A05[i4] = c41861Jqh4.A03[i4];
                    c41861Jqh4.A06[i4] = c41861Jqh4.A04[i4];
                    i4++;
                } while (i4 < 2);
                C41861Jqh.A00(c41861Jqh4);
            }
        }
    }

    public boolean A05() {
        Matrix matrix = this.A00;
        float[] fArr = this.A0A;
        matrix.getValues(fArr);
        fArr[0] = fArr[0] - 1.0f;
        fArr[4] = fArr[4] - 1.0f;
        fArr[8] = fArr[8] - 1.0f;
        int i = 0;
        while (Math.abs(fArr[i]) <= 0.001f) {
            i++;
            if (i >= 9) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A06(MotionEvent motionEvent) {
        JQW jqw;
        AbstractC41917Jrh abstractC41917Jrh;
        motionEvent.getAction();
        if (!this.A09) {
            return false;
        }
        C41861Jqh c41861Jqh = this.A07.A00;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0 || actionMasked == 1) {
            motionEvent.getPointerCount();
            motionEvent.getActionMasked();
            C41861Jqh.A01(c41861Jqh);
            int i = 0;
            c41861Jqh.A00 = 0;
            do {
                int i2 = i;
                int pointerCount = motionEvent.getPointerCount();
                int actionMasked2 = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                if ((actionMasked2 == 1 || actionMasked2 == 6) && i >= actionIndex) {
                    i2 = i + 1;
                }
                if (i2 >= pointerCount) {
                    i2 = -1;
                }
                if (i2 == -1) {
                    c41861Jqh.A07[i] = -1;
                } else {
                    c41861Jqh.A07[i] = motionEvent.getPointerId(i2);
                    float[] fArr = c41861Jqh.A03;
                    float[] fArr2 = c41861Jqh.A05;
                    float x = motionEvent.getX(i2);
                    fArr2[i] = x;
                    fArr[i] = x;
                    float[] fArr3 = c41861Jqh.A04;
                    float[] fArr4 = c41861Jqh.A06;
                    float y = motionEvent.getY(i2);
                    fArr4[i] = y;
                    fArr3[i] = y;
                    c41861Jqh.A00++;
                }
                i++;
            } while (i < 2);
            if (c41861Jqh.A00 > 0) {
                C41861Jqh.A00(c41861Jqh);
                return true;
            }
        } else if (actionMasked == 2) {
            int i3 = 0;
            do {
                int iFindPointerIndex = motionEvent.findPointerIndex(c41861Jqh.A07[i3]);
                if (iFindPointerIndex != -1) {
                    c41861Jqh.A03[i3] = motionEvent.getX(iFindPointerIndex);
                    c41861Jqh.A04[i3] = motionEvent.getY(iFindPointerIndex);
                }
                i3++;
            } while (i3 < 2);
            if (!c41861Jqh.A02 && c41861Jqh.A00 > 0) {
                C41861Jqh.A00(c41861Jqh);
            }
            if (c41861Jqh.A02 && (jqw = c41861Jqh.A01) != null && (abstractC41917Jrh = jqw.A01) != null) {
                abstractC41917Jrh.A04(jqw);
                return true;
            }
        } else if (actionMasked == 3) {
            C41861Jqh.A01(c41861Jqh);
            int i4 = 0;
            c41861Jqh.A02 = false;
            c41861Jqh.A00 = 0;
            do {
                c41861Jqh.A07[i4] = -1;
                i4++;
            } while (i4 < 2);
        } else if (actionMasked == 5 || actionMasked == 6) {
        }
        return true;
    }
}
