package p000X;

import com.facebook.rsys.state.gen.State;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class E2A extends C0RQ implements Function1 {
    public static final E2A A00 = new E2A();

    public E2A() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C189608wU c189608wUA0T = AbstractC165617oR.A0T(obj);
        C30026E5p c30026E5p = new C072509z() { // from class: X.E5p
            @Override // p000X.C072509z, p000X.InterfaceC09470Kx
            public Object get(Object obj2) {
                return AbstractC22355AkG.A0p(obj2);
            }
        };
        C02M.A05("SubscriptionInitializerV3.selectProperty", 1528223109);
        try {
            C02M.A05("SubscriptionInitializerV3.selectProperty", 1104633547);
            try {
                C189608wU.A01(c189608wUA0T, AbstractC165637oT.A0u(State.class, c189608wUA0T.A03), c30026E5p, null);
                C02M.A00(-1937267470);
                C02M.A00(-1855337044);
                return C0Es.A00;
            } catch (Throwable th) {
                C02M.A00(-739704834);
                throw th;
            }
        } catch (Throwable th2) {
            C02M.A00(-1181754196);
            throw th2;
        }
    }
}
