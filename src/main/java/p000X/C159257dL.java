package p000X;

/* renamed from: X.7dL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C159257dL implements UBU {
    @Override // p000X.UBU
    public float B1p(C115525c0 c115525c0, float f, int i) {
        int i2 = c115525c0.desiredBuffer;
        int i3 = i - i2;
        if (Math.abs(i3) <= c115525c0.desiredBufferAcceptableErrorMs) {
            return 1.0f;
        }
        return (i3 >= c115525c0.adjustSpeedTopThresholdMs || i2 - i >= c115525c0.adjustSpeedBottomThresholdMs) ? i > i2 ? ((float) c115525c0.streamLatencyMaxSpeedDelta) + 1.0f : 1.0f - ((float) c115525c0.streamLatencyMinSpeedDelta) : f;
    }
}
