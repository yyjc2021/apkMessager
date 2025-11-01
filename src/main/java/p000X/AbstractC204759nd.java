package p000X;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;

/* renamed from: X.9nd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC204759nd {
    public static final TimeInterpolator A00;

    static {
        TimeInterpolator interpolator = new ValueAnimator().getInterpolator();
        C24750yX.A0C(interpolator);
        A00 = interpolator;
    }
}
