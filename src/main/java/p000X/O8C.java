package p000X;

import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.business.informationidentify.activity.PIIActivity;

/* loaded from: classes9.dex */
public final class O8C implements Runnable {
    public static final String __redex_internal_original_name = "PIIHttpsDataCommunicationHandler$3";
    public final /* synthetic */ NFS A00;

    public O8C(NFS nfs) {
        this.A00 = nfs;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        C47753Mnc c47753Mnc = this.A00.A01;
        if (c47753Mnc != null) {
            PIIActivity pIIActivity = c47753Mnc.A00;
            C48094MtY c48094MtY = (C48094MtY) pIIActivity.A0b.get();
            FbUserSession fbUserSession = pIIActivity.A07;
            AnonymousClass066.A00(fbUserSession);
            String str2 = pIIActivity.A0H;
            NFS nfs = pIIActivity.A0F;
            int i = nfs.A00;
            String str3 = nfs.A04;
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str2, "form_id");
            C06T.A00(c06tA0Q, Integer.valueOf(i), "code");
            C06T.A00(c06tA0Q, str3, "status");
            C45409LdS c45409LdS = new C45409LdS();
            GraphQlQueryParamSet.A00(c06tA0Q, ((C84783ws) c45409LdS).A00, "input");
            NLV.A00(c48094MtY.A01, c45409LdS).A02("pii_form_status_mutation_start", null);
            C5LB c5lbA0b = AbstractC36439HSu.A0b(c48094MtY.A02);
            C1OB c1obA02 = C1O9.A02(fbUserSession);
            C99824lL c99824lL = new C99824lL(c45409LdS);
            AbstractC93734aB.A1N(c99824lL, 628899357744450L);
            c5lbA0b.A04(LWn.A00(c48094MtY, 3), c1obA02.A04(c99824lL), "form_status_mutation");
            LithoView lithoView = pIIActivity.A0A;
            lithoView.A10(pIIActivity.A3F(lithoView.A0A, pIIActivity.A01 >= pIIActivity.A02 - 1));
            C0M4 c0m4 = pIIActivity.A0Z;
            AbstractC44810L6p.A0M(c0m4).A02("pii_business_response_received", null);
            NFS nfs2 = pIIActivity.A0F;
            pIIActivity.A0O = nfs2.A06;
            pIIActivity.A0P = nfs2.A07;
            Integer num = nfs2.A02;
            if (num == C0RG.A00) {
                pIIActivity.finish();
            } else if (num == C0RG.A0C) {
                pIIActivity.A3I(null, pIIActivity.getResources().getString(2132019062), null);
            } else if (num == C0RG.A0N) {
                pIIActivity.A3I(pIIActivity.A0V, TextUtils.isEmpty(nfs2.A03) ? pIIActivity.getResources().getString(2132022817) : pIIActivity.A0F.A03, pIIActivity.getResources().getString(2132021806));
            } else {
                if (num == C0RG.A0Y) {
                    str = "Your response schema is wrong. Please check developers guide.";
                } else if (num == C0RG.A0j) {
                    str = "Your response content does not match your original PII form request.";
                } else if (num == C0RG.A01) {
                    AbstractC44810L6p.A0M(c0m4).A02("pii_business_error_fields_impression", null);
                    pIIActivity.A01 = 0;
                    int i2 = 0;
                    while (i2 <= pIIActivity.A02 - 1 && !C18O.A1Z(pIIActivity.A0P, i2)) {
                        i2 = pIIActivity.A01 + 1;
                        pIIActivity.A01 = i2;
                    }
                    pIIActivity.A0D = (LSs) pIIActivity.A06.A0a(String.valueOf(pIIActivity.A01));
                    C0A7 c0a7A0F = ECF.A0F(pIIActivity.A06);
                    c0a7A0F.A0K(pIIActivity.A0C);
                    c0a7A0F.A0N(pIIActivity.A0D);
                    c0a7A0F.A06();
                    LSs lSs = pIIActivity.A0D;
                    pIIActivity.A0C = lSs;
                    if (lSs != null) {
                        lSs.A1X(pIIActivity.A0O);
                        pIIActivity.A0P.remove(Integer.valueOf(pIIActivity.A01));
                        LithoView lithoView2 = pIIActivity.A0A;
                        lithoView2.A10(pIIActivity.A3F(lithoView2.A0A, pIIActivity.A01 >= pIIActivity.A02 - 1));
                    }
                } else {
                    pIIActivity.A3I(null, pIIActivity.getResources().getString(2132019062), null);
                    PIIActivity.A1B(pIIActivity);
                }
                C48730NNz.A02 = str;
                pIIActivity.A3I(null, pIIActivity.getResources().getString(2132019062), null);
                PIIActivity.A1B(pIIActivity);
            }
            pIIActivity.A0G.setVisibility(8);
        }
    }
}
