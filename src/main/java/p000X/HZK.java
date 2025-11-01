package p000X;

import android.view.animation.Interpolator;

/* loaded from: classes8.dex */
public final class HZK implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        float f2 = f - 1.0f;
        return (f2 * f2 * f2 * f2 * f2) + 1.0f;
    }
}
