package p000X;

import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;

/* renamed from: X.1Vw */
/* loaded from: classes2.dex */
public final class C31681Vw extends AbstractC31671Vv {
    public UserFlowLogger A00;

    @Override // p000X.AbstractC31671Vv
    public void A01() {
        this.A00.flowEndSuccess(super.A00);
        super.A00 = 0L;
    }

    @Override // p000X.AbstractC31671Vv
    public void A02() {
        if (super.A00 == 0) {
            UserFlowLogger userFlowLogger = this.A00;
            long jGenerateNewFlowId = userFlowLogger.generateNewFlowId(132191320);
            super.A00 = jGenerateNewFlowId;
            userFlowLogger.flowStartIfNotOngoing(jGenerateNewFlowId, new UserFlowConfig("msys_bootstrap_pre_logger", false));
        }
    }
}
