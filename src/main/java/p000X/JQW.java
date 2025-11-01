package p000X;

/* loaded from: classes8.dex */
public final class JQW {
    public C41861Jqh A00;
    public AbstractC41917Jrh A01;

    public static float A00(float[] fArr, int i) {
        float f = 0.0f;
        for (int i2 = 0; i2 < i; i2++) {
            f += fArr[i2];
        }
        if (i > 0) {
            return f / i;
        }
        return 0.0f;
    }
}
