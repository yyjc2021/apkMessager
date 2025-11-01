package p000X;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.facebook.privacy.e2ee.KeyPairVersion;
import redex.C$StoreFenceHelper;

/* renamed from: X.TaU, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58657TaU implements UBQ {
    public Path A00 = AbstractC36435HSq.A0W();
    public RectF A01;
    public Matrix A02;
    public float[] A03;

    public C58657TaU() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static C58657TaU A00() {
        Path path = new Path();
        C58657TaU c58657TaU = new C58657TaU();
        c58657TaU.A00 = path;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c58657TaU;
    }

    public void A01(long j) {
        Matrix matrix = this.A02;
        if (matrix == null) {
            this.A02 = AbstractC36435HSq.A0T();
        } else {
            matrix.reset();
        }
        Matrix matrix2 = this.A02;
        C24750yX.A0F(matrix2);
        matrix2.setTranslate(AbstractC36440HSv.A00(j), AbstractC56224RyX.A03(j));
        Path path = this.A00;
        Matrix matrix3 = this.A02;
        C24750yX.A0F(matrix3);
        path.transform(matrix3);
    }

    @Override // p000X.UBQ
    public void A7T(TN6 tn6) {
        RectF rectF = this.A01;
        if (rectF == null) {
            rectF = new RectF();
            this.A01 = rectF;
        }
        rectF.set(tn6.A01, tn6.A03, tn6.A02, tn6.A00);
        float[] fArr = this.A03;
        if (fArr == null) {
            fArr = new float[8];
            this.A03 = fArr;
        }
        long j = tn6.A06;
        fArr[0] = AbstractC36439HSu.A01(j);
        fArr[1] = AbstractC56224RyX.A04(j, KeyPairVersion.UINT32MAX);
        long j2 = tn6.A07;
        fArr[2] = AbstractC36439HSu.A01(j2);
        fArr[3] = AbstractC56224RyX.A04(j2, KeyPairVersion.UINT32MAX);
        long j3 = tn6.A05;
        fArr[4] = AbstractC36439HSu.A01(j3);
        fArr[5] = AbstractC56224RyX.A04(j3, KeyPairVersion.UINT32MAX);
        long j4 = tn6.A04;
        fArr[6] = AbstractC36439HSu.A01(j4);
        fArr[7] = AbstractC56224RyX.A04(j4, KeyPairVersion.UINT32MAX);
        Path path = this.A00;
        RectF rectF2 = this.A01;
        C24750yX.A0F(rectF2);
        float[] fArr2 = this.A03;
        C24750yX.A0F(fArr2);
        path.addRoundRect(rectF2, fArr2, Path.Direction.CCW);
    }
}
