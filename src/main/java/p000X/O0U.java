package p000X;

import com.facebook.common.util.TriState;
import com.facebook.payments.auth.pin.model.PaymentPin;
import com.facebook.payments.p2p.model.PaymentTransaction;
import com.facebook.payments.p2p.service.model.request.FetchPaymentRequestsParams;
import com.facebook.payments.p2p.service.model.request.FetchPaymentRequestsResult;
import com.facebook.payments.p2p.service.model.sync.FetchIrisSequenceIdResult;
import com.facebook.payments.p2p.service.model.transactions.FetchTransactionListParams;
import com.facebook.payments.p2p.service.model.transactions.FetchTransactionListResult;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class O0U implements InterfaceC36361HPm {
    public final /* synthetic */ FEf A00;

    public O0U(FEf fEf) {
        this.A00 = fEf;
    }

    @Override // p000X.InterfaceC36361HPm
    public C34038G1g ASe() throws NumberFormatException {
        try {
            C49191Niy c49191Niy = this.A00.A06;
            String str = ((FetchIrisSequenceIdResult) c49191Niy.A01.A00(c49191Niy.A0C, null, null)).mIrisSequenceId;
            C43O c43o = new C43O(c49191Niy.A01.A00);
            C49459Nof c49459Nof = c49191Niy.A03;
            TriState triState = TriState.UNSET;
            c43o.A02(new C43S(triState, c49459Nof, null, null, "fetchPaymentPin"));
            C45251Lai c45251Lai = c49191Niy.A0E;
            MJ0 mj0 = FetchTransactionListParams.A02;
            FetchTransactionListParams fetchTransactionListParams = new FetchTransactionListParams();
            Preconditions.checkNotNull(mj0);
            fetchTransactionListParams.A01 = mj0;
            fetchTransactionListParams.A00 = 50;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c43o.A02(new C43S(triState, c45251Lai, fetchTransactionListParams, null, "fetchTransactionListMethod"));
            C45249Laf c45249Laf = c49191Niy.A0B;
            MFS mfs = MFS.INCOMING;
            FetchPaymentRequestsParams fetchPaymentRequestsParams = new FetchPaymentRequestsParams();
            fetchPaymentRequestsParams.A00 = mfs;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c43o.A02(new C43S(triState, c45249Laf, fetchPaymentRequestsParams, null, "fetchPaymentRequestsMethod"));
            c43o.A01(AbstractC93744aC.A0C(c49191Niy), "fetchAllforSync");
            Map map = c43o.A06;
            c49191Niy.A02.A00(c49191Niy.A00, (PaymentPin) map.get("fetchPaymentPin"));
            C4GG it = ((FetchTransactionListResult) map.get("fetchTransactionListMethod")).A00.iterator();
            while (it.hasNext()) {
                c49191Niy.A08.A01((PaymentTransaction) it.next());
            }
            FetchPaymentRequestsResult fetchPaymentRequestsResult = (FetchPaymentRequestsResult) map.get("fetchPaymentRequestsMethod");
            c49191Niy.A07.A02(ImmutableList.copyOf((Collection) fetchPaymentRequestsResult.A00));
            c49191Niy.A04.A02(ImmutableList.copyOf((Collection) fetchPaymentRequestsResult.A00));
            c49191Niy.A00();
            long j = -1;
            if (str != null) {
                try {
                    j = Long.parseLong(str);
                } catch (NumberFormatException unused) {
                }
                if (j >= 0) {
                    return new C34038G1g(false, Long.valueOf(j));
                }
            }
        } catch (C79183m8 unused2) {
        }
        return new C34038G1g(true, null);
    }

    @Override // p000X.InterfaceC36361HPm
    public void C4N(long j) {
        C18960nH.A03(FEf.class, AbstractC10760Rg.A0u("Failed to do initial payment fetch, backing off by ", " ms. viewerContextUserId=", this.A00.A0A, j));
    }
}
