package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.p2p.model.PaymentCard;
import com.facebook.payments.p2p.service.model.cards.DeletePaymentCardParams;
import com.facebook.payments.paymentmethods.cardform.CardFormParams;
import com.facebook.payments.paymentmethods.model.PaymentOption;
import com.facebook.user.model.User;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NwA implements InterfaceC50842OfC {
    public Context A00;
    public C0NH A01;
    public InterfaceC76673fl A02;
    public NjN A03;
    public NwB A04;
    public AbstractC48678NGv A05;
    public Executor A06;

    public static C47g A00(FbUserSession fbUserSession, NwA nwA, C47959MrA c47959MrA) {
        String string = c47959MrA.A00.getString("payment_card_id", null);
        Preconditions.checkNotNull(string);
        C47g c47gA04 = nwA.A03.A04(fbUserSession, string, ((User) AbstractC272018e.A07(nwA.A00, 69404)).A17);
        C1E6.A0E(new C45219La3(fbUserSession, nwA, 2), c47gA04, nwA.A06);
        return c47gA04;
    }

    @Override // p000X.InterfaceC50842OfC
    public ListenableFuture CXW(FbUserSession fbUserSession, C48200Mvp c48200Mvp, CardFormParams cardFormParams) {
        String strValueOf;
        PaymentCard paymentCard = (PaymentCard) cardFormParams.AeC().fbPaymentCard;
        String strValueOf2 = String.valueOf(paymentCard.A07);
        Context context = this.A00;
        NjN njN = this.A03;
        C24750yX.A0I(fbUserSession, strValueOf2);
        AbstractC22360AkL.A1O(context, njN);
        String str = c48200Mvp.A08;
        if (str == null) {
            throw AnonymousClass001.A0P("cardNumber is null when attempting to edit a card");
        }
        String str2 = c48200Mvp.A0A;
        if (str2 == null) {
            throw AnonymousClass001.A0P("csc is null when attempting to edit a card");
        }
        int i = c48200Mvp.A00;
        if (i <= 0 || i > 12) {
            throw AnonymousClass001.A0P("invalid card expiration month");
        }
        int i2 = c48200Mvp.A01;
        if (i2 <= 0 || (strValueOf = String.valueOf(i2)) == null || strValueOf.length() != 2) {
            throw AnonymousClass001.A0P("invalid card expiration year");
        }
        String str3 = c48200Mvp.A07;
        if (str3 == null) {
            throw AnonymousClass001.A0P("billingZip is null when attempting to edit a card");
        }
        M7U m7uA00 = AbstractC47399MhU.A00(context, AbstractC47323MgB.A00(context, str, str2, String.valueOf(i), strValueOf, strValueOf2), new OP5(fbUserSession, njN, strValueOf2, str3, i, i2), C50385OPv.A00, C50386OPw.A00);
        NKp.A03(m7uA00);
        C45036LLe c45036LLe = ((NKp) m7uA00).A03;
        C24750yX.A0C(c45036LLe);
        SettableFuture settableFutureA00 = AbstractC47414Mhj.A00(c45036LLe);
        C1E6.A0E(new C45187LWh(1, fbUserSession, this, paymentCard, C1C7.A03(this.A02, fbUserSession, 132005), c48200Mvp, cardFormParams), settableFutureA00, this.A06);
        return settableFutureA00;
    }

    @Override // p000X.InterfaceC50842OfC
    public ListenableFuture Ch6(CardFormParams cardFormParams, C47959MrA c47959MrA) {
        Bundle bundle = c47959MrA.A00;
        String string = bundle.getString("extra_mutation", null);
        FbUserSession fbUserSessionA0F = ECI.A0F(this.A02);
        if ("action_set_primary".equals(string)) {
            return A00(fbUserSessionA0F, this, c47959MrA);
        }
        if (!"action_delete_payment_card".equals(string)) {
            return this.A04.Ch6(cardFormParams, c47959MrA);
        }
        this.A04.A04(cardFormParams);
        PaymentOption paymentOption = (PaymentOption) bundle.getParcelable("extra_fb_payment_card");
        Preconditions.checkNotNull(paymentOption);
        NjN njN = this.A03;
        String id = paymentOption.getId();
        Bundle bundleA0G = C18N.A0G();
        DeletePaymentCardParams deletePaymentCardParams = new DeletePaymentCardParams();
        deletePaymentCardParams.A00 = id;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        bundleA0G.putParcelable("deletePaymentCardParams", deletePaymentCardParams);
        C1EZ c1ezA01 = NjN.A01(bundleA0G, fbUserSessionA0F, njN, C18M.A00(1214));
        C1E6.A0E(new C45193LWo(4, paymentOption, cardFormParams, fbUserSessionA0F, this), c1ezA01, this.A06);
        return c1ezA01;
    }

    @Override // p000X.OUO
    public void D2e(AbstractC48678NGv abstractC48678NGv) {
        this.A05 = abstractC48678NGv;
        this.A04.A0C = abstractC48678NGv;
    }
}
