package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.smartcapture.logging.DefaultSmartCaptureLogger;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes8.dex */
public final class K7P implements InterfaceC44245KtR {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C41692Jlt A01;
    public final /* synthetic */ Integer A02;

    public K7P(FbUserSession fbUserSession, C41692Jlt c41692Jlt, Integer num) {
        this.A01 = c41692Jlt;
        this.A00 = fbUserSession;
        this.A02 = num;
    }

    @Override // p000X.InterfaceC44245KtR
    public void C16(AbstractC42488K9m abstractC42488K9m) {
        String str;
        JX9 jx9 = (JX9) this.A01.A01.get();
        FbUserSession fbUserSession = this.A00;
        Integer num = this.A02;
        C24750yX.A0G(fbUserSession, 0);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        switch (num.intValue()) {
            case 1:
                str = "CARRIER_NOTIFICATION_NEAR_EXPIRY";
                break;
            case 2:
                str = "CARRIER_NOTIFICATION_SIM_TOPUP";
                break;
            default:
                str = "CARRIER_NOTIFICATION_LOW_BALANCE";
                break;
        }
        graphQlQueryParamSetA0U.A06(DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE, str);
        SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C37966I2l.class, null, "CarrierInsightsNotifyServerGraphQLQuery", null, "fbandroid", null, -1802424252, 0, 323100192L, 323100192L, false, true)));
        C273418w.A0J(jx9.A04, KJX.A01(jx9, 4), settableFutureA0T);
    }
}
