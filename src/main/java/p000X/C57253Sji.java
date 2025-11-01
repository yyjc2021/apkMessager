package p000X;

/* renamed from: X.Sji, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57253Sji {
    public float[] A00;
    public float[] A01;
    public float[] A02;

    public final float A00(float f) {
        float[] fArr = this.A00;
        int length = fArr.length;
        if (length == 1) {
            return fArr[0];
        }
        float fA01 = AbstractC066207a.A01(f, 0.0f, 1.0f) * (length - 1);
        int iA02 = AbstractC066207a.A02((int) fA01, 0, length - 2);
        int i = iA02 + 1;
        float f2 = fA01 - iA02;
        float f3 = fArr[iA02];
        return ((fArr[i] - f3) * f2) + f3;
    }
}
