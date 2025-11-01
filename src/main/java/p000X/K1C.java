package p000X;

import android.view.animation.Interpolator;

/* loaded from: classes8.dex */
public final class K1C implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        return ((float) Math.pow(f + 1.0f, 1.2d)) - 1.0f;
    }
}
