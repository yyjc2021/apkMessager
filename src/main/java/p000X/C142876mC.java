package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6mC */
/* loaded from: classes4.dex */
public final class C142876mC {
    public final Object A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public C142876mC(Object key, Object value1, Object value2) {
        this.A00 = key;
        this.A01 = value1;
        this.A02 = value2;
    }

    public IllegalArgumentException A00() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AbstractC44809L6o.A00(252));
        Object obj = this.A00;
        sbA0k.append(obj);
        sbA0k.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
        sbA0k.append(this.A01);
        AbstractC93744aC.A1N(obj, " and ", InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, sbA0k);
        return AnonymousClass001.A0L(AnonymousClass001.A0b(this.A02, sbA0k));
    }
}
