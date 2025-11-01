package p000X;

import android.view.ViewConfiguration;

/* renamed from: X.0V1, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0V1 {
    public static int A00(ViewConfiguration viewConfiguration, int i, int i2, int i3) {
        return viewConfiguration.getScaledMaximumFlingVelocity(i, i2, i3);
    }

    public static int A01(ViewConfiguration viewConfiguration, int i, int i2, int i3) {
        return viewConfiguration.getScaledMinimumFlingVelocity(i, i2, i3);
    }
}
