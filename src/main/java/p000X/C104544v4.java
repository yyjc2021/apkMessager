package p000X;

import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;

/* renamed from: X.4v4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C104544v4 implements InterfaceC164807mn {
    public long A00;
    public final UserFlowConfig A01;
    public final UserFlowLogger A02;

    public C104544v4() {
        UserFlowLogger userFlowLogger = (UserFlowLogger) C272118f.A01(65687);
        C24750yX.A0G(userFlowLogger, 1);
        this.A02 = userFlowLogger;
        this.A00 = userFlowLogger.generateFlowId(28522275, 0);
        this.A01 = new UserFlowConfig("launchPurchaseFlow", false);
    }

    @Override // p000X.InterfaceC164807mn
    public void A8f(String str, String str2) {
        this.A02.flowAnnotate(this.A00, str, str2);
    }

    @Override // p000X.InterfaceC164807mn
    public void AE6() {
        this.A02.flowEndCancel(this.A00, CancelReason.USER_CANCELLED);
    }

    @Override // p000X.InterfaceC164807mn
    public void ARL() {
        this.A02.flowEndSuccess(this.A00);
    }

    @Override // p000X.InterfaceC164807mn
    public void ATD(String str) {
        C24750yX.A0G(str, 0);
        this.A02.flowEndFail(this.A00, str, null);
    }

    @Override // p000X.InterfaceC164807mn
    public void Bfn(String str, String str2, String str3) {
        AbstractC93754aD.A1K(str, str3);
        UserFlowLogger userFlowLogger = this.A02;
        userFlowLogger.flowAnnotate(this.A00, "external_product_id", str);
        userFlowLogger.flowAnnotate(this.A00, "internal_product_id", str2);
        userFlowLogger.flowAnnotate(this.A00, "product", str3);
    }

    @Override // p000X.InterfaceC164807mn
    public void BiQ(String str) {
        this.A02.flowMarkPoint(this.A00, str);
    }

    @Override // p000X.InterfaceC164807mn
    public void DC9() {
        UserFlowLogger userFlowLogger = this.A02;
        long jGenerateFlowId = userFlowLogger.generateFlowId(28522275, 0);
        this.A00 = jGenerateFlowId;
        userFlowLogger.flowStartIfNotOngoing(jGenerateFlowId, this.A01);
    }
}
