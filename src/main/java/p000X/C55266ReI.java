package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.ReI */
/* loaded from: classes10.dex */
public final class C55266ReI extends C0RQ implements Function0 {
    public final /* synthetic */ String $cancelReason;
    public final /* synthetic */ short $cancelType;
    public final /* synthetic */ AbstractC56275RzR $loggerImpl;
    public final /* synthetic */ C142236l4 $marker;
    public final /* synthetic */ long $timestamp;
    public final /* synthetic */ RGt this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C55266ReI(AbstractC56275RzR abstractC56275RzR, RGt rGt, C142236l4 c142236l4, String str, long j, short s) {
        super(0);
        this.this$0 = rGt;
        this.$marker = c142236l4;
        this.$timestamp = j;
        this.$cancelReason = str;
        this.$loggerImpl = abstractC56275RzR;
        this.$cancelType = s;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        this.this$0.onFinishLogging(this.$marker, this.$timestamp, this.$cancelReason, false, null, this.$loggerImpl);
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.this$0.A00;
        C142236l4 c142236l4 = this.$marker;
        lightweightQuickPerformanceLogger.markerEnd(c142236l4.A08.A00, c142236l4.A06, this.$cancelType, this.$timestamp, TimeUnit.MILLISECONDS);
        this.this$0.A06(EnumC142226l3.A04, this.$marker);
        return C0Es.A00;
    }
}
