package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import kotlin.jvm.functions.Function0;

/* renamed from: X.3xK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C85043xK extends C0RQ implements Function0 {
    public final /* synthetic */ String $holdoutsCSV;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C85043xK(String str) {
        super(0);
        this.$holdoutsCSV = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return AbstractC12100Xa.A0x(AbstractC18130li.A0N(this.$holdoutsCSV, new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0));
    }
}
