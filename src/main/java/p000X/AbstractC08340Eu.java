package p000X;

import android.os.Build;

/* renamed from: X.0Eu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC08340Eu {
    public static String A00(int i) {
        return i == 14 ? "freezer" : Build.VERSION.SDK_INT >= 34 ? AbstractC08350Ev.A00(i) : "unexplained";
    }
}
