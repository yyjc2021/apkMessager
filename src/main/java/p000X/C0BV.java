package p000X;

import android.graphics.Color;

/* renamed from: X.0BV, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0BV {
    public static final int A00(int i, float f) {
        return Color.rgb(Math.round(Color.red(i) * f), Math.round(Color.green(i) * f), Math.round(f * Color.blue(i)));
    }

    public static final boolean A01(int i) {
        return AbstractC43351vP.A00(i) < 0.7d;
    }
}
