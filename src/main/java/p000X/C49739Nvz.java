package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.common.locale.Country;
import com.facebook.payments.p2p.util.P2pCardFormParams;
import com.facebook.payments.paymentmethods.cardform.CardFormParams;
import com.facebook.payments.paymentmethods.model.FbPaymentCardType;

/* renamed from: X.Nvz, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49739Nvz implements InterfaceC50564OYy {
    public Context A00;
    public Nw1 A01;

    @Override // p000X.InterfaceC50564OYy
    public String AeD(CardFormParams cardFormParams) {
        return ((P2pCardFormParams) cardFormParams).A05 ? this.A01.AeD(cardFormParams) : this.A00.getString(2132017962);
    }

    @Override // p000X.InterfaceC50564OYy
    public Intent Atz(CardFormParams cardFormParams) {
        if (((P2pCardFormParams) cardFormParams).A05) {
            return null;
        }
        return AbstractC93734aB.A0C().setData(AbstractC93734aB.A0H("https://m.facebook.com/help/messenger-app/android/1528535330720775"));
    }

    @Override // p000X.InterfaceC50564OYy
    public boolean BVc(CardFormParams cardFormParams) {
        return true;
    }

    @Override // p000X.InterfaceC50564OYy
    public boolean BVd(CardFormParams cardFormParams) {
        return !Country.A01.equals(cardFormParams.AeC().A00);
    }

    @Override // p000X.InterfaceC50564OYy
    public boolean BXH(CardFormParams cardFormParams) {
        return true;
    }

    @Override // p000X.InterfaceC50564OYy
    public boolean BXS(CardFormParams cardFormParams, FbPaymentCardType fbPaymentCardType) {
        if (((P2pCardFormParams) cardFormParams).A05) {
            return this.A01.BXS(cardFormParams, fbPaymentCardType);
        }
        int iOrdinal = fbPaymentCardType.ordinal();
        return iOrdinal == 6 || iOrdinal == 4;
    }

    @Override // p000X.InterfaceC50564OYy
    public boolean Bb4(CardFormParams cardFormParams) {
        return true;
    }

    @Override // p000X.InterfaceC50564OYy
    public boolean D9I(CardFormParams cardFormParams) {
        return this.A01.D9I(cardFormParams);
    }

    @Override // p000X.InterfaceC50564OYy
    public boolean D9J(CardFormParams cardFormParams) {
        return this.A01.D9J(cardFormParams);
    }

    @Override // p000X.InterfaceC50564OYy
    public boolean D9K(CardFormParams cardFormParams) {
        return this.A01.D9K(cardFormParams);
    }
}
