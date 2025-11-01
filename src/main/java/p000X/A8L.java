package p000X;

import android.view.animation.Interpolator;

/* loaded from: classes5.dex */
public final class A8L implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        return f < 0.5f ? ((float) Math.pow(f, 5.0d)) * 16.0f : 1.0f - (((float) Math.pow(((-2.0f) * f) + 2.0f, 3.0d)) / 2.0f);
    }
}
