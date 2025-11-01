package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.auth.model.NuxFollowUpAction;
import com.facebook.payments.p2p.model.PaymentCard;
import com.facebook.payments.p2p.model.VerificationFollowUpAction;
import com.facebook.payments.paymentmethods.model.PaymentMethod;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.Nvt, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49735Nvt implements InterfaceC50534OXh {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C46348Lxe A01;
    public final /* synthetic */ SettableFuture A02;
    public final /* synthetic */ String A03;

    public C49735Nvt(FbUserSession fbUserSession, C46348Lxe c46348Lxe, SettableFuture settableFuture, String str) {
        this.A01 = c46348Lxe;
        this.A02 = settableFuture;
        this.A00 = fbUserSession;
        this.A03 = str;
    }

    @Override // p000X.InterfaceC50534OXh
    public void CJW(PaymentMethod paymentMethod) {
        this.A02.setFuture(this.A01.A03.A09(this.A00, this.A03));
    }

    @Override // p000X.InterfaceC50534OXh
    public void CdG() {
        this.A02.set(MG4.CANCELLED);
    }

    @Override // p000X.InterfaceC50534OXh
    public void CdH(NuxFollowUpAction nuxFollowUpAction, PaymentCard paymentCard, VerificationFollowUpAction verificationFollowUpAction) {
        C46350Lxg c46350Lxg = this.A01.A03;
        FbUserSession fbUserSession = this.A00;
        c46350Lxg.A0I(fbUserSession, paymentCard);
        this.A02.setFuture(c46350Lxg.A09(fbUserSession, this.A03));
    }
}
