package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.1Ld, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C29871Ld {
    public Set A00 = new HashSet();

    public C29871Ld(AnonymousClass478 anonymousClass478, InterfaceC12750aj interfaceC12750aj) {
        interfaceC12750aj.get();
        for (String str : anonymousClass478.Amp().split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1)) {
            this.A00.add(str.trim());
        }
    }
}
