package p000X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.Collection;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ju7 */
/* loaded from: classes8.dex */
public final class C42027Ju7 {
    public static final RectF A0P = new RectF(0.0f, 0.0f, 1.0f, 1.0f);
    public float A00;
    public float A01;
    public float A03;
    public C111895Mg A04;
    public boolean A05;
    public boolean A07;
    public final C41887Jr8 A0F;
    public final ValueAnimator A0L;
    public final GestureDetector A0O;
    public boolean A06 = true;
    public float A02 = 4.0f;
    public final RectF A0E = AbstractC36435HSq.A0a();
    public final RectF A0C = AbstractC36435HSq.A0a();
    public final RectF A0D = AbstractC36435HSq.A0a();
    public final Matrix A09 = AbstractC36435HSq.A0T();
    public final Matrix A0A = AbstractC36435HSq.A0T();
    public final Matrix A08 = AbstractC36435HSq.A0T();
    public final Matrix A0M = AbstractC36435HSq.A0T();
    public final float[] A0K = new float[9];
    public final RectF A0N = AbstractC36435HSq.A0a();
    public final float[] A0I = new float[9];
    public final float[] A0J = new float[9];
    public final float[] A0G = new float[9];
    public final float[] A0H = new float[9];
    public final Matrix A0B = AbstractC36435HSq.A0T();

    public C42027Ju7() {
        C37207HkP c37207HkP = new C37207HkP();
        c37207HkP.A03 = this;
        c37207HkP.A02 = new PointF();
        c37207HkP.A01 = new PointF();
        c37207HkP.A00 = 1.0f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        GestureDetector gestureDetector = new GestureDetector((Context) null, c37207HkP);
        gestureDetector.setIsLongpressEnabled(false);
        this.A0O = gestureDetector;
        float[] fArrA1Y = AbstractC36435HSq.A1Y();
        // fill-array-data instruction
        fArrA1Y[0] = 0.0f;
        fArrA1Y[1] = 1.0f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArrA1Y);
        AbstractC36437HSs.A1A(valueAnimatorOfFloat);
        this.A0L = valueAnimatorOfFloat;
        C41887Jr8 c41887Jr8 = new C41887Jr8();
        c41887Jr8.A01 = this;
        this.A0F = c41887Jr8;
        this.A00 = 1.0f;
        this.A07 = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0020, code lost:
    
        if (r8 < ((r6 + r7) / 2.0f)) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final float A00(float f, float f2, float f3, float f4, float f5) {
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

    public static final void A01(Matrix matrix, C42027Ju7 c42027Ju7) {
        Matrix matrix2 = c42027Ju7.A08;
        if (!C24750yX.areEqual(matrix2, matrix)) {
            matrix2.set(matrix);
        }
        A03(c42027Ju7);
    }

    public static final void A02(Matrix matrix, C42027Ju7 c42027Ju7, long j) {
        A04(c42027Ju7);
        if (j <= 0) {
            throw AnonymousClass001.A0L("Duration must be > 0 for animated transform.");
        }
        if (c42027Ju7.A05) {
            throw AnonymousClass001.A0P("Already animating.");
        }
        c42027Ju7.A05 = true;
        ValueAnimator valueAnimator = c42027Ju7.A0L;
        valueAnimator.setDuration(j);
        c42027Ju7.A08.getValues(c42027Ju7.A0I);
        matrix.getValues(c42027Ju7.A0J);
        C36458HTw.A03(valueAnimator, c42027Ju7, 12);
        C36896Hf6.A00(valueAnimator, c42027Ju7, 10);
        C0ID.A00(valueAnimator);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A03(C42027Ju7 c42027Ju7) {
        C111895Mg c111895Mg;
        C42662KGg c42662KGg;
        c42027Ju7.A08.mapRect(c42027Ju7.A0D, c42027Ju7.A0C);
        if (!c42027Ju7.A07 || (c111895Mg = c42027Ju7.A04) == null) {
            return;
        }
        c111895Mg.A01++;
        Drawable drawableAPs = c111895Mg.A05.APs();
        if (drawableAPs instanceof C7n7) {
            ((C7n7) drawableAPs).AHc();
        }
        if (c111895Mg.A00 == 0 && drawableAPs != 0) {
            drawableAPs.invalidateSelf();
        }
        JMT jmt = c111895Mg.A03;
        if (jmt == null || (c42662KGg = jmt.A00.A02) == null) {
            return;
        }
        c42662KGg.CbP(c111895Mg.A04.A08);
    }

    public static final void A04(C42027Ju7 c42027Ju7) {
        if (c42027Ju7.A05) {
            ValueAnimator valueAnimator = c42027Ju7.A0L;
            valueAnimator.cancel();
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.removeAllListeners();
        }
    }

    public static final boolean A05(Matrix matrix, C42027Ju7 c42027Ju7) {
        RectF rectF = c42027Ju7.A0N;
        rectF.set(c42027Ju7.A0C);
        matrix.mapRect(rectF);
        float f = rectF.left;
        float f2 = rectF.right;
        RectF rectF2 = c42027Ju7.A0E;
        float fA00 = A00(f, f2, rectF2.left, rectF2.right, rectF2.centerX());
        float fA002 = A00(rectF.top, rectF.bottom, rectF2.top, rectF2.bottom, rectF2.centerY());
        if (fA00 == 0.0f && fA002 == 0.0f) {
            return false;
        }
        matrix.postTranslate(fA00, fA002);
        return true;
    }

    public static final boolean A06(Matrix matrix, C42027Ju7 c42027Ju7, float f, float f2) {
        float[] fArr = c42027Ju7.A0K;
        matrix.getValues(fArr);
        float f3 = fArr[0];
        float f4 = fArr[3];
        float fSqrt = (float) Math.sqrt((f3 * f3) + (f4 * f4));
        float f5 = c42027Ju7.A03;
        if (f5 == 0.0f) {
            f5 = c42027Ju7.A00;
        }
        float fA01 = AbstractC36437HSs.A01(f5, fSqrt, c42027Ju7.A02);
        if (fA01 == fSqrt) {
            return false;
        }
        float f6 = fA01 / fSqrt;
        matrix.postScale(f6, f6, f, f2);
        return true;
    }

    public final float A07() {
        Matrix matrix = this.A08;
        float[] fArr = this.A0K;
        matrix.getValues(fArr);
        float f = fArr[0];
        float f2 = fArr[3];
        return (float) Math.sqrt((f * f) + (f2 * f2));
    }

    public final PointF A08(PointF pointF) {
        float[] fArr = this.A0K;
        fArr[0] = pointF.x;
        fArr[1] = pointF.y;
        Matrix matrix = this.A08;
        Matrix matrix2 = this.A0M;
        matrix.invert(matrix2);
        matrix2.mapPoints(fArr, 0, fArr, 0, 1);
        RectF rectF = this.A0C;
        fArr[0] = (fArr[0] - rectF.left) / rectF.width();
        float fHeight = (fArr[1] - rectF.top) / rectF.height();
        fArr[1] = fHeight;
        return AbstractC36435HSq.A0X(fArr[0], fHeight);
    }

    public final void A09(PointF pointF, PointF pointF2, float f, long j) {
        float fMin = f;
        Matrix matrix = this.A0B;
        matrix.reset();
        if (f == 0.0f) {
            float f2 = pointF.x;
            float f3 = pointF2.x;
            RectF rectF = this.A0E;
            float fWidth = f3 / rectF.width();
            float fA01 = AbstractC066207a.A01(f2, 0.001f, 0.999f);
            float fMax = Math.max(fWidth / fA01, (1.0f - fWidth) / (1.0f - fA01));
            float f4 = pointF.y;
            float fHeight = pointF2.y / rectF.height();
            float fA012 = AbstractC066207a.A01(f4, 0.001f, 0.999f);
            fMin = Math.min(Math.max(2.0f, Math.max(fMax, Math.max(fHeight / fA012, (1.0f - fHeight) / (1.0f - fA012)))), 2.0f);
        }
        matrix.setScale(fMin, fMin, 0.0f, 0.0f);
        A06(matrix, this, 0.0f, 0.0f);
        float[] fArr = this.A0K;
        fArr[0] = pointF.x;
        fArr[1] = pointF.y;
        RectF rectF2 = this.A0C;
        fArr[0] = (fArr[0] * rectF2.width()) + rectF2.left;
        fArr[1] = (fArr[1] * rectF2.height()) + rectF2.top;
        matrix.mapPoints(fArr, 2, fArr, 0, 1);
        matrix.postTranslate(pointF2.x - fArr[2], pointF2.y - fArr[3]);
        A05(matrix, this);
        if (j > 0) {
            A02(matrix, this, j);
            return;
        }
        A04(this);
        A01(matrix, this);
        this.A0F.A02();
    }

    public final boolean A0A() {
        Matrix matrix = this.A08;
        float[] fArr = this.A0K;
        matrix.getValues(fArr);
        C24750yX.A0G(fArr, 0);
        Iterable c066307b = new C066307b(0, 8);
        if (!(c066307b instanceof Collection) || !((Collection) c066307b).isEmpty()) {
            Iterator it = c066307b.iterator();
            while (it.hasNext()) {
                int iA03 = AbstractC22352AkD.A03(it);
                if (AbstractC165607oQ.A01(fArr[iA03], this.A0H[iA03]) > 0.001f) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean A0B(MotionEvent motionEvent) {
        C42027Ju7 c42027Ju7;
        float fHypot;
        C24750yX.A0G(motionEvent, 0);
        if (!this.A07 || this.A0E.isEmpty() || this.A0C.isEmpty()) {
            return false;
        }
        if (this.A06 && this.A0O.onTouchEvent(motionEvent)) {
            return true;
        }
        C41887Jr8 c41887Jr8 = this.A0F;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0 && actionMasked != 1) {
            if (actionMasked == 2) {
                int i = 0;
                do {
                    int iFindPointerIndex = motionEvent.findPointerIndex(c41887Jr8.A07[i]);
                    if (iFindPointerIndex != -1) {
                        c41887Jr8.A03[i] = motionEvent.getX(iFindPointerIndex);
                        c41887Jr8.A04[i] = motionEvent.getY(iFindPointerIndex);
                    }
                    i++;
                } while (i < 2);
                if (!c41887Jr8.A02 && c41887Jr8.A00 > 0) {
                    C41887Jr8.A01(c41887Jr8);
                }
                if (!c41887Jr8.A02 || (c42027Ju7 = c41887Jr8.A01) == null || c42027Ju7.A05) {
                    return true;
                }
                Matrix matrix = c42027Ju7.A08;
                C41887Jr8 c41887Jr82 = c42027Ju7.A0F;
                matrix.set(c42027Ju7.A0A);
                int i2 = c41887Jr82.A00;
                if (i2 < 2) {
                    fHypot = 1.0f;
                } else {
                    float[] fArr = c41887Jr82.A05;
                    float f = fArr[1] - fArr[0];
                    float[] fArr2 = c41887Jr82.A06;
                    float f2 = fArr2[1] - fArr2[0];
                    float[] fArr3 = c41887Jr82.A03;
                    float f3 = fArr3[1] - fArr3[0];
                    float[] fArr4 = c41887Jr82.A04;
                    fHypot = ((float) Math.hypot(f3, fArr4[1] - fArr4[0])) / ((float) Math.hypot(f, f2));
                }
                float[] fArr5 = c41887Jr82.A05;
                float fA00 = C41887Jr8.A00(fArr5, i2);
                float[] fArr6 = c41887Jr82.A06;
                matrix.postScale(fHypot, fHypot, fA00, C41887Jr8.A00(fArr6, i2));
                int i3 = c41887Jr82.A00;
                boolean zA06 = A06(matrix, c42027Ju7, C41887Jr8.A00(fArr5, i3), C41887Jr8.A00(fArr6, i3));
                float[] fArr7 = c41887Jr82.A03;
                int i4 = c41887Jr82.A00;
                matrix.postTranslate(C41887Jr8.A00(fArr7, i4) - C41887Jr8.A00(fArr5, i4), C41887Jr8.A00(c41887Jr82.A04, i4) - C41887Jr8.A00(fArr6, i4));
                if (A05(matrix, c42027Ju7)) {
                    zA06 = true;
                }
                A03(c42027Ju7);
                if (!zA06) {
                    return true;
                }
                c41887Jr8.A02();
                return true;
            }
            if (actionMasked == 3) {
                if (c41887Jr8.A02) {
                    c41887Jr8.A02 = false;
                }
                int i5 = 0;
                c41887Jr8.A02 = false;
                c41887Jr8.A00 = 0;
                do {
                    c41887Jr8.A07[i5] = -1;
                    i5++;
                } while (i5 < 2);
                return true;
            }
            if (actionMasked != 5 && actionMasked != 6) {
                return true;
            }
        }
        motionEvent.getPointerCount();
        motionEvent.getActionMasked();
        if (c41887Jr8.A02) {
            c41887Jr8.A02 = false;
        }
        int i6 = 0;
        c41887Jr8.A00 = 0;
        do {
            int i7 = i6;
            int pointerCount = motionEvent.getPointerCount();
            int actionMasked2 = motionEvent.getActionMasked();
            int actionIndex = motionEvent.getActionIndex();
            if ((actionMasked2 == 1 || actionMasked2 == 6) && i6 >= actionIndex) {
                i7 = i6 + 1;
            }
            if (i7 >= pointerCount) {
                i7 = -1;
            }
            if (i7 == -1) {
                c41887Jr8.A07[i6] = -1;
            } else {
                c41887Jr8.A07[i6] = motionEvent.getPointerId(i7);
                float[] fArr8 = c41887Jr8.A05;
                float x = motionEvent.getX(i7);
                fArr8[i6] = x;
                c41887Jr8.A03[i6] = x;
                float[] fArr9 = c41887Jr8.A06;
                float y = motionEvent.getY(i7);
                fArr9[i6] = y;
                c41887Jr8.A04[i6] = y;
                c41887Jr8.A00++;
            }
            i6++;
        } while (i6 < 2);
        if (c41887Jr8.A00 <= 0) {
            return true;
        }
        C41887Jr8.A01(c41887Jr8);
        return true;
    }
}
