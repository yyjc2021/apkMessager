package p000X;

import android.view.View;
import com.facebook.litho.LithoView;

/* renamed from: X.JsR */
/* loaded from: classes8.dex */
public final class C41956JsR {
    public final LithoView A00;
    public final int[] A01 = new int[3];
    public final int[] A02 = new int[3];
    public final float[] A03;
    public final float[] A04;
    public final float[] A05;
    public final float[] A06;
    public final /* synthetic */ C37247Hlo A07;

    public C41956JsR(C37247Hlo c37247Hlo, L02 l02, C118825ig c118825ig, boolean z) {
        this.A07 = c37247Hlo;
        this.A04 = A02(l02, 40, 41);
        this.A05 = A02(l02, 44, 45);
        this.A06 = A02(l02, 46, 48);
        this.A03 = A02(l02, 35, 36);
        C1GB c1gbA01 = z ? C37247Hlo.A01(c37247Hlo, c118825ig, l02.AeZ(38)) : C37247Hlo.A00(JU1.A00(l02, c118825ig, 38), c37247Hlo, c118825ig);
        LithoView lithoViewA0k = AbstractC36437HSs.A0k(c37247Hlo);
        this.A00 = lithoViewA0k;
        ECI.A1N(c1gbA01, c37247Hlo.A09, lithoViewA0k);
        K0A.A02(lithoViewA0k, c37247Hlo, this, 53);
        c37247Hlo.addView(lithoViewA0k);
    }

    public static void A00(C41956JsR c41956JsR, int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int[] iArr = c41956JsR.A01;
        A01(c41956JsR.A04, c41956JsR.A05, iArr, size);
        int[] iArr2 = c41956JsR.A02;
        A01(c41956JsR.A06, c41956JsR.A03, iArr2, size2);
        LithoView lithoView = c41956JsR.A00;
        lithoView.measure(iArr[2], iArr2[2]);
        int measuredWidth = lithoView.getMeasuredWidth();
        int i3 = iArr[0];
        int i4 = iArr[1];
        if (i3 < 0) {
            iArr[0] = i4 - measuredWidth;
        } else if (i4 < 0) {
            iArr[1] = i3 + measuredWidth;
        }
        int measuredHeight = lithoView.getMeasuredHeight();
        int i5 = iArr2[0];
        int i6 = iArr2[1];
        if (i5 < 0) {
            iArr2[0] = i6 - measuredHeight;
        } else if (i6 < 0) {
            iArr2[1] = i5 + measuredHeight;
        }
    }

    public static void A01(float[] fArr, float[] fArr2, int[] iArr, int i) {
        int iA00;
        iArr[0] = -1;
        iArr[1] = -1;
        iArr[2] = -1;
        float f = fArr[0];
        if (f < 0.0f) {
            f = (fArr[1] * i) / 100.0f;
        }
        int i2 = (int) f;
        float f2 = fArr2[0];
        if (f2 < 0.0f) {
            f2 = (fArr2[1] * i) / 100.0f;
        }
        int i3 = (int) f2;
        int iMax = Math.max(i2, 0);
        int iMax2 = Math.max(i - i3, 0);
        if (i3 < 0) {
            iArr[0] = iMax;
        } else {
            if (i2 >= 0) {
                iArr[0] = iMax;
                iArr[1] = iMax2;
                iA00 = AbstractC22355AkG.A00(iMax2 - iMax);
                iArr[2] = iA00;
            }
            iArr[1] = iMax2;
        }
        iA00 = View.MeasureSpec.makeMeasureSpec(0, 0);
        iArr[2] = iA00;
    }

    public static float[] A02(L02 l02, int i, int i2) {
        float fAp7;
        char c;
        float[] fArrA1Y = AbstractC36435HSq.A1Y();
        // fill-array-data instruction
        fArrA1Y[0] = -1.0f;
        fArrA1Y[1] = -1.0f;
        float fAp72 = l02.Ap7(i, Float.MIN_VALUE);
        if (fAp72 != Float.MIN_VALUE) {
            fAp7 = AbstractC41182JdW.A00(fAp72);
            c = 0;
        } else {
            fAp7 = l02.Ap7(i2, -1.0f);
            c = 1;
        }
        fArrA1Y[c] = fAp7;
        return fArrA1Y;
    }
}
