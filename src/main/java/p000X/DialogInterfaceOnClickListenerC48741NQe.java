package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.payments.auth.model.NuxFollowUpAction;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.p2p.model.VerificationFollowUpAction;
import com.facebook.payments.paymentmethods.model.PayPalBillingAgreement;
import com.facebook.quickpromotion.debug.QuickPromotionFiltersActivity;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.NQe */
/* loaded from: classes9.dex */
public final class DialogInterfaceOnClickListenerC48741NQe implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f2800$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public DialogInterfaceOnClickListenerC48741NQe(int i, Object obj, Object obj2, Object obj3) {
        this.f2800$t = i;
        this.A00 = obj3;
        this.A01 = obj;
        this.A02 = obj2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.f2800$t) {
            case 0:
                HTZ htz = (HTZ) this.A01;
                InterfaceC44543KyP interfaceC44543KyPA0B = htz.A0B();
                if (interfaceC44543KyPA0B != null) {
                    Object obj = this.A00;
                    C36624HaZ c36624HaZ = (C36624HaZ) this.A02;
                    C36443HSz c36443HSzA0k = AbstractC22355AkG.A0k(htz);
                    c36443HSzA0k.A03(obj);
                    AbstractC36680HbT.A00(c36624HaZ, c36443HSzA0k.A01(), interfaceC44543KyPA0B);
                    return;
                }
                return;
            case 1:
                ((Activity) this.A01).runOnUiThread(new O7K(this));
                return;
            case 2:
                C181048fV c181048fV = (C181048fV) this.A02;
                C1925596a c1925596aA01 = C181048fV.A01(c181048fV);
                if (c1925596aA01.A00 != null) {
                    A0P.A00((A0P) C273418w.A0D(c1925596aA01.A04), c1925596aA01.A00, "learn_more_clicked");
                }
                C18N.A1I(C273418w.A0A(c1925596aA01.A02), C1DM.A4g, false);
                MXF mxf = (MXF) C273418w.A0D(c181048fV.A0C);
                Context context = (Context) this.A00;
                ThreadSummary threadSummary = c181048fV.A04;
                if (threadSummary == null) {
                    throw AnonymousClass001.A0O();
                }
                mxf.A00(context, threadSummary, C0RG.A01);
                return;
            case 3:
                Intent intentA0C = AbstractC93734aB.A0C();
                intentA0C.setData((Uri) this.A01);
                AbstractC10200Or.A0B((Context) this.A00, intentA0C);
                ((NvO) this.A02).A00(dialogInterface);
                return;
            case 4:
                dialogInterface.dismiss();
                ((C48108Mts) this.A00).A02.A00((NuxFollowUpAction) this.A02);
                return;
            case 5:
                dialogInterface.dismiss();
                String str = ((VerificationFollowUpAction) this.A02).A03;
                if (AbstractC29281Ij.A0A(str)) {
                    return;
                }
                ((C48108Mts) this.A00).A03.A00(Uri.parse(str), (FbUserSession) this.A01);
                return;
            case 6:
                C49755Nxi c49755Nxi = (C49755Nxi) this.A00;
                ((NMB) c49755Nxi.A0A.get()).A04(PaymentsFlowStep.A1r, c49755Nxi.A0E, "payflows_click");
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                PayPalBillingAgreement payPalBillingAgreement = (PayPalBillingAgreement) this.A02;
                c49755Nxi.A05.setVisibility(0);
                c49755Nxi.A01.setAlpha(0.2f);
                LWn lWnA00 = LWn.A00(c49755Nxi, 20);
                C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, payPalBillingAgreement.f3805id, "billing_agreement_id");
                C5LB c5lbA0b = AbstractC36439HSu.A0b(c49755Nxi.A0B);
                C46843MSl c46843MSl = (C46843MSl) c49755Nxi.A07.get();
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
                C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C45680LiM.class, "CancelPaypalBaPaymentPaypalBillingAgreementMutation", null, "input", "fbandroid", 476121046, 288, 533052941L, 533052941L, false, true));
                c46843MSl.A00.get();
                ListenableFuture listenableFutureA0T = AbstractC44813L6s.A0T(fbUserSession, c99824lLA02);
                c5lbA0b.A03(lWnA00, ECI.A0o(c46843MSl.A01, new L7T(c46843MSl, 51), listenableFutureA0T), "remove_paypal_mutation_key");
                return;
            case 7:
                QuickPromotionFiltersActivity quickPromotionFiltersActivity = (QuickPromotionFiltersActivity) this.A02;
                AbstractC165607oQ.A1G(quickPromotionFiltersActivity.getApplicationContext(), ((CharSequence[]) this.A01)[i], 0);
                C48c c48cA0A = C273418w.A0A(quickPromotionFiltersActivity.A01);
                c48cA0A.Ck8(AbstractC121185nL.A00((QuickPromotionDefinition.ContextualFilter.Type) this.A00), i);
                c48cA0A.commit();
                QuickPromotionFiltersActivity.A05(quickPromotionFiltersActivity);
                return;
            case 8:
                C1IY c1iy = ((C49827O0f) this.A00).A06;
                AbstractC22354AkF.A1X(C273418w.A0A(c1iy.A02), AbstractC29191Ia.A1M, true);
                C1IY.A00(c1iy);
                AbstractC165607oQ.A1G((Context) this.A01, "Configuration set. Please wait a few seconds, then restart the app!", 1);
                return;
            default:
                ((N1b) this.A02).A01("ax_not_enabled_cancel");
                return;
        }
    }
}
