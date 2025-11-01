package p000X;

import android.R;
import android.animation.ObjectAnimator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;

/* renamed from: X.Jjc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41560Jjc {
    public static final Interpolator A00;
    public static final Interpolator A01;
    public static final int[] A02;
    public static final int[] A03;

    static {
        int[] iArrA1Z = AbstractC36435HSq.A1Z();
        // fill-array-data instruction
        iArrA1Z[0] = 16842919;
        iArrA1Z[1] = 16842910;
        A03 = iArrA1Z;
        A02 = new int[]{R.attr.state_enabled};
        A01 = new PathInterpolator(0.5f, -1.0f, 1.0f, 1.0f);
        A00 = new PathInterpolator(0.5f, 0.0f, 1.0f, 1.0f);
    }

    public static final ObjectAnimator A00(Interpolator interpolator, String str, float f, long j) {
        ObjectAnimator objectAnimator = new ObjectAnimator();
        objectAnimator.setInterpolator(interpolator);
        objectAnimator.setPropertyName(str);
        objectAnimator.setFloatValues(AbstractC36436HSr.A1a(f, 1));
        objectAnimator.setDuration(j);
        return objectAnimator;
    }
}
