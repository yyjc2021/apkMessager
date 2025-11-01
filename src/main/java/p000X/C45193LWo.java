package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p2p.service.model.cards.AddPaymentCardResult;
import com.facebook.payments.paymentmethods.cardform.CardFormAnalyticsParams;
import com.facebook.payments.paymentmethods.cardform.CardFormCommonParams;
import com.facebook.payments.paymentmethods.cardform.CardFormParams;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.LWo */
/* loaded from: classes9.dex */
public final class C45193LWo extends C45I {

    /* renamed from: $t */
    public final int f2745$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C45193LWo(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f2745$t = i;
        this.A00 = obj4;
        this.A03 = obj3;
        this.A01 = obj2;
        this.A02 = obj;
    }

    public static void A00(C45193LWo c45193LWo, HT4 ht4) {
        Preconditions.checkNotNull(ht4);
        String strA0t = ht4.A0t(-1485040125);
        Preconditions.checkNotNull(strA0t);
        NwB nwB = (NwB) c45193LWo.A00;
        NwB.A00((FbUserSession) c45193LWo.A03, ((CardFormParams) c45193LWo.A02).AeC().cardFormAnalyticsParams, nwB, strA0t, ((C48200Mvp) c45193LWo.A01).A0A);
    }

    public static void A01(C45193LWo c45193LWo, C58462jc c58462jc) {
        NwB nwB = (NwB) c45193LWo.A00;
        AbstractC48678NGv abstractC48678NGv = nwB.A0C;
        N2J n2j = nwB.A07;
        CardFormCommonParams cardFormCommonParamsAeC = ((CardFormParams) c45193LWo.A02).AeC();
        abstractC48678NGv.A06(n2j.A01(c58462jc, cardFormCommonParamsAeC.cardFormAnalyticsParams.paymentsLoggingSessionData, cardFormCommonParamsAeC.paymentItemType));
        Bundle bundle = new Bundle();
        bundle.putSerializable("extra_failure", new Throwable(c58462jc.A0t(-481040315)));
        nwB.A0C.A05(new C47959MrA(bundle, C0RG.A0u));
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x022e A[PHI: r3
      0x022e: PHI (r3v11 java.lang.String) = (r3v9 java.lang.String), (r3v12 java.lang.String) binds: [B:210:0x024f, B:204:0x022c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.C45I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        HT4 ht4A0J;
        NM9 nm9;
        String string;
        String str;
        Throwable thA0T;
        C58462jc c58462jcA0K;
        HT4 ht4A0J2;
        C58462jc c58462jcA0K2;
        C58462jc c58462jcA0K3;
        Class<C58462jc> cls;
        C58462jc c58462jcA0K4;
        switch (this.f2745$t) {
            case 0:
                HT4 ht4 = (HT4) obj;
                if (ht4 != null && (ht4A0J = C18N.A0J(ht4, C58462jc.class, 860819769, -1590027005)) != null) {
                    if (!AbstractC22353AkE.A1X(ht4A0J)) {
                        HT4 ht4A0J3 = C18N.A0J(ht4A0J, C58462jc.class, -860066186, -211943411);
                        A03(AnonymousClass001.A0T(ht4A0J3 != null ? AbstractC44810L6p.A0k(ht4A0J3) : "Update pin with password api failed without error"));
                        break;
                    } else {
                        C46336Lww c46336Lww = (C46336Lww) this.A00;
                        NNb nNb = c46336Lww.A09;
                        nNb.A06(PaymentsFlowStep.A2T, c46336Lww.A00, c46336Lww.A01);
                        InterfaceC50567OZc interfaceC50567OZc = (InterfaceC50567OZc) this.A03;
                        OYj oYj = (OYj) this.A01;
                        String str2 = c46336Lww.A03;
                        EnumC46577MGe enumC46577MGeBMT = interfaceC50567OZc.BMT();
                        Bundle bundleAZG = interfaceC50567OZc.AZG();
                        EnumC46577MGe enumC46577MGe = EnumC46577MGe.A09;
                        if (enumC46577MGeBMT != enumC46577MGe) {
                            if (enumC46577MGeBMT == EnumC46577MGe.A03 || enumC46577MGeBMT == EnumC46577MGe.A04) {
                                nm9 = (NM9) c46336Lww.A06.get();
                                string = bundleAZG != null ? bundleAZG.getString("payment_type", "PAYMENT_SETTINGS") : "PAYMENT_SETTINGS";
                                AbstractC93744aC.A17(nm9.A00);
                                str = "DISABLED";
                            }
                            c46336Lww.A07(oYj, interfaceC50567OZc);
                            break;
                        } else {
                            nm9 = (NM9) c46336Lww.A06.get();
                            string = bundleAZG != null ? bundleAZG.getString("payment_type", "PAYMENT_SETTINGS") : "PAYMENT_SETTINGS";
                            str = "ACTIVE";
                        }
                        ListenableFuture listenableFutureA00 = NM9.A00(nm9, str2, str, string);
                        if (listenableFutureA00 != null) {
                            PaymentsFlowStep paymentsFlowStep = interfaceC50567OZc.BMT() == enumC46577MGe ? PaymentsFlowStep.A0r : PaymentsFlowStep.A0j;
                            nNb.A05(paymentsFlowStep, c46336Lww.A00, c46336Lww.A01);
                            oYj.DAR();
                            AbstractC36439HSu.A0b(c46336Lww.A07).A04(new C45193LWo(1, paymentsFlowStep, oYj, interfaceC50567OZc, c46336Lww), listenableFutureA00, "CHANGE_PIN_STATUS_REQUEST");
                            break;
                        }
                        c46336Lww.A07(oYj, interfaceC50567OZc);
                    }
                } else {
                    A03(AnonymousClass001.A0T("The result for updating PIN is null."));
                    break;
                }
                break;
            case 1:
                C58462jc c58462jc = (C58462jc) obj;
                if (c58462jc == null || (c58462jcA0K = C18N.A0K(c58462jc, -148662098, -1614994632)) == null) {
                    thA0T = AnonymousClass001.A0T("The result for switching PIN is null.");
                } else if (AbstractC22353AkE.A1X(c58462jcA0K)) {
                    C46336Lww c46336Lww2 = (C46336Lww) this.A00;
                    c46336Lww2.A09.A06((PaymentsFlowStep) this.A02, c46336Lww2.A00, c46336Lww2.A01);
                    c46336Lww2.A07((OYj) this.A01, (InterfaceC50567OZc) this.A03);
                    break;
                } else {
                    C58462jc c58462jcA0K5 = C18N.A0K(c58462jcA0K, -860066186, -1163512412);
                    if (c58462jcA0K5 == null || (strA0k = AbstractC44810L6p.A0k(c58462jcA0K5)) == null) {
                        String strA0k = "Disable pin api failed without error";
                        int intValue = c58462jcA0K5 == null ? 0 : c58462jcA0K5.getIntValue(1635686852);
                        thA0T = new C79183m8(new ApiErrorResult(EnumC125885wC.API_EC_DOMAIN, strA0k, null, null, null, null, null, null, intValue, 0, true));
                    }
                }
                A03(thA0T);
                break;
            case 2:
                HT4 ht42 = (HT4) obj;
                if (ht42 != null && (ht4A0J2 = C18N.A0J(ht42, C58462jc.class, 860819769, -1590027005)) != null) {
                    if (!AbstractC22353AkE.A1X(ht4A0J2)) {
                        HT4 ht4A0J4 = C18N.A0J(ht4A0J2, C58462jc.class, -860066186, -211943411);
                        A03(AnonymousClass001.A0T(ht4A0J4 != null ? AbstractC44810L6p.A0k(ht4A0J4) : "Update pin with password api failed without error"));
                        break;
                    } else {
                        C46337Lwx c46337Lwx = (C46337Lwx) this.A00;
                        NNb nNb2 = c46337Lwx.A09;
                        nNb2.A06(PaymentsFlowStep.A2T, c46337Lwx.A01, c46337Lwx.A02);
                        C46327Lwn c46327Lwn = c46337Lwx.A00;
                        InterfaceC50567OZc interfaceC50567OZc2 = (InterfaceC50567OZc) this.A03;
                        OYj oYj2 = (OYj) this.A01;
                        String str3 = c46337Lwx.A04;
                        if (c46327Lwn == null) {
                            EnumC46577MGe enumC46577MGeBMT2 = interfaceC50567OZc2.BMT();
                            Bundle bundleAZG2 = interfaceC50567OZc2.AZG();
                            if (enumC46577MGeBMT2 != EnumC46577MGe.A09 && (enumC46577MGeBMT2 == EnumC46577MGe.A03 || enumC46577MGeBMT2 == EnumC46577MGe.A04)) {
                                NM9 nm92 = (NM9) c46337Lwx.A06.get();
                                String string2 = bundleAZG2 != null ? bundleAZG2.getString("payment_type", "PAYMENT_SETTINGS") : "PAYMENT_SETTINGS";
                                AbstractC93744aC.A17(nm92.A00);
                                ListenableFuture listenableFutureA002 = NM9.A00(nm92, str3, "DISABLED", string2);
                                if (listenableFutureA002 != null) {
                                    nNb2.A05(PaymentsFlowStep.A0j, c46337Lwx.A01, c46337Lwx.A02);
                                    oYj2.DAR();
                                    AbstractC36439HSu.A0b(c46337Lwx.A07).A04(new C45190LWk(2, oYj2, interfaceC50567OZc2, c46337Lwx), listenableFutureA002, "CHANGE_PIN_STATUS_REQUEST");
                                    break;
                                }
                            }
                            c46337Lwx.A07(oYj2, interfaceC50567OZc2);
                            break;
                        } else {
                            Preconditions.checkNotNull(str3);
                            c46327Lwn.A00.get();
                            oYj2.DAR();
                            C5LB c5lbA0b = AbstractC36439HSu.A0b(c46327Lwn.A03);
                            NM9 nm93 = (NM9) c46327Lwn.A01.get();
                            String strA00 = InterfaceC50567OZc.A00(interfaceC50567OZc2);
                            AbstractC93744aC.A17(nm93.A00);
                            c5lbA0b.A04(new C45190LWk(1, oYj2, interfaceC50567OZc2, c46327Lwn), NM9.A00(nm93, str3, "DISABLED", strA00), "DISABLE_PIN_API_REQUEST");
                            break;
                        }
                    }
                } else {
                    A03(AnonymousClass001.A0T("The result for updating PIN is null."));
                    break;
                }
                break;
            case 3:
                AddPaymentCardResult addPaymentCardResult = (AddPaymentCardResult) obj;
                boolean z = addPaymentCardResult.isMoneyTransferEnabled;
                Nw9 nw9 = (Nw9) this.A00;
                if (!z) {
                    C23061AwO c23061AwOA04 = ((C93784aG) nw9.A01.get()).A04(nw9.A00);
                    c23061AwOA04.A0M(2132017957);
                    c23061AwOA04.A05(2132017956);
                    c23061AwOA04.A0D(new NQZ(addPaymentCardResult, this, 7), 2132017955);
                    AbstractC22355AkG.A17(c23061AwOA04);
                    break;
                } else {
                    Nw9.A00((FbUserSession) this.A03, nw9, addPaymentCardResult, (C48200Mvp) this.A01, (CardFormParams) this.A02);
                    break;
                }
            case 4:
                NwB nwB = ((NwA) this.A00).A04;
                CardFormAnalyticsParams cardFormAnalyticsParams = ((CardFormParams) this.A01).AeC().cardFormAnalyticsParams;
                nwB.A08.A04(cardFormAnalyticsParams.paymentsFlowStep, cardFormAnalyticsParams.paymentsLoggingSessionData, "payflows_success");
                AbstractC48678NGv.A01(nwB.A0C);
                break;
            case 5:
                NwB nwB2 = (NwB) this.A00;
                CardFormAnalyticsParams cardFormAnalyticsParams2 = ((CardFormParams) this.A01).AeC().cardFormAnalyticsParams;
                nwB2.A08.A04(cardFormAnalyticsParams2.paymentsFlowStep, cardFormAnalyticsParams2.paymentsLoggingSessionData, "payflows_success");
                AbstractC48678NGv.A01(nwB2.A0C);
                break;
            case 6:
                C58462jc c58462jc2 = (C58462jc) obj;
                if ((c58462jc2 != null && (c58462jcA0K2 = C18N.A0K(c58462jc2, 986016248, -1203717159)) == null) || (c58462jcA0K3 = C18N.A0K((c58462jcA0K2 = C18N.A0K(c58462jc2, 986016248, -1203717159)), -860066186, -1973844842)) == null) {
                    A00(this, C18N.A0J(c58462jcA0K2, C58462jc.class, -303793002, 744240956));
                    break;
                } else {
                    A01(this, c58462jcA0K3);
                    break;
                }
            default:
                C58462jc c58462jc3 = (C58462jc) obj;
                if (c58462jc3 != null) {
                    cls = C58462jc.class;
                    c58462jcA0K4 = C18N.A0K(c58462jc3, -2061685216, 1324889998);
                    if (c58462jcA0K4 != null) {
                        cls = C58462jc.class;
                        c58462jcA0K4 = C18N.A0K(c58462jc3, -2061685216, 1324889998);
                        C58462jc c58462jcA0K6 = C18N.A0K(c58462jcA0K4, -860066186, -1973844842);
                        if (c58462jcA0K6 != null) {
                            A01(this, c58462jcA0K6);
                            break;
                        }
                    }
                }
                A00(this, C18N.A0J(c58462jcA0K4, cls, -303793002, 1784199743));
                break;
        }
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        NNb nNb;
        PaymentsLoggingSessionData paymentsLoggingSessionData;
        PaymentItemType paymentItemType;
        NwB nwB;
        CardFormCommonParams cardFormCommonParamsAeC;
        switch (this.f2745$t) {
            case 0:
                C46336Lww c46336Lww = (C46336Lww) this.A00;
                nNb = c46336Lww.A09;
                paymentsLoggingSessionData = c46336Lww.A00;
                paymentItemType = c46336Lww.A01;
                break;
            case 1:
                C46336Lww c46336Lww2 = (C46336Lww) this.A00;
                c46336Lww2.A09.A08((PaymentsFlowStep) this.A02, c46336Lww2.A00, c46336Lww2.A01, th);
                ((InterfaceC50567OZc) this.A03).BQv(ServiceException.A00(th), (OYj) this.A01, false);
                return;
            case 2:
                C46337Lwx c46337Lwx = (C46337Lwx) this.A00;
                nNb = c46337Lwx.A09;
                paymentsLoggingSessionData = c46337Lwx.A01;
                paymentItemType = c46337Lwx.A02;
                break;
            case 3:
                Nw9 nw9 = (Nw9) this.A00;
                AbstractC48732NOf.A01(nw9.A00, (FbUserSession) this.A03, new LxW(nw9, th), th);
                nwB = nw9.A04;
                cardFormCommonParamsAeC = ((CardFormParams) this.A02).AeC();
                nwB.A03(cardFormCommonParamsAeC.cardFormAnalyticsParams, th);
                return;
            case 4:
                NwA nwA = (NwA) this.A00;
                FbUserSession fbUserSession = (FbUserSession) this.A03;
                CardFormParams cardFormParams = (CardFormParams) this.A01;
                AbstractC48732NOf.A01(nwA.A00, fbUserSession, new LxY(nwA, th), th);
                nwA.A04.A05(cardFormParams, th);
                return;
            case 5:
                NwB nwB2 = (NwB) this.A00;
                FbUserSession fbUserSession2 = (FbUserSession) this.A03;
                Context context = nwB2.A00;
                OKQ okq = new OKQ(context.getResources(), context.getString(2132021527), null, th);
                if (okq.mPaymentsApiException != null) {
                    AbstractC93764aE.A13(fbUserSession2, context, okq);
                    AbstractC48732NOf.A01(context, fbUserSession2, AbstractC48732NOf.A00, okq);
                } else {
                    C24750yX.A0G(fbUserSession2, 0);
                    ServiceException serviceException = (ServiceException) AbstractC059703u.A01(ServiceException.class, th);
                    if (serviceException != null) {
                        AbstractC48732NOf.A00(context, fbUserSession2, serviceException, AbstractC48732NOf.A00);
                    }
                }
                nwB2.A05((CardFormParams) this.A01, th);
                return;
            default:
                nwB = (NwB) this.A00;
                cardFormCommonParamsAeC = ((CardFormParams) this.A02).AeC();
                PaymentItemType paymentItemType2 = cardFormCommonParamsAeC.paymentItemType;
                PaymentsLoggingSessionData paymentsLoggingSessionData2 = cardFormCommonParamsAeC.cardFormAnalyticsParams.paymentsLoggingSessionData;
                Context context2 = nwB.A00;
                if (new OKQ(context2.getResources(), context2.getString(2132017961), null, th).mPaymentsApiException != null) {
                    nwB.A0C.A06(nwB.A07.A02(paymentsLoggingSessionData2, paymentItemType2, th));
                } else {
                    FbUserSession fbUserSessionA0F = ECI.A0F(nwB.A06);
                    C24750yX.A0G(fbUserSessionA0F, 0);
                    ServiceException serviceException2 = (ServiceException) AbstractC059703u.A01(ServiceException.class, th);
                    if (serviceException2 != null) {
                        AbstractC48732NOf.A00(context2, fbUserSessionA0F, serviceException2, AbstractC48732NOf.A00);
                    }
                }
                nwB.A03(cardFormCommonParamsAeC.cardFormAnalyticsParams, th);
                return;
        }
        nNb.A08(PaymentsFlowStep.A2T, paymentsLoggingSessionData, paymentItemType, th);
        ((OYj) this.A01).BSY();
        ((InterfaceC50567OZc) this.A03).AGE(0, null);
    }
}
