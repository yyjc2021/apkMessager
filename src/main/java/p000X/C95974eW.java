package p000X;

import android.os.Handler;
import com.facebook.appperf.loopermessages.LooperMonitor;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.lang.reflect.InvocationTargetException;
import redex.C$StoreFenceHelper;

/* renamed from: X.4eW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C95974eW extends AbstractC23570vN {
    @Override // p000X.InterfaceC09380Kk
    public String getName() {
        return "HandlerThreadWatchdogInitializer";
    }

    @Override // p000X.InterfaceC09380Kk
    public void init() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C0LY c0lyA0T = AbstractC93734aB.A0T(this);
        AbstractC83773um.A00(c0lyA0T, "Config is NOT integrated with the app.");
        C0NX c0nxA06 = A06();
        if (c0nxA06 != null) {
            AbstractC93744aC.A17(FbInjector.A00());
            if (C18N.A1X(C1CO.A08(), 36316787468545707L)) {
                Handler handlerAav = c0lyA0T.Aav();
                ((MobileConfigUnsafeContext) AbstractC93764aE.A0K()).AxI(36598262445380059L);
                long jA08 = C18N.A08(AbstractC93764aE.A0K(), 36598262445314522L);
                int iA08 = C18N.A08(AbstractC93764aE.A0K(), 36598262445445596L);
                boolean zA1N = AnonymousClass001.A1N(C18N.A1X(AbstractC93764aE.A0K(), 36316787469069999L) ? 1 : 0);
                C24750yX.A0G(handlerAav, 1);
                MUA mua = new MUA();
                mua.A02 = handlerAav;
                mua.A03 = c0nxA06;
                mua.A01 = jA08;
                mua.A00 = iA08;
                mua.A04 = zA1N;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C48997Nei c48997Nei = new C48997Nei();
                c48997Nei.A00 = mua;
                c48997Nei.A01 = AnonymousClass016.A00(C0RG.A0C, new L72(c48997Nei, 12));
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (C18P.A1Z(AbstractC47623MlS.A04)) {
                    LooperMonitor.INSTANCE.start(c48997Nei);
                }
            }
        }
    }
}
