package p000X;

import android.content.Intent;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.payments.checkout.errors.dialog.PaymentsErrorActionDialog;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.paymentmethods.model.PayPalBillingAgreement;
import com.facebook.payments.shipping.model.ShippingAddressFormInput;
import com.facebook.user.model.User;
import java.util.AbstractCollection;
import java.util.List;
import java.util.concurrent.CancellationException;

/* renamed from: X.LWl, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45191LWl extends C45I {

    /* renamed from: $t */
    public final int f2742$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public C45191LWl(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f2742$t = i;
        this.A00 = obj2;
        this.A04 = obj5;
        this.A03 = obj3;
        this.A02 = obj;
        this.A01 = obj4;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    @Override // p000X.C45I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A02(Object obj) throws Resources.NotFoundException {
        C58565TSt c58565TSt;
        Object objA0l;
        C48260MyC c48260MyC;
        String string;
        AbstractC48678NGv abstractC48678NGv;
        PaymentsErrorActionDialog paymentsErrorActionDialogA01;
        switch (this.f2742$t) {
            case 0:
                GraphQLResult graphQLResult = (GraphQLResult) obj;
                TeX teX = (TeX) this.A00;
                Object obj2 = teX.A0M;
                synchronized (obj2) {
                    if (teX.A06.A00()) {
                        A04(new CancellationException());
                        return;
                    }
                    long j = ((AbstractC1519679d) graphQLResult).A00;
                    try {
                        TLC tlcAT5 = teX.A07.AT5(graphQLResult);
                        try {
                            C57180Si2 c57180Si2 = (C57180Si2) this.A03;
                            TN2 tn2 = c57180Si2.A01;
                            synchronized (obj2) {
                                c58565TSt = teX.A0A;
                            }
                            if (c58565TSt != null) {
                                c58565TSt.A04((FbUserSession) this.A02, tn2, tlcAT5, c57180Si2.A02, ((AbstractC1519679d) graphQLResult).A01 == EnumC94414bQ.A06 ? 0 : 1, j, AnonymousClass001.A1O(tn2.A00));
                            }
                        } catch (STW e) {
                            A03(e);
                        }
                        C4LW c4lw = (C4LW) this.A01;
                        if (c4lw != null) {
                            TeX.A04(teX, new OB1(teX, c4lw));
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        C50276OJu c50276OJu = new C50276OJu(String.format("Exception extracting GraphQL result in localCacheScope %s: %s. Does the server response match what is expected in this product's ConnectionConfiguration.extractResult()?", teX.A0N, th.getLocalizedMessage()), th);
                        teX.A03.DBT(AbstractC56223RyW.A00(58), c50276OJu);
                        onFailure(c50276OJu);
                        return;
                    }
                }
            case 1:
                List list = (List) obj;
                if (list.size() != ((AbstractCollection) this.A02).size()) {
                    C18960nH.A0F("payment_info_loader_tag", "fetchPaymentStrings result ignored or invalid.");
                    return;
                }
                C48175MvK c48175MvK = (C48175MvK) this.A00;
                Object objA0p = C18N.A0p(list);
                C18070lZ c18070lZ = c48175MvK.A03;
                c18070lZ.A01 = true;
                c18070lZ.A00 = objA0p;
                ThreadKey threadKey = (ThreadKey) this.A03;
                if (!ThreadKey.A0q(threadKey) || ((GE9) C1C7.A04((AnonymousClass473) this.A01, 81932)).A05(threadKey)) {
                    if (list.size() > 1) {
                        objA0l = list.get(1);
                    }
                    c48260MyC = c48175MvK.A00;
                    if (c48260MyC == null) {
                        String str = (String) (!c18070lZ.A01 ? null : c18070lZ.A00);
                        C18070lZ c18070lZ2 = c48175MvK.A04;
                        c48260MyC.A00(str, (String) (!c18070lZ2.A01 ? null : c18070lZ2.A00));
                        return;
                    }
                    return;
                }
                User user = (User) this.A04;
                if (user == null || (string = user.A0a.firstName) == null) {
                    string = c48175MvK.A02.getResources().getString(2132026132);
                }
                objA0l = AbstractC93744aC.A0l(c48175MvK.A02.getResources(), string, 2132030143);
                C18070lZ c18070lZ3 = c48175MvK.A04;
                c18070lZ3.A01 = true;
                c18070lZ3.A00 = objA0l;
                c48260MyC = c48175MvK.A00;
                if (c48260MyC == null) {
                }
                break;
            case 2:
                C45882Llm c45882Llm = (C45882Llm) obj;
                if (c45882Llm != null && c45882Llm.A0w() != null && c45882Llm.A0w().A0w() == null) {
                    C48633NDj.A01((PaymentsFlowStep) this.A02, (PaymentsLoggingSessionData) this.A03, (C48633NDj) this.A00, (ShippingAddressFormInput) this.A04, C18N.A0J(c45882Llm.A0w(), C45689LiV.class, -483333504, -2487514).A0m(), false, false);
                    return;
                }
                AbstractC44811L6q.A10(c45882Llm.A0w().A0w(), C58462jc.class, 2019799088, -1973844842);
                if (c45882Llm.A0w() != null && c45882Llm.A0w().A0w() != null) {
                    AbstractC44811L6q.A10(c45882Llm.A0w().A0w(), C58462jc.class, 2019799088, -1973844842);
                    C48633NDj c48633NDj = (C48633NDj) this.A00;
                    abstractC48678NGv = c48633NDj.A05;
                    paymentsErrorActionDialogA01 = c48633NDj.A03.A01((C58462jc) AbstractC165607oQ.A0H(c45882Llm.A0w().A0w(), C58462jc.class, 2019799088, -1973844842), (PaymentsLoggingSessionData) this.A03, (PaymentItemType) this.A01);
                    break;
                } else {
                    ((C48633NDj) this.A00).A04.A05(PaymentsFlowStep.A08, (PaymentsLoggingSessionData) this.A03, ECF.A1I("Received Null result with no PaymentError Node"));
                    return;
                }
                break;
            default:
                C58462jc c58462jc = (C58462jc) obj;
                if (c58462jc == null) {
                    C49753Nxg c49753Nxg = (C49753Nxg) this.A00;
                    c49753Nxg.A03.A04(PaymentsFlowStep.A1e, (PaymentsLoggingSessionData) this.A04, "payflows_success");
                    Intent intentA03 = AbstractC76803hP.A03();
                    intentA03.putExtra("encoded_credential_id", ((PayPalBillingAgreement) this.A02).f3805id);
                    AbstractC48678NGv.A00(AbstractC44812L6r.A0F(intentA03), c49753Nxg.A05);
                    return;
                }
                ((AbstractC46369Lyd) this.A01).A0U();
                C49753Nxg c49753Nxg2 = (C49753Nxg) this.A00;
                NMB nmb = c49753Nxg2.A03;
                PaymentsLoggingSessionData paymentsLoggingSessionData = (PaymentsLoggingSessionData) this.A04;
                nmb.A04(PaymentsFlowStep.A1e, paymentsLoggingSessionData, "payflows_fail");
                abstractC48678NGv = c49753Nxg2.A05;
                paymentsErrorActionDialogA01 = c49753Nxg2.A02.A01(c58462jc, paymentsLoggingSessionData, (PaymentItemType) this.A03);
                break;
        }
        abstractC48678NGv.A06(paymentsErrorActionDialogA01);
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        PaymentsLoggingSessionData paymentsLoggingSessionData;
        PaymentItemType paymentItemType;
        AbstractC48678NGv abstractC48678NGv;
        N2J n2j;
        switch (this.f2742$t) {
            case 0:
                TeX.A04((TeX) this.A00, new RunnableC59651Tuh(this, th));
                return;
            case 1:
                C48175MvK c48175MvK = (C48175MvK) this.A00;
                C18070lZ c18070lZ = c48175MvK.A03;
                c18070lZ.A01 = true;
                c18070lZ.A00 = null;
                C18070lZ c18070lZ2 = c48175MvK.A04;
                c18070lZ2.A01 = true;
                c18070lZ2.A00 = null;
                C18960nH.A0H("payment_info_loader_tag", "Failed to load payment config.", th);
                C48260MyC c48260MyC = c48175MvK.A00;
                if (c48260MyC != null) {
                    c48260MyC.A00((String) (!c18070lZ.A01 ? null : c18070lZ.A00), (String) (!c18070lZ2.A01 ? null : c18070lZ2.A00));
                    return;
                }
                return;
            case 2:
                C48633NDj c48633NDj = (C48633NDj) this.A00;
                paymentsLoggingSessionData = (PaymentsLoggingSessionData) this.A03;
                c48633NDj.A00.getString(2132033093);
                paymentItemType = (PaymentItemType) this.A01;
                c48633NDj.A04.A05((PaymentsFlowStep) this.A02, paymentsLoggingSessionData, th);
                abstractC48678NGv = c48633NDj.A05;
                n2j = c48633NDj.A03;
                break;
            default:
                ((AbstractC46369Lyd) this.A01).A0U();
                C49753Nxg c49753Nxg = (C49753Nxg) this.A00;
                paymentsLoggingSessionData = (PaymentsLoggingSessionData) this.A04;
                paymentItemType = (PaymentItemType) this.A03;
                c49753Nxg.A03.A04(PaymentsFlowStep.A1e, paymentsLoggingSessionData, "payflows_fail");
                abstractC48678NGv = c49753Nxg.A05;
                n2j = c49753Nxg.A02;
                break;
        }
        abstractC48678NGv.A06(n2j.A02(paymentsLoggingSessionData, paymentItemType, th));
    }

    @Override // p000X.C45I
    public void A04(CancellationException cancellationException) {
        if (this.f2742$t == 0) {
            TeX.A04((TeX) this.A00, new RunnableC59651Tuh(this, cancellationException));
        }
    }
}
