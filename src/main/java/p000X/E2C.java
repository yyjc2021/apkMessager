package p000X;

import com.facebook.rsys.call.gen.CallModel;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class E2C extends C0RQ implements Function1 {
    public static final E2C A00 = new E2C();

    public E2C() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C189608wU c189608wUA0T = AbstractC165617oR.A0T(obj);
        C30027E5q c30027E5q = new C072509z() { // from class: X.E5q
            @Override // p000X.C072509z, p000X.InterfaceC09470Kx
            public Object get(Object obj2) {
                return AbstractC22363AkO.A0j(obj2);
            }
        };
        C02M.A05("SubscriptionInitializerV3.selectProperty", 1408758084);
        try {
            C02M.A05("SubscriptionInitializerV3.selectProperty", -1851772270);
            try {
                C189608wU.A01(c189608wUA0T, AbstractC165637oT.A0u(CallModel.class, c189608wUA0T.A03), c30027E5q, null);
                C02M.A00(-1920261430);
                C02M.A00(964101894);
                return C0Es.A00;
            } catch (Throwable th) {
                C02M.A00(-155273487);
                throw th;
            }
        } catch (Throwable th2) {
            C02M.A00(-1674582828);
            throw th2;
        }
    }
}
