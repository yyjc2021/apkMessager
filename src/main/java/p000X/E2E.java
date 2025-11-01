package p000X;

import com.facebook.rsys.call.gen.CallModel;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class E2E extends C0RQ implements Function1 {
    public static final E2E A00 = new E2E();

    public E2E() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C189608wU c189608wUA0T = AbstractC165617oR.A0T(obj);
        C30028E5r c30028E5r = new C072509z() { // from class: X.E5r
            @Override // p000X.C072509z, p000X.InterfaceC09470Kx
            public Object get(Object obj2) {
                return AbstractC22363AkO.A0j(obj2);
            }
        };
        C02M.A05("SubscriptionInitializerV3.selectProperty", 2139259710);
        try {
            C02M.A05("SubscriptionInitializerV3.selectProperty", -780763996);
            try {
                C189608wU.A01(c189608wUA0T, AbstractC165637oT.A0u(CallModel.class, c189608wUA0T.A03), c30028E5r, null);
                C02M.A00(-1982401839);
                C02M.A00(953137000);
                return C0Es.A00;
            } catch (Throwable th) {
                C02M.A00(-2077760318);
                throw th;
            }
        } catch (Throwable th2) {
            C02M.A00(776217255);
            throw th2;
        }
    }
}
