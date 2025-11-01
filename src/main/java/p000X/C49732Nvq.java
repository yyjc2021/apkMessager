package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.auth.model.NuxFollowUpAction;
import com.facebook.payments.p2p.model.PaymentCard;
import com.facebook.payments.p2p.model.VerificationFollowUpAction;
import com.facebook.payments.paymentmethods.model.PaymentMethod;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.Nvq, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49732Nvq implements InterfaceC50534OXh {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C46348Lxe A01;

    public C49732Nvq(FbUserSession fbUserSession, C46348Lxe c46348Lxe) {
        this.A01 = c46348Lxe;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC50534OXh
    public void CJW(PaymentMethod paymentMethod) {
    }

    @Override // p000X.InterfaceC50534OXh
    public void CdG() {
        C46350Lxg c46350Lxg = this.A01.A03;
        SettableFuture settableFuture = c46350Lxg.A0G;
        if (settableFuture != null) {
            settableFuture.set(MG4.CANCELLED);
            c46350Lxg.A0G = null;
        }
    }

    @Override // p000X.InterfaceC50534OXh
    public void CdH(NuxFollowUpAction nuxFollowUpAction, PaymentCard paymentCard, VerificationFollowUpAction verificationFollowUpAction) {
        this.A01.A03.A0I(this.A00, paymentCard);
    }
}
