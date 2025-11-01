package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;

/* renamed from: X.5d2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C116045d2 implements InterfaceC164157lg {
    public final InbandTelemetryBweEstimate A00;

    public C116045d2(InbandTelemetryBweEstimate inbandTelemetryBweEstimate) {
        this.A00 = inbandTelemetryBweEstimate;
    }

    public boolean equals(Object obj) {
        if (obj == null || !C24750yX.A0T(this, obj)) {
            return false;
        }
        return C24750yX.areEqual(this.A00, ((C116045d2) obj).A00);
    }

    @Override // p000X.InterfaceC164157lg
    public long getEstimatedBitrate(long j, int i, String str) {
        return -1L;
    }

    @Override // p000X.InterfaceC164157lg
    public long getEstimatedRequestTTFBMs(int i, String str) {
        return -1L;
    }

    @Override // p000X.InterfaceC164157lg
    public long getEstimatedThroughput(int i, String str) {
        return -1L;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
