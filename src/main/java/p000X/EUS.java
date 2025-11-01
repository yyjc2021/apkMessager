package p000X;

import com.facebook.push.mqtt.service.ClientSubscriptionAutoSubscriber;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes7.dex */
public final class EUS extends OGL {
    public static final String __redex_internal_original_name = "CollectiveAuthOperationListenerImpl$75";
    public final /* synthetic */ N1A A00;
    public final /* synthetic */ C48087MtP A01;

    /* JADX WARN: Illegal instructions before constructor call */
    public EUS(N1A n1a, C48087MtP c48087MtP, QuickPerformanceLogger quickPerformanceLogger, Class cls, AtomicInteger atomicInteger) {
        String strA00 = AbstractC44809L6o.A00(45);
        this.A00 = n1a;
        this.A01 = c48087MtP;
        super(quickPerformanceLogger, cls, "BeforeLogout", "ClientSubscriptionAutoSubscriber", strA00, "type", atomicInteger, 9699331, true);
    }

    @Override // p000X.OGL
    public void A01() {
        ClientSubscriptionAutoSubscriber clientSubscriptionAutoSubscriber = (ClientSubscriptionAutoSubscriber) this.A00.A0E.get();
        C1BN.A0B();
        clientSubscriptionAutoSubscriber.A01();
    }
}
