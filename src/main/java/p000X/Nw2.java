package p000X;

import android.content.Intent;
import com.facebook.payments.paymentmethods.cardform.CardFormParams;
import com.facebook.payments.paymentmethods.model.FbPaymentCardType;

/* loaded from: classes9.dex */
public final class Nw2 implements InterfaceC50564OYy {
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
        return false;
    }

    @Override // p000X.InterfaceC50564OYy
    public boolean BVd(CardFormParams cardFormParams) {
        return false;
    }

    @Override // p000X.InterfaceC50564OYy
    public boolean BXH(CardFormParams cardFormParams) {
        return false;
    }

    @Override // p000X.InterfaceC50564OYy
    public boolean BXS(CardFormParams cardFormParams, FbPaymentCardType fbPaymentCardType) {
        return this.A00.BXS(cardFormParams, fbPaymentCardType);
    }

    @Override // p000X.InterfaceC50564OYy
    public boolean Bb4(CardFormParams cardFormParams) {
        return true;
    }

    @Override // p000X.InterfaceC50564OYy
    public boolean D9I(CardFormParams cardFormParams) {
        return this.A00.D9I(cardFormParams);
    }

    @Override // p000X.InterfaceC50564OYy
    public boolean D9J(CardFormParams cardFormParams) {
        return this.A00.D9J(cardFormParams);
    }

    @Override // p000X.InterfaceC50564OYy
    public boolean D9K(CardFormParams cardFormParams) {
        return true;
    }
}
