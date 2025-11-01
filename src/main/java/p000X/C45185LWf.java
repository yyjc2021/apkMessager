package p000X;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.facebook.litho.LithoView;
import com.facebook.messaging.business.informationidentify.activity.PIIActivity;
import com.facebook.orca.R;
import com.facebook.payments.paymentmethods.model.PayPalJwtToken;
import redex.C$StoreFenceHelper;

/* renamed from: X.LWf */
/* loaded from: classes9.dex */
public final class C45185LWf extends C45I {

    /* renamed from: $t */
    public final int f2739$t;
    public final Object A00;
    public final String A01;

    public C45185LWf(String str, Object obj, int i) {
        this.f2739$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        Object obj2;
        if (this.f2739$t != 0) {
            Nwp nwp = (Nwp) this.A00;
            String str = this.A01;
            PayPalJwtToken payPalJwtToken = new PayPalJwtToken();
            payPalJwtToken.A00 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            nwp.A02(payPalJwtToken);
            return;
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        PIIActivity pIIActivity = (PIIActivity) this.A00;
        C0M4 c0m4 = pIIActivity.A0Z;
        AbstractC44810L6p.A0M(c0m4).A02("pii_submission_metadata_query_success", null);
        View viewFindViewById = pIIActivity.findViewById(R.id._name_removed__res_0x7f0b114f);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        if (abstractC1519679d != null && (obj2 = abstractC1519679d.A03) != null) {
            C45875Llf c45875Llf = (C45875Llf) obj2;
            if (c45875Llf.A0w() != null && !TextUtils.isEmpty(c45875Llf.A0w().A0t(3450462))) {
                pIIActivity.A0L = c45875Llf.A0w().A0t(3450462);
                pIIActivity.A03 = c45875Llf.A0w().getIntValue(55126294);
                AbstractC44810L6p.A0M(c0m4).A02("pii_user_data_serialize", null);
                pIIActivity.A0N = c45875Llf.A0w().A0t(1078187943);
                pIIActivity.A0M = c45875Llf.A0w().A0t(1073584312);
                String str2 = this.A01;
                if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(pIIActivity.A0N) || TextUtils.isEmpty(pIIActivity.A0M)) {
                    return;
                }
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putInt("form_num_screens", pIIActivity.A02);
                bundleA0G.putSerializable("user_input_data", pIIActivity.A0f);
                pIIActivity.A0F.A01(bundleA0G, C0RG.A00, str2, pIIActivity.A0N, pIIActivity.A0M, false);
                return;
            }
        }
        pIIActivity.A0G.setVisibility(8);
        LithoView lithoView = pIIActivity.A0A;
        lithoView.A10(pIIActivity.A3F(lithoView.A0A, pIIActivity.A01 >= pIIActivity.A02 - 1));
        pIIActivity.A3I(null, pIIActivity.getResources().getString(2132026273), null);
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        if (this.f2739$t == 0) {
            PIIActivity pIIActivity = (PIIActivity) this.A00;
            pIIActivity.A0G.setVisibility(8);
            LithoView lithoView = pIIActivity.A0A;
            lithoView.A10(pIIActivity.A3F(lithoView.A0A, pIIActivity.A01 >= pIIActivity.A02 - 1));
            AbstractC44810L6p.A0M(pIIActivity.A0Z).A02("pii_submission_metadata_query_failure", th.toString());
            pIIActivity.A3I(null, pIIActivity.getResources().getString(2132026273), null);
        }
    }
}
