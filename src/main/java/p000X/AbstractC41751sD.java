package p000X;

import android.content.Context;
import android.provider.Settings;

/* renamed from: X.1sD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC41751sD {
    public static final boolean A00 = AnonymousClass050.isEndToEndTestRun;

    public static final boolean A00(Context context) {
        if (!AnonymousClass050.isAnimationDisabled) {
            if (AnonymousClass050.isEndToEndTestRun) {
                if (context != null) {
                    float f = Settings.Global.getFloat(context.getContentResolver(), AbstractC93724aA.A00(29), 1.0f);
                    if (AnonymousClass050.forceEnableTransitionsForInstrumentationTests || f != 0.0f) {
                    }
                }
            }
            return true;
        }
        return false;
    }
}
