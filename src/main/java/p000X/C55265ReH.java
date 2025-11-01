package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import kotlin.jvm.functions.Function0;

/* renamed from: X.ReH */
/* loaded from: classes10.dex */
public final class C55265ReH extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f3246$t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final String A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C55265ReH(RGt rGt, C142236l4 c142236l4, String str, String str2, int i) {
        super(0);
        this.f3246$t = i;
        this.A01 = rGt;
        this.A00 = c142236l4;
        this.A02 = str;
        this.A03 = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        int i = this.f3246$t;
        RGt rGt = (RGt) this.A01;
        if (i != 0) {
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = rGt.A00;
            C142236l4 c142236l4 = (C142236l4) this.A00;
            lightweightQuickPerformanceLogger.markerAnnotate(c142236l4.A08.A00, c142236l4.A06, this.A02, this.A03);
        } else {
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = rGt.A00;
            C142236l4 c142236l42 = (C142236l4) this.A00;
            lightweightQuickPerformanceLogger2.markerAnnotateCrucialForUserFlow(c142236l42.A08.A00, c142236l42.A06, this.A02, this.A03);
        }
        return C0Es.A00;
    }
}
