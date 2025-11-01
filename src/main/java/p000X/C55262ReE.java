package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import kotlin.jvm.functions.Function0;

/* renamed from: X.ReE */
/* loaded from: classes10.dex */
public final class C55262ReE extends C0RQ implements Function0 {
    public final /* synthetic */ String $key;
    public final /* synthetic */ C142236l4 $marker;
    public final /* synthetic */ double $value;
    public final /* synthetic */ RGt this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C55262ReE(RGt rGt, C142236l4 c142236l4, String str, double d) {
        super(0);
        this.this$0 = rGt;
        this.$marker = c142236l4;
        this.$key = str;
        this.$value = d;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.this$0.A00;
        C142236l4 c142236l4 = this.$marker;
        lightweightQuickPerformanceLogger.markerAnnotate(c142236l4.A08.A00, c142236l4.A06, this.$key, this.$value);
        return C0Es.A00;
    }
}
