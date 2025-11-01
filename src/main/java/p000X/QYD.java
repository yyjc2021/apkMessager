package p000X;

/* loaded from: classes10.dex */
public final class QYD {
    public static final Object[] A02;
    public static final QYD A00 = new QYD();
    public static final float[] A01 = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};
    public static volatile C0AF A03 = new C0AF(10);

    static {
        Object[] objArr = new Object[0];
        A02 = objArr;
        synchronized (objArr) {
            A03.A08((int) (1.15f * 100.0f), new C54178Qxk(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            A03.A08((int) (1.3f * 100.0f), new C54178Qxk(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            A03.A08((int) (1.5f * 100.0f), new C54178Qxk(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            A03.A08((int) (1.8f * 100.0f), new C54178Qxk(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            A03.A08((int) (2.0f * 100.0f), new C54178Qxk(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
        }
        if ((A03.A02(0) / 100.0f) - 0.01f <= 1.03f) {
            throw AnonymousClass001.A0P("You should only apply non-linear scaling to font scales > 1");
        }
    }

    public final U9I A00(float f) {
        float fA02;
        U9I c54178Qxk;
        C54178Qxk c54178Qxk2;
        if (f < 1.03f) {
            return null;
        }
        int i = (int) (f * 100.0f);
        U9I u9i = (U9I) AbstractC07690Bw.A00(A03, i);
        if (u9i != null) {
            return u9i;
        }
        int iA01 = A03.A01(i);
        if (iA01 >= 0) {
            return (U9I) A03.A05(iA01);
        }
        int i2 = (-(iA01 + 1)) - 1;
        int i3 = i2 + 1;
        if (i3 >= A03.A00()) {
            c54178Qxk2 = new C54178Qxk(new float[]{1.0f}, new float[]{f});
        } else {
            if (i2 < 0) {
                float[] fArr = A01;
                c54178Qxk = new C54178Qxk(fArr, fArr);
                fA02 = 1.0f;
            } else {
                fA02 = A03.A02(i2) / 100.0f;
                c54178Qxk = (U9I) A03.A05(i2);
            }
            float fA022 = A03.A02(i3) / 100.0f;
            float fA00 = AbstractC36435HSq.A00(1.0f, 0.0f, AbstractC50864Ofz.A01(1.0f, fA02 == fA022 ? 0.0f : (f - fA02) / (fA022 - fA02), 0.0f));
            U9I u9i2 = (U9I) A03.A05(i3);
            float[] fArr2 = A01;
            float[] fArr3 = new float[9];
            int i4 = 0;
            do {
                float f2 = fArr2[i4];
                fArr3[i4] = AbstractC36435HSq.A00(u9i2.AIU(f2), c54178Qxk.AIU(f2), fA00);
                i4++;
            } while (i4 < 9);
            c54178Qxk2 = new C54178Qxk(fArr2, fArr3);
        }
        synchronized (A02) {
            C0AF c0afClone = A03.clone();
            c0afClone.A08(i, c54178Qxk2);
            A03 = c0afClone;
        }
        return c54178Qxk2;
    }
}
