package p000X;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;

/* renamed from: X.5Mg */
/* loaded from: classes4.dex */
public final class C111895Mg implements InterfaceC84623wX {
    public int A00;
    public int A01 = 1;
    public InterfaceC84623wX A02;
    public JMT A03;
    public final C42027Ju7 A04;
    public final InterfaceC44246KtS A05;

    public C111895Mg(InterfaceC44246KtS interfaceC44246KtS) {
        this.A05 = interfaceC44246KtS;
        C42027Ju7 c42027Ju7 = new C42027Ju7();
        c42027Ju7.A04 = this;
        this.A04 = c42027Ju7;
    }

    @Override // p000X.InterfaceC84623wX
    public String Ajd() {
        return "ZoomableScaleType";
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0053 A[Catch: all -> 0x00ae, TryCatch #0 {all -> 0x00ae, blocks: (B:41:0x0007, B:43:0x0012, B:44:0x0028, B:46:0x0037, B:48:0x0040, B:50:0x0046, B:52:0x004d, B:53:0x0053, B:57:0x0073, B:59:0x0077, B:63:0x0087, B:65:0x008b, B:68:0x0098), top: B:74:0x0007 }] */
    @Override // p000X.InterfaceC84623wX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BKr(Matrix matrix, Rect rect, float f, float f2, int i, int i2) {
        this.A00++;
        try {
            InterfaceC84623wX interfaceC84623wX = this.A02;
            if (interfaceC84623wX != null) {
                float[] fArr = new float[9];
                interfaceC84623wX.BKr(matrix, rect, f, f2, i, i2);
                matrix.getValues(fArr);
                C42027Ju7 c42027Ju7 = this.A04;
                float f3 = fArr[0];
                c42027Ju7.A01 = f3;
                c42027Ju7.A03 = f3;
            }
            C42027Ju7 c42027Ju72 = this.A04;
            RectF rectF = new RectF(rect);
            RectF rectF2 = c42027Ju72.A0E;
            if (!rectF2.isEmpty()) {
                RectF rectF3 = c42027Ju72.A0C;
                if (rectF3.right != i || !rectF2.equals(rectF) || rectF3.bottom != i2) {
                    rectF2.set(rectF);
                    RectF rectF4 = c42027Ju72.A0C;
                    rectF4.set(0.0f, 0.0f, i, i2);
                    Matrix matrix2 = c42027Ju72.A09;
                    matrix2.reset();
                    float fWidth = rectF4.width();
                    float fWidth2 = rectF2.width();
                    float f4 = (fWidth < fWidth2 || fWidth2 == 0.0f) ? 1.0f : fWidth2 / fWidth;
                    float fHeight = rectF4.height();
                    float fHeight2 = rectF2.height();
                    float fMin = Math.min(f4, (fHeight < fHeight2 || fHeight2 == 0.0f) ? 1.0f : fHeight2 / fHeight);
                    c42027Ju72.A00 = fMin;
                    float f5 = c42027Ju72.A01;
                    if (f5 != 0.0f) {
                        fMin = f5;
                    }
                    matrix2.setScale(fMin, fMin);
                    C42027Ju7.A05(matrix2, c42027Ju72);
                    matrix2.getValues(c42027Ju72.A0H);
                    C42027Ju7.A01(matrix2, c42027Ju72);
                }
            }
            matrix.set(c42027Ju72.A08);
        } finally {
            this.A00--;
        }
    }
}
