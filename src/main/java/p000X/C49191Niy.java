package p000X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.payments.p2p.model.PaymentCard;
import com.facebook.payments.p2p.model.PaymentTransaction;
import com.facebook.payments.p2p.service.model.cards.FetchPaymentCardsResult;
import com.facebook.payments.p2p.service.model.transactions.FetchPaymentTransactionParams;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* renamed from: X.Niy */
/* loaded from: classes9.dex */
public final class C49191Niy implements CallerContextable {
    public static final String __redex_internal_original_name = "PaymentsSyncWebFetcher";
    public FbUserSession A00;
    public C5RA A01;
    public C48271MyO A02;
    public C49459Nof A03;
    public NG1 A04;
    public C48316MzA A05;
    public NMf A06;
    public N2R A07;
    public N0x A08;
    public N1Z A09;
    public C49509Npi A0A;
    public C45249Laf A0B;
    public C49466Nom A0C;
    public C45250Lah A0D;
    public C45251Lai A0E;

    public void A00() {
        FetchPaymentCardsResult fetchPaymentCardsResult = (FetchPaymentCardsResult) this.A01.A00(this.A0A, null, null);
        PaymentCard paymentCard = fetchPaymentCardsResult.A00;
        FbUserSession fbUserSession = this.A00;
        if (paymentCard != null) {
            NMf.A01(fbUserSession, paymentCard);
        } else {
            NMf.A00(fbUserSession);
        }
        NMf.A02(fbUserSession, fetchPaymentCardsResult.A01);
        N1Z n1z = this.A09;
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.setAction("com.facebook.messaging.payment.ACTION_PAYMENT_CARD_CACHE_UPDATED");
        C1BN.A0B();
        n1z.A00.Cur(intentA03);
    }

    public void A01(String str) {
        C5RA c5ra = this.A01;
        C45250Lah c45250Lah = this.A0D;
        EnumC28211Dd enumC28211Dd = EnumC28211Dd.A02;
        FetchPaymentTransactionParams fetchPaymentTransactionParams = new FetchPaymentTransactionParams();
        Preconditions.checkNotNull(str);
        fetchPaymentTransactionParams.A01 = str;
        fetchPaymentTransactionParams.A00 = enumC28211Dd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        PaymentTransaction paymentTransaction = (PaymentTransaction) c5ra.A00(c45250Lah, null, fetchPaymentTransactionParams);
        this.A08.A01(paymentTransaction);
        this.A05.A00(paymentTransaction);
        this.A09.A00(paymentTransaction.A07, Long.parseLong(paymentTransaction.A0B));
    }
}
