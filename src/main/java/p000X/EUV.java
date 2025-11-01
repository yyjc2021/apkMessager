package p000X;

import com.facebook.auth.component.listener.interfaces.AuthenticationResult;
import com.facebook.push.mqtt.service.ClientSubscriptionAutoSubscriber;

/* loaded from: classes7.dex */
public final class EUV extends OGL {
    public static final String __redex_internal_original_name = "CollectiveAuthOperationListenerImpl$37";
    public final /* synthetic */ AuthenticationResult A00;
    public final /* synthetic */ N1A A01;
    public final /* synthetic */ C48087MtP A02;

    /* JADX WARN: Illegal instructions before constructor call */
    public EUV(AuthenticationResult authenticationResult, N1A n1a, C48087MtP c48087MtP, Class cls) {
        String strA00 = AbstractC44809L6o.A00(43);
        this.A01 = n1a;
        this.A00 = authenticationResult;
        this.A02 = c48087MtP;
        super(cls, "ClientSubscriptionAutoSubscriber", strA00);
    }

    @Override // p000X.OGL
    public void A01() {
        ClientSubscriptionAutoSubscriber clientSubscriptionAutoSubscriber = (ClientSubscriptionAutoSubscriber) this.A01.A0E.get();
        C1BN.A0B();
        clientSubscriptionAutoSubscriber.A01();
    }
}
