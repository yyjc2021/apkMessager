package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Random;

/* renamed from: X.Tid, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59125Tid implements U8G {
    public final float A00;
    public final float A01;
    public final Random A02 = new Random();

    @NeverInline
    public C59125Tid(float f, float f2) {
        this.A01 = f;
        this.A00 = f2;
    }

    @Override // p000X.U8G
    public float AVs() {
        float fNextGaussian = (float) this.A02.nextGaussian();
        float f = this.A01;
        float f2 = this.A00;
        return AbstractC18590mV.A00((((fNextGaussian - (-2.33f)) / (2.33f - (-2.33f))) * (f2 - f)) + f, Math.min(f, f2), Math.max(f, f2));
    }
}
