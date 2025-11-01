package p000X;

import android.content.Intent;
import com.facebook.common.util.TriState;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.payments.p2p.model.PaymentTransaction;
import com.facebook.payments.p2p.protocol.theme.Themeable;
import com.facebook.payments.p2p.service.model.eligibility.FetchP2PSendEligibilityParams;
import com.facebook.payments.p2p.service.model.eligibility.FetchP2PSendEligibilityResult;
import com.facebook.payments.p2p.service.model.request.FetchPaymentRequestsParams;
import com.facebook.payments.p2p.service.model.request.FetchPaymentRequestsResult;
import com.facebook.payments.p2p.service.model.transactions.FetchPaymentTransactionParams;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import redex.C$StoreFenceHelper;

/* renamed from: X.Lxv */
/* loaded from: classes9.dex */
public final class C46364Lxv extends AbstractC71343Pu {
    public final N1Z A00;
    public final InterfaceC12750aj A01;

    public C46364Lxv() {
        super.A00 = "PaymentCacheServiceHandler";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = new C44818L6z(this, 27);
        this.A00 = AbstractC44814L6t.A0c();
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A0D(C4G0 c4g0, C1NL c1nl) {
        Themeable themeable;
        Themeable themeable2;
        Object objA04 = C1C7.A04(c1nl.A01, 132084);
        C47808Mob c47808Mob = (C47808Mob) objA04;
        synchronized (objA04) {
            themeable = c47808Mob.A00;
        }
        if (themeable != null) {
            synchronized (objA04) {
                themeable2 = c47808Mob.A00;
            }
            return OperationResult.A05(themeable2);
        }
        OperationResult operationResultBQf = c4g0.BQf(c1nl);
        Themeable themeable3 = (Themeable) operationResultBQf.A09();
        synchronized (objA04) {
            c47808Mob.A00 = themeable3;
        }
        return operationResultBQf;
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A0M(C4G0 c4g0, C1NL c1nl) {
        OperationResult operationResultBQf = c4g0.BQf(c1nl);
        InterfaceC50614ObU interfaceC50614ObU = (InterfaceC50614ObU) operationResultBQf.A09();
        ((NG1) C1C7.A04(c1nl.A01, 101201)).A01(interfaceC50614ObU);
        this.A00.A01(AbstractC36435HSq.A1J(interfaceC50614ObU));
        return operationResultBQf;
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A0N(C4G0 c4g0, C1NL c1nl) {
        ImmutableList immutableList;
        ImmutableList immutableList2;
        FetchPaymentRequestsParams fetchPaymentRequestsParams = (FetchPaymentRequestsParams) c1nl.A00.getParcelable("FetchPaymentRequestsParams");
        Object objA04 = C1C7.A04(c1nl.A01, 101201);
        NG1 ng1 = (NG1) objA04;
        InterfaceC12750aj interfaceC12750aj = this.A01;
        if (C18P.A1Y(interfaceC12750aj) && fetchPaymentRequestsParams.A00 == MFS.INCOMING) {
            synchronized (objA04) {
                immutableList = ng1.A00;
            }
            if (immutableList != null) {
                synchronized (objA04) {
                    immutableList2 = ng1.A00;
                }
                ArrayList arrayListA0v = AnonymousClass001.A0v(immutableList2);
                FetchPaymentRequestsResult fetchPaymentRequestsResult = new FetchPaymentRequestsResult();
                fetchPaymentRequestsResult.A00 = arrayListA0v;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return OperationResult.A05(fetchPaymentRequestsResult);
            }
        }
        OperationResult operationResultBQf = c4g0.BQf(c1nl);
        if (!C18P.A1Y(interfaceC12750aj) || fetchPaymentRequestsParams.A00 != MFS.INCOMING) {
            return operationResultBQf;
        }
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) ((FetchPaymentRequestsResult) operationResultBQf.A09()).A00);
        ng1.A02(immutableListCopyOf);
        if (immutableListCopyOf.isEmpty()) {
            return operationResultBQf;
        }
        N1Z n1z = this.A00;
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.setAction("com.facebook.messaging.payment.ACTION_PAYMENT_REQUEST_CACHE_UPDATED");
        C1BN.A0B();
        n1z.A00.Cur(intentA03);
        return operationResultBQf;
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A0O(C4G0 c4g0, C1NL c1nl) {
        PaymentTransaction paymentTransaction;
        C48316MzA c48316MzA = (C48316MzA) C1C7.A04(c1nl.A01, 132082);
        if (C18P.A1Y(this.A01)) {
            FetchPaymentTransactionParams fetchPaymentTransactionParams = (FetchPaymentTransactionParams) c1nl.A00.getParcelable("fetchPaymentTransactionParams");
            String str = fetchPaymentTransactionParams.A01;
            synchronized (c48316MzA) {
                paymentTransaction = (PaymentTransaction) c48316MzA.A01.get(str);
            }
            if (paymentTransaction != null && (fetchPaymentTransactionParams.A00 == EnumC28211Dd.A05 || paymentTransaction.A07.isTerminalStatus)) {
                return OperationResult.A05(paymentTransaction);
            }
        }
        OperationResult operationResultBQf = c4g0.BQf(c1nl);
        PaymentTransaction paymentTransaction2 = (PaymentTransaction) operationResultBQf.A09();
        c48316MzA.A00(paymentTransaction2);
        this.A00.A00(paymentTransaction2.A07, Long.parseLong(paymentTransaction2.A0B));
        return operationResultBQf;
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A0P(C4G0 c4g0, C1NL c1nl) {
        TriState triStateValueOf;
        FetchP2PSendEligibilityParams fetchP2PSendEligibilityParams = (FetchP2PSendEligibilityParams) c1nl.A00.getParcelable("P2PSendEligibilityParams");
        Object objA04 = C1C7.A04(c1nl.A01, 132083);
        C47807Moa c47807Moa = (C47807Moa) objA04;
        if (fetchP2PSendEligibilityParams.A00 == EnumC28211Dd.A04) {
            String str = fetchP2PSendEligibilityParams.A01;
            synchronized (objA04) {
                triStateValueOf = TriState.valueOf((Boolean) c47807Moa.A00.get(str));
            }
            if (triStateValueOf.isSet()) {
                boolean zAsBoolean = triStateValueOf.asBoolean();
                FetchP2PSendEligibilityResult fetchP2PSendEligibilityResult = new FetchP2PSendEligibilityResult();
                fetchP2PSendEligibilityResult.mCanSend = zAsBoolean;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return OperationResult.A05(fetchP2PSendEligibilityResult);
            }
        }
        OperationResult operationResultBQf = c4g0.BQf(c1nl);
        FetchP2PSendEligibilityResult fetchP2PSendEligibilityResult2 = (FetchP2PSendEligibilityResult) operationResultBQf.A09();
        String str2 = fetchP2PSendEligibilityParams.A01;
        boolean z = fetchP2PSendEligibilityResult2.mCanSend;
        synchronized (objA04) {
            C18N.A1O(str2, z, c47807Moa.A00);
        }
        return operationResultBQf;
    }
}
