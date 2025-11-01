package p000X;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* renamed from: X.0Ae */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC07300Ae {
    public static final int A00 = A00();

    public static final InterfaceC17500kW A01(Function2 function2, InterfaceC17500kW interfaceC17500kW, int i) {
        AnonymousClass188 anonymousClass188 = new AnonymousClass188(function2, interfaceC17500kW, 1);
        if (i <= 0) {
            throw AbstractC10760Rg.A03("Expected positive concurrency level, but had ", i);
        }
        if (i == 1) {
            return new AnonymousClass187(anonymousClass188, 1);
        }
        C0UY c0uy = new C0UY(C0RG.A00, C0AR.A00, -2);
        c0uy.A01 = anonymousClass188;
        c0uy.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c0uy;
    }

    public static final int A00() {
        return (int) AbstractC42551tt.A00(16L, "kotlinx.coroutines.flow.defaultConcurrency", 2147483647L);
    }

    public static final C07310Af A02(Function3 function3, InterfaceC17500kW interfaceC17500kW) {
        return new C07310Af(C0RG.A00, C0AR.A00, function3, interfaceC17500kW, -2);
    }

    public static final C0UN A03(InterfaceC17500kW... interfaceC17500kWArr) {
        C16X c16x = new C16X(interfaceC17500kWArr);
        C0UN c0un = new C0UN(C0RG.A00, C0AR.A00, -2);
        c0un.A00 = c16x;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c0un;
    }
}
