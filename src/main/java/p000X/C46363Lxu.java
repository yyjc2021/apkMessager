package p000X;

import android.content.Intent;
import android.os.Parcelable;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.payments.p2p.service.model.transactions.DeclinePaymentParams;
import com.facebook.payments.p2p.service.model.transactions.FetchMoreTransactionsParams;

/* renamed from: X.Lxu */
/* loaded from: classes9.dex */
public final class C46363Lxu extends AbstractC71343Pu {
    public C5RA A00;
    public N1Z A01;
    public C49461Noh A02;
    public C49462Noi A03;
    public C49463Noj A04;
    public C49509Npi A05;
    public C49464Nok A06;
    public C49465Nol A07;
    public C9D0 A08;
    public C49487Np8 A09;
    public NoD A0A;
    public C49441NoK A0B;
    public C49497NpQ A0C;
    public NoE A0D;
    public C45248Lae A0E;
    public C45249Laf A0F;
    public C45253Lak A0G;
    public C49436NoF A0H;
    public C49467Non A0I;
    public C46366Lxx A0J;
    public C46367Lxy A0K;
    public C46368Lxz A0L;
    public C45250Lah A0M;
    public C45251Lai A0N;
    public C49468Noo A0O;
    public C49437NoG A0P;
    public C49438NoH A0Q;
    public C49446NoP A0R;
    public C49469Nop A0S;
    public C49488Np9 A0T;
    public InterfaceC12750aj A0U;

    @Override // p000X.AbstractC71343Pu
    public OperationResult A00(C4G0 c4g0, C1NL c1nl) {
        Parcelable parcelable = c1nl.A00.getParcelable("addPaymentCardParams");
        return AbstractC44815L6u.A0D(this.A02, this.A00, parcelable);
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A01(C4G0 c4g0, C1NL c1nl) {
        this.A00.A01(this.A0A, c1nl.A00.getParcelable("CancelPaymentRequestParams"));
        return OperationResult.A00;
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A02(C4G0 c4g0, C1NL c1nl) {
        this.A00.A01(this.A0H, c1nl.A00.getParcelable("CancelPaymentTransactionParams"));
        return OperationResult.A00;
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A03(C4G0 c4g0, C1NL c1nl) {
        Parcelable parcelable = c1nl.A00.getParcelable("CreateGroupRequestParams");
        return AbstractC44815L6u.A0D(this.A0B, this.A00, parcelable);
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A04(C4G0 c4g0, C1NL c1nl) {
        return new OperationResult((String) this.A00.A00(this.A0C, null, c1nl.A00.getParcelable("CreatePaymentRequestParams")), null);
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A05(C4G0 c4g0, C1NL c1nl) {
        DeclinePaymentParams declinePaymentParams = (DeclinePaymentParams) c1nl.A00.getParcelable("declinePaymentParams");
        this.A00.A01(this.A0I, declinePaymentParams);
        if (!C18P.A1Y(this.A0U)) {
            this.A01.A00(EnumC56819SXd.A04, Long.parseLong(declinePaymentParams.A00));
        }
        return OperationResult.A00;
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A06(C4G0 c4g0, C1NL c1nl) {
        this.A00.A01(this.A0D, c1nl.A00.getParcelable("DeclinePaymentRequestParams"));
        return OperationResult.A00;
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A07(C4G0 c4g0, C1NL c1nl) {
        this.A00.A01(this.A03, c1nl.A00.getParcelable("deletePaymentCardParams"));
        return OperationResult.A00;
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A08(C4G0 c4g0, C1NL c1nl) {
        return new OperationResult((String) this.A00.A00(this.A04, null, c1nl.A00.getParcelable("editPaymentCardParams")), null);
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A09(C4G0 c4g0, C1NL c1nl) {
        C5RA c5ra;
        InterfaceC93664a3 interfaceC93664a3;
        FetchMoreTransactionsParams fetchMoreTransactionsParams = (FetchMoreTransactionsParams) c1nl.A00.getParcelable("fetchMoreTransactionsParams");
        MJ0 mj0 = fetchMoreTransactionsParams.A01;
        int iOrdinal = mj0.ordinal();
        if (iOrdinal == 0) {
            c5ra = this.A00;
            interfaceC93664a3 = this.A0J;
        } else if (iOrdinal == 1) {
            c5ra = this.A00;
            interfaceC93664a3 = this.A0K;
        } else {
            if (iOrdinal != 2) {
                throw AnonymousClass002.A05(mj0, "Unknown queryType seen ", AnonymousClass001.A0k());
            }
            c5ra = this.A00;
            interfaceC93664a3 = this.A0L;
        }
        return AbstractC44815L6u.A0D(interfaceC93664a3, c5ra, fetchMoreTransactionsParams);
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A0A(C4G0 c4g0, C1NL c1nl) {
        return OperationResult.A05(this.A00.A00(this.A08, null, null));
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A0B(C4G0 c4g0, C1NL c1nl) {
        return OperationResult.A05(this.A00.A00(this.A05, null, null));
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A0C(C4G0 c4g0, C1NL c1nl) {
        return new OperationResult((String) this.A00.A00(this.A0S, null, null), null);
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A0D(C4G0 c4g0, C1NL c1nl) {
        return OperationResult.A05(this.A00.A00(this.A0G, null, null));
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A0E(C4G0 c4g0, C1NL c1nl) {
        Parcelable parcelable = c1nl.A00.getParcelable("fetchTransactionListParams");
        return AbstractC44815L6u.A0D(this.A0N, this.A00, parcelable);
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A0F(C4G0 c4g0, C1NL c1nl) {
        Parcelable parcelable = c1nl.A00.getParcelable("fetchTransactionPaymentCardParams");
        return AbstractC44815L6u.A0D(this.A0O, this.A00, parcelable);
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A0G(C4G0 c4g0, C1NL c1nl) {
        Parcelable parcelable = c1nl.A00.getParcelable("SendPaymentMessageParams");
        return AbstractC44815L6u.A0D(this.A0R, this.A00, parcelable);
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A0H(C4G0 c4g0, C1NL c1nl) {
        Parcelable parcelable = c1nl.A00.getParcelable("moneyPennyPlaceOrderParams");
        return AbstractC44815L6u.A0D(this.A09, this.A00, parcelable);
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A0I(C4G0 c4g0, C1NL c1nl) {
        this.A00.A01(this.A0P, c1nl.A00.getParcelable("mutatePaymentPlatformContextParams"));
        return OperationResult.A00;
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A0J(C4G0 c4g0, C1NL c1nl) {
        Parcelable parcelable = c1nl.A00.getParcelable("sendCampaignPaymentMessageParams");
        return AbstractC44815L6u.A0D(this.A0Q, this.A00, parcelable);
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A0K(C4G0 c4g0, C1NL c1nl) {
        this.A00.A01(this.A06, c1nl.A00.getParcelable("setPrimaryCardParams"));
        N1Z n1z = this.A01;
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.setAction("com.facebook.messaging.payment.ACTION_PRESET_CARD_ADDED");
        n1z.A00.Cur(intentA03);
        return OperationResult.A00;
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A0L(C4G0 c4g0, C1NL c1nl) {
        Parcelable parcelable = c1nl.A00.getParcelable("verifyPaymentParams");
        return AbstractC44815L6u.A0D(this.A0T, this.A00, parcelable);
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A0M(C4G0 c4g0, C1NL c1nl) {
        Parcelable parcelable = c1nl.A00.getParcelable("FetchPaymentRequestParams");
        return AbstractC44815L6u.A0D(this.A0E, this.A00, parcelable);
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A0N(C4G0 c4g0, C1NL c1nl) {
        Parcelable parcelable = c1nl.A00.getParcelable("FetchPaymentRequestsParams");
        return AbstractC44815L6u.A0D(this.A0F, this.A00, parcelable);
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A0O(C4G0 c4g0, C1NL c1nl) {
        Parcelable parcelable = c1nl.A00.getParcelable("fetchPaymentTransactionParams");
        return AbstractC44815L6u.A0D(this.A0M, this.A00, parcelable);
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A0P(C4G0 c4g0, C1NL c1nl) {
        Parcelable parcelable = c1nl.A00.getParcelable("P2PSendEligibilityParams");
        return AbstractC44815L6u.A0D(this.A07, this.A00, parcelable);
    }
}
