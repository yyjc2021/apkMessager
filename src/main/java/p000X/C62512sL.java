package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2sL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62512sL implements C0RO, Function0 {

    /* renamed from: $t */
    public final int f171$t;

    public C62512sL(int i) {
        this.f171$t = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        InterfaceC12540aG interfaceC12540aG;
        switch (this.f171$t) {
            case 0:
                C02M.A05("AnalyticsClientModule.createAnalyticsLogger", 1466360990);
                try {
                    C1ND c1nd = (C1ND) C272118f.A01(16530);
                    synchronized (c1nd) {
                        interfaceC12540aG = c1nd.A00.A00;
                    }
                    C02M.A00(-1570377997);
                    return interfaceC12540aG;
                } catch (Throwable th) {
                    C02M.A00(-1731445831);
                    throw th;
                }
            case 1:
                Context contextA00 = FbInjector.A00();
                C271818c c271818cA00 = C271818c.A00(65919);
                C271818c c271818cA002 = C271818c.A00(16950);
                C271818c c271818cA003 = C271818c.A00(131762);
                Set setA02 = C272118f.A02(96);
                C49Q c49q = (C49Q) C272118f.A01(131088);
                C271818c c271818cA004 = C271818c.A00(131127);
                C271818c c271818cA005 = C271818c.A00(131766);
                C271818c c271818cA006 = C271818c.A00(114759);
                new C271918d((InterfaceC76673fl) null, 66224);
                return AbstractC27641Ak.A00(contextA00, c271818cA00, c271818cA002, c271818cA003, c271818cA004, c271818cA005, c271818cA006, null, c49q, new C3SV(), null, setA02, 1);
            case 2:
                return AbstractC28271Dl.A00();
            default:
                return null;
        }
    }
}
