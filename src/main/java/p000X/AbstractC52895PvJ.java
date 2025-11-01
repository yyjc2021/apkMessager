package p000X;

import android.view.MotionEvent;
import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.PvJ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC52895PvJ {
    public static final long A00(MotionEvent motionEvent, int i) {
        float rawX = motionEvent.getRawX(i);
        float rawY = motionEvent.getRawY(i);
        return (Float.floatToRawIntBits(rawY) & KeyPairVersion.UINT32MAX) | (Float.floatToRawIntBits(rawX) << 32);
    }
}
