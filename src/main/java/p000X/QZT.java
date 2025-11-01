package p000X;

import android.content.Context;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;

/* loaded from: classes10.dex */
public final class QZT {
    public static QZT A02;
    public Context A00;
    public Vibrator A01;

    private final void A00() {
        if (Build.VERSION.SDK_INT < 29 || this.A01 == null) {
            return;
        }
        VibrationEffect vibrationEffectCreatePredefined = VibrationEffect.createPredefined(0);
        Vibrator vibrator = this.A01;
        if (vibrator != null) {
            try {
                vibrator.vibrate(vibrationEffectCreatePredefined);
            } catch (NullPointerException unused) {
            }
        }
    }

    private final void A01() {
        if (Build.VERSION.SDK_INT < 29 || this.A01 == null) {
            return;
        }
        VibrationEffect vibrationEffectCreatePredefined = VibrationEffect.createPredefined(2);
        Vibrator vibrator = this.A01;
        if (vibrator != null) {
            try {
                vibrator.vibrate(vibrationEffectCreatePredefined);
            } catch (NullPointerException unused) {
            }
        }
    }

    public final void A02() {
        if (Build.VERSION.SDK_INT < 29 || this.A01 == null) {
            return;
        }
        A00();
    }

    public final void A03() {
        if (Build.VERSION.SDK_INT < 29 || this.A01 == null) {
            return;
        }
        A01();
    }
}
