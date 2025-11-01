package p000X;

import com.facebook.rsys.call.gen.CallModel;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class E2G extends C0RQ implements Function1 {
    public static final E2G A00 = new E2G();

    public E2G() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C189608wU c189608wUA0T = AbstractC165617oR.A0T(obj);
        C30029E5s c30029E5s = new C072509z() { // from class: X.E5s
            @Override // p000X.C072509z, p000X.InterfaceC09470Kx
            public Object get(Object obj2) {
                return ((CallModel) obj2).remoteParticipants;
            }
        };
        C02M.A05("SubscriptionInitializerV3.selectProperty", -1455656415);
        try {
            C02M.A05("SubscriptionInitializerV3.selectProperty", 1947771470);
            try {
                C189608wU.A01(c189608wUA0T, AbstractC165637oT.A0u(CallModel.class, c189608wUA0T.A03), c30029E5s, null);
                C02M.A00(-1152715074);
                C02M.A00(-1521771642);
                return C0Es.A00;
            } catch (Throwable th) {
                C02M.A00(2005465211);
                throw th;
            }
        } catch (Throwable th2) {
            C02M.A00(-803286807);
            throw th2;
        }
    }
}
