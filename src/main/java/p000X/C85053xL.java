package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import kotlin.jvm.functions.Function0;

/* renamed from: X.3xL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C85053xL extends C0RQ implements Function0 {
    public final /* synthetic */ String $enabledCSV;
    public final /* synthetic */ boolean $graphServicesToPandoEnabled;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C85053xL(boolean z, String str) {
        super(0);
        this.$graphServicesToPandoEnabled = z;
        this.$enabledCSV = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return this.$graphServicesToPandoEnabled ? AbstractC12100Xa.A0x(C18O.A0w(this.$enabledCSV, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0)) : C18170lm.A00;
    }
}
