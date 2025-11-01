package p000X;

import android.opengl.Matrix;

/* renamed from: X.8DF */
/* loaded from: classes5.dex */
public class C8DF {
    public static final float[] A06;
    public long A00;
    public QPw A01 = null;
    public float[] A02;
    public float[] A03;
    public float[] A04;
    public float[] A05;

    static {
        float[] fArr = new float[16];
        A06 = fArr;
        Matrix.setIdentityM(fArr, 0);
    }

    public C8DF() {
        float[] fArr = A06;
        this.A04 = fArr;
        this.A05 = fArr;
        this.A03 = fArr;
    }

    public QPw A00() {
        QPw qPw = this.A01;
        if (qPw != null) {
            return qPw;
        }
        throw AnonymousClass001.A0P("MutableVideoFrame not initialized, missing rgbTexture");
    }

    public final void A01(QPw qPw, float[] fArr, float[] fArr2, float[] fArr3, long j) {
        A02(qPw, fArr, fArr2, fArr3, null, j);
    }

    public final void A02(QPw qPw, float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, long j) {
        this.A01 = qPw;
        if (fArr == null) {
            fArr = A06;
        }
        this.A04 = fArr;
        if (fArr2 == null) {
            fArr2 = A06;
        }
        this.A05 = fArr2;
        if (fArr3 == null) {
            fArr3 = A06;
        }
        this.A03 = fArr3;
        if (fArr4 == null) {
            fArr4 = A06;
        }
        this.A02 = fArr4;
        this.A00 = j;
    }

    public final void A03(C8DF c8df) {
        QPw qPwA00 = c8df.A01;
        if (qPwA00 == null) {
            qPwA00 = c8df.A00();
        }
        A02(qPwA00, c8df.A04, c8df.A05, c8df.A03, c8df.A02, c8df.A00);
    }

    public boolean A04() {
        QPw qPw = this.A01;
        return qPw != null && qPw.A01 == 36197;
    }
}
