package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.auth.model.NuxFollowUpAction;
import com.facebook.payments.p2p.model.PaymentCard;
import com.facebook.payments.p2p.model.VerificationFollowUpAction;
import com.facebook.payments.paymentmethods.model.PaymentMethod;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes9.dex */
public final class Nvu implements InterfaceC50534OXh {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ N2Z A01;
    public final /* synthetic */ NvZ A02;
    public final /* synthetic */ SettableFuture A03;

    public Nvu(FbUserSession fbUserSession, N2Z n2z, NvZ nvZ, SettableFuture settableFuture) {
        this.A02 = nvZ;
        this.A03 = settableFuture;
        this.A00 = fbUserSession;
        this.A01 = n2z;
    }

    @Override // p000X.InterfaceC50534OXh
    public void CJW(PaymentMethod paymentMethod) {
        ECG.A1S(this.A03, true);
        C6UO c6uo = this.A02.A06;
        MZp mZpA00 = NEc.A00(this.A01, "success");
        mZpA00.A01(MLA.A01);
        mZpA00.A03(paymentMethod);
        c6uo.A06(mZpA00);
    }

    @Override // p000X.InterfaceC50534OXh
    public void CdG() {
        ECG.A1S(this.A03, false);
        C6UO c6uo = this.A02.A06;
        MZp mZpA00 = NEc.A00(this.A01, "cancel_click");
        mZpA00.A01(MLA.A01);
        c6uo.A06(mZpA00);
    }

    @Override // p000X.InterfaceC50534OXh
    public void CdH(NuxFollowUpAction nuxFollowUpAction, PaymentCard paymentCard, VerificationFollowUpAction verificationFollowUpAction) {
        ECG.A1S(this.A03, true);
        C6UO c6uo = this.A02.A06;
        MZp mZpA00 = NEc.A00(this.A01, "success");
        mZpA00.A01(MLA.A01);
        mZpA00.A03(paymentCard);
        c6uo.A06(mZpA00);
    }
}
