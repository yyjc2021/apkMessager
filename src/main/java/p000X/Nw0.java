package p000X;

import android.content.Intent;
import com.facebook.payments.p2p.model.PaymentCard;
import com.facebook.payments.p2p.util.P2pCardFormParams;
import com.facebook.payments.paymentmethods.cardform.CardFormParams;
import com.facebook.payments.paymentmethods.model.FbPaymentCard;
import com.facebook.payments.paymentmethods.model.FbPaymentCardType;
import com.google.common.base.Preconditions;

/* loaded from: classes9.dex */
public final class Nw0 implements InterfaceC50564OYy {
    public final Nw1 A00 = (Nw1) AbstractC272018e.A05(132140);

    @Override // p000X.InterfaceC50564OYy
    public String AeD(CardFormParams cardFormParams) {
        return this.A00.AeD(cardFormParams);
    }

    @Override // p000X.InterfaceC50564OYy
    public Intent Atz(CardFormParams cardFormParams) {
        return null;
    }

    @Override // p000X.InterfaceC50564OYy
    public boolean BVc(CardFormParams cardFormParams) {
        return !((P2pCardFormParams) cardFormParams).A07;
    }

    @Override // p000X.InterfaceC50564OYy
    public boolean BVd(CardFormParams cardFormParams) {
        return false;
    }

    @Override // p000X.InterfaceC50564OYy
    public boolean BXH(CardFormParams cardFormParams) {
        return !((P2pCardFormParams) cardFormParams).A07;
    }

    @Override // p000X.InterfaceC50564OYy
    public boolean BXS(CardFormParams cardFormParams, FbPaymentCardType fbPaymentCardType) {
        return this.A00.BXS(cardFormParams, fbPaymentCardType);
    }

    @Override // p000X.InterfaceC50564OYy
    public boolean Bb4(CardFormParams cardFormParams) {
        return !((P2pCardFormParams) cardFormParams).A07;
    }

    @Override // p000X.InterfaceC50564OYy
    public boolean D9I(CardFormParams cardFormParams) {
        P2pCardFormParams p2pCardFormParams = (P2pCardFormParams) cardFormParams;
        FbPaymentCard fbPaymentCard = cardFormParams.AeC().fbPaymentCard;
        if (p2pCardFormParams.A07 || !p2pCardFormParams.A09) {
            return false;
        }
        Preconditions.checkNotNull(fbPaymentCard);
        return !((PaymentCard) fbPaymentCard).Bck();
    }

    @Override // p000X.InterfaceC50564OYy
    public boolean D9J(CardFormParams cardFormParams) {
        P2pCardFormParams p2pCardFormParams = (P2pCardFormParams) cardFormParams;
        return !p2pCardFormParams.A07 && this.A00.D9J(cardFormParams) && p2pCardFormParams.A09;
    }

    @Override // p000X.InterfaceC50564OYy
    public boolean D9K(CardFormParams cardFormParams) {
        P2pCardFormParams p2pCardFormParams = (P2pCardFormParams) cardFormParams;
        return !p2pCardFormParams.A07 && p2pCardFormParams.A09;
    }
}
