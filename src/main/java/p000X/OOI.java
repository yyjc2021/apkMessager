package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OOI extends C0RQ implements Function0 {
    public static final OOI A00 = new OOI();

    public OOI() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        QuickPerformanceLogger quickPerformanceLoggerA0m = AbstractC22359AkK.A0m();
        C24750yX.A0G(quickPerformanceLoggerA0m, 1);
        O19 o19 = new O19();
        o19.A00 = quickPerformanceLoggerA0m;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return o19;
    }
}
