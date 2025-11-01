package p000X;

import android.view.ViewConfiguration;
import com.facebook.privacy.e2ee.KeyPairVersion;

/* loaded from: classes5.dex */
public final class A8V implements UAj {
    public ViewConfiguration A00;

    @Override // p000X.UAj
    public long AkS() {
        return ViewConfiguration.getDoubleTapTimeout();
    }

    @Override // p000X.UAj
    public long AxQ() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // p000X.UAj
    public float AyB() {
        return this.A00.getScaledMaximumFlingVelocity();
    }

    @Override // p000X.UAj
    public /* synthetic */ long B0b() {
        long jFloatToRawIntBits = Float.floatToRawIntBits(48.0f);
        return (jFloatToRawIntBits & KeyPairVersion.UINT32MAX) | (jFloatToRawIntBits << 32);
    }

    @Override // p000X.UAj
    public float BKU() {
        return this.A00.getScaledTouchSlop();
    }
}
