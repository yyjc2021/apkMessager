package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.payments.p2p.messenger.core.prefs.transactions.MessengerPayHistoryLoaderResult;
import com.facebook.payments.p2p.service.model.request.FetchPaymentRequestsResult;
import com.facebook.payments.p2p.service.model.transactions.FetchMoreTransactionsResult;
import com.facebook.payments.p2p.service.model.transactions.FetchTransactionListResult;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import redex.C$StoreFenceHelper;

/* renamed from: X.LaC */
/* loaded from: classes9.dex */
public final class C45228LaC extends AbstractC30612EWe {

    /* renamed from: $t */
    public final int f2755$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C45228LaC(FbUserSession fbUserSession, MXP mxp, C49206Njk c49206Njk, int i, long j) {
        this.f2755$t = i;
        this.A01 = c49206Njk;
        this.A03 = mxp;
        this.A00 = j;
        this.A02 = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0039 A[PHI: r0 r2 r4 r5 r6 r7
      0x0039: PHI (r0v13 com.facebook.payments.p2p.messenger.core.prefs.transactions.MessengerPayHistoryLoaderResult) = 
      (r0v2 com.facebook.payments.p2p.messenger.core.prefs.transactions.MessengerPayHistoryLoaderResult)
      (r0v6 com.facebook.payments.p2p.messenger.core.prefs.transactions.MessengerPayHistoryLoaderResult)
      (r0v18 com.facebook.payments.p2p.messenger.core.prefs.transactions.MessengerPayHistoryLoaderResult)
     binds: [B:51:0x00b1, B:45:0x0080, B:37:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x0039: PHI (r2v6 boolean) = (r2v0 boolean), (r2v2 boolean), (r2v9 boolean) binds: [B:51:0x00b1, B:45:0x0080, B:37:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x0039: PHI (r4v6 X.MXP) = (r4v1 X.MXP), (r4v3 X.MXP), (r4v8 X.MXP) binds: [B:51:0x00b1, B:45:0x0080, B:37:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x0039: PHI (r5v6 X.Njk) = (r5v1 X.Njk), (r5v3 X.Njk), (r5v8 X.Njk) binds: [B:51:0x00b1, B:45:0x0080, B:37:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x0039: PHI (r6v4 com.google.common.collect.ImmutableList) = 
      (r6v0 com.google.common.collect.ImmutableList)
      (r6v1 com.google.common.collect.ImmutableList)
      (r6v5 com.google.common.collect.ImmutableList)
     binds: [B:51:0x00b1, B:45:0x0080, B:37:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x0039: PHI (r7v4 com.google.common.collect.ImmutableList) = 
      (r7v0 com.google.common.collect.ImmutableList)
      (r7v1 com.google.common.collect.ImmutableList)
      (r7v5 com.google.common.collect.ImmutableList)
     binds: [B:51:0x00b1, B:45:0x0080, B:37:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b3 A[PHI: r0 r2 r4 r5 r6 r7
      0x00b3: PHI (r0v10 com.facebook.payments.p2p.messenger.core.prefs.transactions.MessengerPayHistoryLoaderResult) = 
      (r0v2 com.facebook.payments.p2p.messenger.core.prefs.transactions.MessengerPayHistoryLoaderResult)
      (r0v6 com.facebook.payments.p2p.messenger.core.prefs.transactions.MessengerPayHistoryLoaderResult)
      (r0v18 com.facebook.payments.p2p.messenger.core.prefs.transactions.MessengerPayHistoryLoaderResult)
     binds: [B:51:0x00b1, B:45:0x0080, B:37:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x00b3: PHI (r2v4 boolean) = (r2v0 boolean), (r2v2 boolean), (r2v9 boolean) binds: [B:51:0x00b1, B:45:0x0080, B:37:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x00b3: PHI (r4v4 X.MXP) = (r4v1 X.MXP), (r4v3 X.MXP), (r4v8 X.MXP) binds: [B:51:0x00b1, B:45:0x0080, B:37:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x00b3: PHI (r5v4 X.Njk) = (r5v1 X.Njk), (r5v3 X.Njk), (r5v8 X.Njk) binds: [B:51:0x00b1, B:45:0x0080, B:37:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x00b3: PHI (r6v2 com.google.common.collect.ImmutableList) = 
      (r6v0 com.google.common.collect.ImmutableList)
      (r6v1 com.google.common.collect.ImmutableList)
      (r6v5 com.google.common.collect.ImmutableList)
     binds: [B:51:0x00b1, B:45:0x0080, B:37:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x00b3: PHI (r7v2 com.google.common.collect.ImmutableList) = 
      (r7v0 com.google.common.collect.ImmutableList)
      (r7v1 com.google.common.collect.ImmutableList)
      (r7v5 com.google.common.collect.ImmutableList)
     binds: [B:51:0x00b1, B:45:0x0080, B:37:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.C45I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        C49206Njk c49206Njk;
        ImmutableList immutableListA02;
        MXP mxp;
        ImmutableList immutableListCopyOf;
        boolean z;
        MessengerPayHistoryLoaderResult messengerPayHistoryLoaderResult;
        switch (this.f2755$t) {
            case 0:
                FetchTransactionListResult fetchTransactionListResult = (FetchTransactionListResult) obj;
                c49206Njk = (C49206Njk) this.A01;
                immutableListCopyOf = null;
                c49206Njk.A00 = null;
                mxp = (MXP) this.A03;
                MJ0 mj0 = mxp.A01;
                if (mj0 != null) {
                    AbstractC44815L6u.A17(C45065LNi.A00(c49206Njk.A05), C45075LNs.A04(mj0, "p2p_history_get_success"), this.A00);
                }
                immutableListA02 = fetchTransactionListResult.A00;
                z = fetchTransactionListResult.A01;
                messengerPayHistoryLoaderResult = new MessengerPayHistoryLoaderResult();
                boolean z2 = immutableListA02 != null;
                Preconditions.checkArgument(z2);
                messengerPayHistoryLoaderResult.A01 = immutableListA02;
                messengerPayHistoryLoaderResult.A00 = immutableListCopyOf;
                messengerPayHistoryLoaderResult.A02 = z;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c49206Njk.A03 = messengerPayHistoryLoaderResult;
                c49206Njk.A02.CHR(mxp, messengerPayHistoryLoaderResult);
                c49206Njk.A02.CCl(mxp, c49206Njk.A03);
                break;
            case 1:
                FetchPaymentRequestsResult fetchPaymentRequestsResult = (FetchPaymentRequestsResult) obj;
                c49206Njk = (C49206Njk) this.A01;
                immutableListA02 = null;
                c49206Njk.A00 = null;
                mxp = (MXP) this.A03;
                MFS mfs = mxp.A02;
                if (mfs != null) {
                    AbstractC44815L6u.A17(C45065LNi.A00(c49206Njk.A05), C45075LNs.A04(mfs, "p2p_history_get_success"), this.A00);
                }
                immutableListCopyOf = ImmutableList.copyOf((Collection) fetchPaymentRequestsResult.A00);
                z = true;
                messengerPayHistoryLoaderResult = new MessengerPayHistoryLoaderResult();
                if (immutableListCopyOf != null) {
                }
                Preconditions.checkArgument(z2);
                messengerPayHistoryLoaderResult.A01 = immutableListA02;
                messengerPayHistoryLoaderResult.A00 = immutableListCopyOf;
                messengerPayHistoryLoaderResult.A02 = z;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c49206Njk.A03 = messengerPayHistoryLoaderResult;
                c49206Njk.A02.CHR(mxp, messengerPayHistoryLoaderResult);
                c49206Njk.A02.CCl(mxp, c49206Njk.A03);
                break;
            default:
                FetchMoreTransactionsResult fetchMoreTransactionsResult = (FetchMoreTransactionsResult) obj;
                c49206Njk = (C49206Njk) this.A01;
                immutableListCopyOf = null;
                c49206Njk.A01 = null;
                mxp = (MXP) this.A03;
                C49206Njk.A00(mxp, c49206Njk, "p2p_history_get_more_success", this.A00);
                MessengerPayHistoryLoaderResult messengerPayHistoryLoaderResult2 = c49206Njk.A03;
                if (messengerPayHistoryLoaderResult2 != null) {
                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                    ImmutableList immutableList = messengerPayHistoryLoaderResult2.A01;
                    if (immutableList == null) {
                        immutableList = messengerPayHistoryLoaderResult2.A00;
                    }
                    builderA0x.addAll(immutableList);
                    immutableListA02 = C1C4.A02(builderA0x, fetchMoreTransactionsResult.A00);
                    z = fetchMoreTransactionsResult.A01;
                    messengerPayHistoryLoaderResult = new MessengerPayHistoryLoaderResult();
                    if (immutableListA02 == null) {
                    }
                    Preconditions.checkArgument(z2);
                    messengerPayHistoryLoaderResult.A01 = immutableListA02;
                    messengerPayHistoryLoaderResult.A00 = immutableListCopyOf;
                    messengerPayHistoryLoaderResult.A02 = z;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c49206Njk.A03 = messengerPayHistoryLoaderResult;
                    c49206Njk.A02.CHR(mxp, messengerPayHistoryLoaderResult);
                    c49206Njk.A02.CCl(mxp, c49206Njk.A03);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003c  */
    @Override // p000X.AbstractC30612EWe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A05(ServiceException serviceException) {
        MXP mxp;
        Object obj;
        int i = this.f2755$t;
        C49206Njk c49206Njk = (C49206Njk) this.A01;
        switch (i) {
            case 0:
                c49206Njk.A00 = null;
                mxp = (MXP) this.A03;
                obj = mxp.A01;
                if (obj != null) {
                    AbstractC44815L6u.A17(C45065LNi.A00(c49206Njk.A05), C45075LNs.A04(obj, "p2p_history_get_fail"), this.A00);
                    break;
                }
                break;
            case 1:
                c49206Njk.A00 = null;
                mxp = (MXP) this.A03;
                obj = mxp.A02;
                if (obj != null) {
                }
                break;
            default:
                c49206Njk.A01 = null;
                mxp = (MXP) this.A03;
                C49206Njk.A00(mxp, c49206Njk, "p2p_history_get_more_fail", this.A00);
                break;
        }
        C4G2 c4g2 = c49206Njk.A02;
        C46912MWa c46912MWa = new C46912MWa();
        c46912MWa.A00 = serviceException;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c4g2.CCM(mxp, c46912MWa);
    }
}
