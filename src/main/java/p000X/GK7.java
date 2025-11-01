package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableSet;

/* loaded from: classes7.dex */
public final class GK7 {
    public static final ImmutableSet A03 = ImmutableSet.A05(C51b.A07, C51b.A0F, C51b.A0R, C51b.A0U);
    public final ImmutableSet A00;
    public final String A01;
    public final String A02;

    public GK7(ImmutableSet immutableSet, String str) {
        this.A01 = str;
        this.A00 = immutableSet;
        this.A02 = AbstractC10760Rg.A0c(str, AbstractC29281Ij.A06(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, immutableSet), '(', ')');
    }

    public String toString() {
        return this.A02;
    }
}
