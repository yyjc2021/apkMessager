package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;

/* renamed from: X.1MW, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1MW {
    public final long A00;
    public final long A01;
    public final long A02;
    public final long A03;

    public C1MW(long j, long j2, long j3, long j4) {
        this.A03 = j;
        this.A01 = j2;
        this.A02 = j3;
        this.A00 = j4;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("{single=(");
        sbA0k.append(this.A03);
        sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        sbA0k.append(this.A01);
        sbA0k.append("), batch=(");
        sbA0k.append(this.A02);
        sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        sbA0k.append(this.A00);
        return AnonymousClass001.A0e(")}", sbA0k);
    }
}
