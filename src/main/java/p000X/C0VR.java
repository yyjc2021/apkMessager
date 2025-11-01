package p000X;

import android.view.animation.Interpolator;

/* renamed from: X.0VR, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0VR {
    public int A00;
    public long A01;
    public Interpolator A02;
    public float A03;

    public float A06() {
        Interpolator interpolator = this.A02;
        float f = this.A03;
        return interpolator != null ? interpolator.getInterpolation(f) : f;
    }

    public int A07() {
        return this.A00;
    }

    public long A08() {
        return this.A01;
    }

    public void A09(float f) {
        this.A03 = f;
    }
}
