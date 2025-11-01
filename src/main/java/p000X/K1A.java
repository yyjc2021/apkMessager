package p000X;

import android.view.animation.Interpolator;

/* loaded from: classes8.dex */
public final class K1A implements Interpolator {
    public float A00;

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        float f2 = this.A00;
        float f3 = f * f2;
        float f4 = (long) f3;
        float f5 = 1.0f - (f3 - f4);
        return ((f4 + 1.0f) - (f5 * f5)) / f2;
    }
}
