package com.facebook.cameracore.mediapipeline.services.haptic;

import android.os.VibrationEffect;
import android.os.Vibrator;
import java.util.List;
import p000X.AbstractC50864Ofz;
import p000X.ECI;
import p000X.QHI;

/* loaded from: classes10.dex */
public class HapticServiceDelegateWrapper {
    public QHI mDelegate;

    public void cancel() {
        Vibrator vibrator = this.mDelegate.A00;
        if (vibrator != null) {
            vibrator.cancel();
        }
    }

    public void vibrate(List list, List list2) {
        VibrationEffect vibrationEffectCreateWaveform;
        Vibrator vibrator = this.mDelegate.A00;
        if (vibrator != null) {
            long[] jArr = new long[list.size()];
            for (int i = 0; i < list.size(); i++) {
                jArr[i] = Math.max(ECI.A08(list, i), 0L);
            }
            if (list2.isEmpty()) {
                vibrationEffectCreateWaveform = VibrationEffect.createWaveform(jArr, -1);
            } else {
                int[] iArr = new int[list2.size()];
                for (int i2 = 0; i2 < list2.size(); i2++) {
                    int iA02 = (int) (AbstractC50864Ofz.A02(list2, i2) * 255.0f);
                    iArr[i2] = iA02;
                    int iMax = Math.max(iA02, 0);
                    iArr[i2] = iMax;
                    iArr[i2] = Math.min(iMax, 255);
                }
                vibrationEffectCreateWaveform = VibrationEffect.createWaveform(jArr, iArr, -1);
            }
            vibrator.vibrate(vibrationEffectCreateWaveform);
        }
    }

    public void vibrateSingleShot() {
        Vibrator vibrator = this.mDelegate.A00;
        if (vibrator != null) {
            vibrator.vibrate(VibrationEffect.createOneShot(100L, -1));
        }
    }
}
