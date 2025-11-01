package p000X;

import com.facebook.rsys.call.gen.CallModel;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class E28 extends C0RQ implements Function1 {
    public static final E28 A00 = new E28();

    public E28() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C189608wU c189608wUA0T = AbstractC165617oR.A0T(obj);
        C30025E5o c30025E5o = new C072509z() { // from class: X.E5o
            @Override // p000X.C072509z, p000X.InterfaceC09470Kx
            public Object get(Object obj2) {
                return AbstractC22363AkO.A0j(obj2);
            }
        };
        C02M.A05("SubscriptionInitializerV3.selectProperty", 546004827);
        try {
            C02M.A05("SubscriptionInitializerV3.selectProperty", -275365075);
            try {
                C189608wU.A01(c189608wUA0T, AbstractC165637oT.A0u(CallModel.class, c189608wUA0T.A03), c30025E5o, null);
                C02M.A00(-1583609146);
                C02M.A00(-43153493);
                return C0Es.A00;
            } catch (Throwable th) {
                C02M.A00(1035688324);
                throw th;
            }
        } catch (Throwable th2) {
            C02M.A00(-1035791136);
            throw th2;
        }
    }
}
