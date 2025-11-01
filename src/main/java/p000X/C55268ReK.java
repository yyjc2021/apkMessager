package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.ReK */
/* loaded from: classes10.dex */
public final class C55268ReK extends C0RQ implements Function0 {
    public final /* synthetic */ C142236l4 $marker;
    public final /* synthetic */ String $samplingBasis;
    public final /* synthetic */ long $timestamp;
    public final /* synthetic */ long $touchUpTimestamp;
    public final /* synthetic */ long $ttlMs;
    public final /* synthetic */ RGt this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C55268ReK(RGt rGt, C142236l4 c142236l4, String str, long j, long j2, long j3) {
        super(0);
        this.this$0 = rGt;
        this.$marker = c142236l4;
        this.$samplingBasis = str;
        this.$ttlMs = j;
        this.$timestamp = j2;
        this.$touchUpTimestamp = j3;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.this$0.A06(EnumC142226l3.A06, this.$marker)) {
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.this$0.A00;
            C142236l4 c142236l4 = this.$marker;
            int i = c142236l4.A08.A00;
            int i2 = c142236l4.A06;
            String str = this.$samplingBasis;
            long j = this.$ttlMs;
            Long l = c142236l4.A02;
            lightweightQuickPerformanceLogger.markerStartForUserFlow(i, i2, str, false, j, l != null ? l.longValue() : this.$timestamp, TimeUnit.MILLISECONDS);
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = this.this$0.A00;
            C142236l4 c142236l42 = this.$marker;
            lightweightQuickPerformanceLogger2.withMarker(c142236l42.A08.A00, c142236l42.A06).setSurviveUserSwitch(false);
            this.this$0.A03.add(Integer.valueOf(this.$marker.A08.A00));
            this.this$0.addMarkerPointsForStart(this.$marker, this.$touchUpTimestamp, this.$timestamp);
        }
        return C0Es.A00;
    }
}
