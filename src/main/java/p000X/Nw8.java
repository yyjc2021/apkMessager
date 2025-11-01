package p000X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.paymentmethods.cardform.CardFormParams;
import com.facebook.payments.paymentmethods.model.FbPaymentCard;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes9.dex */
public final class Nw8 implements InterfaceC50842OfC {
    public InterfaceC76673fl A00;
    public NwB A01;
    public AbstractC48678NGv A02;

    @Override // p000X.InterfaceC50842OfC
    public ListenableFuture CXW(FbUserSession fbUserSession, C48200Mvp c48200Mvp, CardFormParams cardFormParams) {
        Intent intentA03 = AbstractC76803hP.A03();
        FbPaymentCard fbPaymentCard = cardFormParams.AeC().fbPaymentCard;
        if (fbPaymentCard != null) {
            C47815Moi c47815Moi = (C47815Moi) C1C7.A03(this.A00, fbUserSession, 132005);
            c47815Moi.A00.put(fbPaymentCard.getId(), c48200Mvp.A0A);
        }
        intentA03.putExtra("cvv_code", c48200Mvp.A0A);
        this.A02.A05(new C47959MrA(AbstractC44812L6r.A0F(intentA03), C0RG.A00));
        return AbstractC76803hP.A0E(true);
    }

    @Override // p000X.InterfaceC50842OfC
    public ListenableFuture Ch6(CardFormParams cardFormParams, C47959MrA c47959MrA) {
        return this.A01.Ch6(cardFormParams, c47959MrA);
    }

    @Override // p000X.OUO
    public final void D2e(AbstractC48678NGv abstractC48678NGv) {
        this.A02 = abstractC48678NGv;
        this.A01.A0C = abstractC48678NGv;
    }
}
