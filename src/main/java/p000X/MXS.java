package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;

/* loaded from: classes9.dex */
public final class MXS {
    public Object A00;
    public Object A01;
    public Object A02;

    public final IllegalArgumentException A00() {
        Object obj = this.A02;
        Object obj2 = this.A01;
        Object obj3 = this.A00;
        return AnonymousClass001.A0L(AbstractC10760Rg.A16("Multiple entries with same key: ", String.valueOf(obj3), InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, String.valueOf(obj2), " and ", String.valueOf(obj3), InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, String.valueOf(obj)));
    }
}
