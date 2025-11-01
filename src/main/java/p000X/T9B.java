package p000X;

import android.view.ViewConfiguration;

/* loaded from: classes11.dex */
public abstract class T9B {
    public static final double A00;
    public static final double A01;
    public static final float A02 = ViewConfiguration.getScrollFriction();

    static {
        double dLog = Math.log(0.78d) / Math.log(0.9d);
        A01 = dLog;
        A00 = dLog - 1.0d;
    }
}
