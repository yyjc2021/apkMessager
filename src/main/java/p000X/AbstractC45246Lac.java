package p000X;

import com.facebook.payments.p2p.model.PaymentTransaction;
import com.facebook.payments.p2p.service.model.transactions.FetchMoreTransactionsResult;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Lac, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC45246Lac extends LAI {
    public static final String __redex_internal_original_name = "FetchMoreTransactionsMethod";
    public MXQ A00;

    public FetchMoreTransactionsResult A0B(ImmutableList immutableList, boolean z) {
        ImmutableList immutableListBuild;
        boolean z2;
        if (immutableList == null) {
            immutableListBuild = ImmutableList.m410of();
            z2 = true;
        } else {
            MXQ mxq = this.A00;
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                PaymentTransaction paymentTransactionA00 = mxq.A00(ECF.A0S(it));
                if (paymentTransactionA00 != null) {
                    builderA0x.add((Object) paymentTransactionA00);
                }
            }
            immutableListBuild = builderA0x.build();
            z2 = !z;
        }
        FetchMoreTransactionsResult fetchMoreTransactionsResult = new FetchMoreTransactionsResult();
        fetchMoreTransactionsResult.A00 = immutableListBuild;
        fetchMoreTransactionsResult.A01 = z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return fetchMoreTransactionsResult;
    }
}
