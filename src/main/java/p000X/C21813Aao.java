package p000X;

import com.facebook.rsys.call.gen.CallModel;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Aao */
/* loaded from: classes5.dex */
public final class C21813Aao extends C0RQ implements Function1 {
    public static final C21813Aao A00 = new C21813Aao();

    public C21813Aao() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C189608wU c189608wUA0T = AbstractC165617oR.A0T(obj);
        AXE axe = AXE.A00;
        C02M.A05("SubscriptionInitializerV3.selectProperty", -773164466);
        try {
            C02M.A05("SubscriptionInitializerV3.selectProperty", -1492838875);
            try {
                C189608wU.A01(c189608wUA0T, AbstractC165637oT.A0u(CallModel.class, c189608wUA0T.A03), axe, null);
                C02M.A00(1862977406);
                C02M.A00(1919806856);
                return C0Es.A00;
            } catch (Throwable th) {
                C02M.A00(1241082077);
                throw th;
            }
        } catch (Throwable th2) {
            C02M.A00(1025615510);
            throw th2;
        }
    }
}
