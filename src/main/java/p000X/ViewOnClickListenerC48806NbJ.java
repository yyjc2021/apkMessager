package p000X;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.paymentmethods.model.PayPalBillingAgreement;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.List;

/* renamed from: X.NbJ */
/* loaded from: classes9.dex */
public final class ViewOnClickListenerC48806NbJ implements View.OnClickListener {

    /* renamed from: $t */
    public final int f2832$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    public ViewOnClickListenerC48806NbJ(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        this.f2832$t = i;
        this.A00 = obj4;
        this.A04 = obj;
        this.A05 = obj2;
        this.A03 = obj5;
        this.A02 = obj3;
        this.A01 = obj6;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        String stringExtra;
        int i;
        C23863BOq c23863BOqA0w;
        switch (this.f2832$t) {
            case 0:
                iA05 = C0DX.A05(-298088325);
                C47659Mm5 c47659Mm5 = (C47659Mm5) this.A01;
                MW3 mw3 = (MW3) this.A05;
                OZQ ozq = mw3.A04;
                InterfaceC50561OYr interfaceC50561OYr = mw3.A07;
                List list = (List) this.A00;
                List list2 = (List) this.A04;
                List list3 = (List) this.A03;
                InterfaceC44638Kzx interfaceC44638Kzx = (InterfaceC44638Kzx) this.A02;
                C24750yX.A0G(ozq, 0);
                AbstractC22363AkO.A1U(interfaceC50561OYr, list, list2, list3);
                C24750yX.A0G(interfaceC44638Kzx, 5);
                OZQ.A00(ozq, MJR.A1l);
                C0X0 parentFragmentManager = interfaceC50561OYr.getParentFragmentManager();
                C49118Ngp c49118Ngp = c47659Mm5.A00;
                Intent intent = interfaceC50561OYr.getIntent();
                if (intent == null || (stringExtra = intent.getStringExtra("BrowserLiteIntent.IABLoggingExtras.IAB_SESSION_ID")) == null || stringExtra.length() == 0) {
                    stringExtra = ConstantsKt.CAMERA_ID_FRONT;
                }
                Integer num = c49118Ngp.A01.A09;
                Bundle bundleA0G = C18N.A0G();
                C45155LTv c45155LTv = new C45155LTv();
                c45155LTv.A03 = stringExtra;
                c45155LTv.A02 = ozq;
                c45155LTv.A06 = list;
                c45155LTv.A07 = C18O.A1W(num, C0RG.A01);
                c45155LTv.A05 = list2;
                c45155LTv.A04 = list3;
                c45155LTv.A01 = interfaceC44638Kzx;
                c45155LTv.A00 = null;
                c45155LTv.setArguments(bundleA0G);
                c45155LTv.A0x(parentFragmentManager, C45155LTv.__redex_internal_original_name);
                i = 2047213251;
                break;
            case 1:
                iA05 = C0DX.A05(-505669066);
                BOE boe = (BOE) this.A00;
                BOD bodA0w = boe.A0w();
                if (bodA0w == null || (c23863BOqA0w = bodA0w.A0w()) == null || !c23863BOqA0w.getBooleanValue(1103879431)) {
                    ((C8II) this.A01).A04(boe);
                } else {
                    D89.A01(CO3.A0N, (FbUserSession) this.A04, ((InterfaceC881248q) this.A05).AgU(), (C22539AnJ) this.A02, boe, (C22709Aq9) this.A03);
                }
                C27792D4l c27792D4lA02 = ((C22539AnJ) this.A02).A02(CO6.A01, (FbUserSession) this.A04);
                c27792D4lA02.A01 = EnumC26023CNx.A0B;
                c27792D4lA02.A00 = CO3.A0N;
                c27792D4lA02.A03 = boe.A0m();
                c27792D4lA02.A01();
                i = -177192495;
                break;
            default:
                iA05 = C0DX.A05(875456072);
                C49753Nxg c49753Nxg = (C49753Nxg) this.A00;
                FbUserSession fbUserSession = (FbUserSession) this.A02;
                PaymentsLoggingSessionData paymentsLoggingSessionData = (PaymentsLoggingSessionData) this.A05;
                PayPalBillingAgreement payPalBillingAgreement = (PayPalBillingAgreement) this.A03;
                AbstractC46369Lyd abstractC46369Lyd = (AbstractC46369Lyd) this.A01;
                Object obj = this.A04;
                abstractC46369Lyd.A02.setAlpha(0.4f);
                abstractC46369Lyd.A01.setVisibility(0);
                C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, payPalBillingAgreement.f3805id, "billing_agreement_id");
                C06T.A00(c06tA0Q, payPalBillingAgreement.baType.name(), "billing_agreement_type");
                C06T.A00(c06tA0Q, paymentsLoggingSessionData.sessionId, "logging_id");
                C06T.A00(c06tA0Q, obj.toString(), "payment_type");
                c49753Nxg.A03.A04(PaymentsFlowStep.A1e, paymentsLoggingSessionData, "payflows_api_init");
                C45191LWl c45191LWl = new C45191LWl(3, payPalBillingAgreement, c49753Nxg, obj, abstractC46369Lyd, paymentsLoggingSessionData);
                C5LB c5lbA0b = AbstractC36439HSu.A0b(c49753Nxg.A01);
                C46843MSl c46843MSl = c49753Nxg.A04;
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
                C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C45880Llk.class, "ConvertPaypalBaTypePaymentPaypalBillingAgreementMutation", null, "input", "fbandroid", 207075933, 384, 1702940953L, 1702940953L, false, true));
                c46843MSl.A00.get();
                c5lbA0b.A03(c45191LWl, ECI.A0o(c46843MSl.A01, new L7T(c46843MSl, 50), AbstractC44813L6s.A0T(fbUserSession, c99824lLA02)), "paypal_mutation_key");
                i = -272350832;
                break;
        }
        C0DX.A0B(i, iA05);
    }
}
