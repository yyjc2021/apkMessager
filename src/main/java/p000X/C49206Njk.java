package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.payments.p2p.messenger.core.prefs.transactions.MessengerPayHistoryLoaderResult;
import com.facebook.payments.p2p.model.PaymentTransaction;
import com.facebook.payments.p2p.service.model.transactions.FetchMoreTransactionsParams;
import com.facebook.payments.p2p.service.model.transactions.FetchTransactionListParams;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.Executor;

/* renamed from: X.Njk, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49206Njk implements C4EX {
    public C475727j A00;
    public C475727j A01;
    public C4G2 A02;
    public MessengerPayHistoryLoaderResult A03;
    public boolean A04 = false;
    public final C35291fi A05;
    public final InterfaceC17960lN A06;
    public final NjN A07;
    public final Executor A08;

    public C49206Njk() {
        NjN njNA0b = AbstractC44814L6t.A0b();
        C35291fi c35291fiA0C = AbstractC44814L6t.A0C();
        InterfaceC17960lN interfaceC17960lNA09 = ECH.A09();
        Executor executorA17 = ECH.A17();
        this.A07 = njNA0b;
        this.A05 = c35291fiA0C;
        this.A06 = interfaceC17960lNA09;
        this.A08 = executorA17;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A00(MXP mxp, C49206Njk c49206Njk, String str, long j) {
        MessengerPayHistoryLoaderResult messengerPayHistoryLoaderResult = c49206Njk.A03;
        if (messengerPayHistoryLoaderResult != null) {
            ImmutableList immutableList = messengerPayHistoryLoaderResult.A01;
            if (immutableList == null) {
                immutableList = messengerPayHistoryLoaderResult.A00;
            }
            int size = immutableList.size();
            MessengerPayHistoryLoaderResult messengerPayHistoryLoaderResult2 = c49206Njk.A03;
            ImmutableList immutableList2 = messengerPayHistoryLoaderResult2.A01;
            if (immutableList2 == null) {
                immutableList2 = messengerPayHistoryLoaderResult2.A00;
            }
            PaymentTransaction paymentTransaction = (PaymentTransaction) immutableList2.get(size - 1);
            MJ0 mj0 = mxp.A01;
            if (mj0 != null) {
                C45065LNi c45065LNiA00 = C45065LNi.A00(c49206Njk.A05);
                C45075LNs c45075LNsA04 = C45075LNs.A04(mj0, str);
                c45075LNsA04.A0E(TraceFieldType.RequestID, String.valueOf(j));
                c45075LNsA04.A0E("last_transaction_id", paymentTransaction.A0B);
                c45065LNiA00.A03(c45075LNsA04);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A01(MXP mxp) {
        C2AH c2ahA06;
        long jNow;
        C45228LaC c45228LaC;
        FbUserSession fbUserSessionA06 = C1BN.A06(C18Q.A09());
        MFQ mfq = mxp.A00;
        int iOrdinal = mfq.ordinal();
        int i = 1;
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                throw AnonymousClass001.A0L(StringFormatUtil.formatStrLocaleSafe("Invalid LoadType found %s", mfq));
            }
            MessengerPayHistoryLoaderResult messengerPayHistoryLoaderResult = this.A03;
            if (messengerPayHistoryLoaderResult == null || messengerPayHistoryLoaderResult.A02) {
                return;
            }
            MJ0 mj0 = mxp.A01;
            Preconditions.checkArgument(AnonymousClass001.A1S(mj0));
            if (this.A00 != null || this.A01 != null) {
                return;
            }
            MessengerPayHistoryLoaderResult messengerPayHistoryLoaderResult2 = this.A03;
            ImmutableList immutableList = messengerPayHistoryLoaderResult2.A01;
            if (immutableList == null) {
                immutableList = messengerPayHistoryLoaderResult2.A00;
            }
            int size = immutableList.size();
            MessengerPayHistoryLoaderResult messengerPayHistoryLoaderResult3 = this.A03;
            ImmutableList immutableList2 = messengerPayHistoryLoaderResult3.A01;
            if (immutableList2 == null) {
                immutableList2 = messengerPayHistoryLoaderResult3.A00;
            }
            PaymentTransaction paymentTransaction = (PaymentTransaction) immutableList2.get(size - 1);
            NjN njN = this.A07;
            long j = Long.parseLong(paymentTransaction.A0A);
            FetchMoreTransactionsParams fetchMoreTransactionsParams = new FetchMoreTransactionsParams();
            Preconditions.checkNotNull(mj0);
            Preconditions.checkArgument(j > 0);
            fetchMoreTransactionsParams.A01 = mj0;
            fetchMoreTransactionsParams.A00 = j;
            Bundle bundleA07 = ECG.A07();
            bundleA07.putParcelable("fetchMoreTransactionsParams", fetchMoreTransactionsParams);
            c2ahA06 = L7T.A00(NjN.A01(bundleA07, fbUserSessionA06, njN, C18M.A00(1309)), njN, 38);
            this.A02.CD3(c2ahA06, mxp);
            long jNow2 = this.A06.now();
            A00(mxp, this, "p2p_history_get_more_request", jNow2);
            c45228LaC = new C45228LaC(fbUserSessionA06, mxp, this, 2, jNow2);
            this.A01 = new C475727j(c45228LaC, c2ahA06);
        } else {
            if (this.A03 != null) {
                this.A04 = true;
                return;
            }
            C475727j c475727j = this.A01;
            if (c475727j != null) {
                c475727j.A00(false);
                this.A01 = null;
            }
            if (this.A00 != null) {
                return;
            }
            MJ0 mj02 = mxp.A01;
            if (mj02 != null) {
                NjN njN2 = this.A07;
                FetchTransactionListParams fetchTransactionListParams = new FetchTransactionListParams();
                fetchTransactionListParams.A01 = mj02;
                fetchTransactionListParams.A00 = 50;
                Bundle bundleA072 = ECG.A07();
                bundleA072.putParcelable("fetchTransactionListParams", fetchTransactionListParams);
                c2ahA06 = L7T.A00(NjN.A01(bundleA072, fbUserSessionA06, njN2, C18M.A00(426)), njN2, 37);
                this.A02.CD3(c2ahA06, mxp);
                jNow = this.A06.now();
                AbstractC44815L6u.A17(C45065LNi.A00(this.A05), C45075LNs.A04(mj02, "p2p_history_get_request"), jNow);
                i = 0;
            } else {
                MFS mfs = mxp.A02;
                if (mfs == null) {
                    return;
                }
                c2ahA06 = this.A07.A06(fbUserSessionA06, mfs);
                this.A02.CD3(c2ahA06, mxp);
                jNow = this.A06.now();
                AbstractC44815L6u.A17(C45065LNi.A00(this.A05), C45075LNs.A04(mfs, "p2p_history_get_request"), jNow);
            }
            c45228LaC = new C45228LaC(fbUserSessionA06, mxp, this, i, jNow);
            this.A00 = new C475727j(c45228LaC, c2ahA06);
        }
        C1E6.A0E(c45228LaC, c2ahA06, this.A08);
    }

    @Override // p000X.C4EX
    public void AEA() {
        C475727j c475727j = this.A00;
        if (c475727j != null) {
            c475727j.A00(false);
            this.A00 = null;
        }
        C475727j c475727j2 = this.A01;
        if (c475727j2 != null) {
            c475727j2.A00(false);
            this.A01 = null;
        }
        this.A03 = null;
    }

    @Override // p000X.C4EX
    public void Cwp(C4G2 c4g2) {
        this.A02 = c4g2;
    }

    @Override // p000X.C4EX
    public /* bridge */ /* synthetic */ void DCN(Object obj) {
        throw C0RU.createAndThrow();
    }
}
