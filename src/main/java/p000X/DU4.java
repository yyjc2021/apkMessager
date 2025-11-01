package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Random;

/* loaded from: classes6.dex */
public final class DU4 implements U8G {
    public final float A00;
    public final float A01;
    public final Random A02 = new Random();
    public static final DU4 A04 = new DU4(0.0f, 1.0f);
    public static final DU4 A03 = new DU4(0.0f, 360.0f);

    @NeverInline
    public DU4(float f, float f2) {
        this.A01 = f;
        this.A00 = f2;
    }

    @Override // p000X.U8G
    public float AVs() {
        float f = this.A01;
        return ((this.A00 - f) * this.A02.nextFloat()) + f;
    }
}
