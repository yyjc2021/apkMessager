package com.facebook.payments.receipt;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.receipt.model.ReceiptCommonParams;
import com.facebook.payments.receipt.model.ReceiptComponentControllerParams;
import java.util.List;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC36438HSt;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.C0A7;
import p000X.C0M4;
import p000X.C18M;
import p000X.C18N;
import p000X.ECF;
import p000X.InterfaceC876245z;
import p000X.LTN;
import p000X.NOF;
import p000X.NjC;

/* loaded from: classes9.dex */
public class PaymentsReceiptActivity extends FbFragmentActivity {
    public FbUserSession A00;
    public NOF A01;
    public PaymentsLoggingSessionData A02;
    public ReceiptCommonParams A03;
    public final C0M4 A04 = ECF.A0U(this, 99519);

    public static Intent A1A(Context context, ViewerContext viewerContext, ReceiptCommonParams receiptCommonParams) {
        Intent intentA0E = C18N.A0E(context, PaymentsReceiptActivity.class);
        intentA0E.putExtra(C18M.A00(7), viewerContext);
        intentA0E.putExtra("extra_receipt_params", receiptCommonParams);
        if (!(context instanceof Activity)) {
            intentA0E.addFlags(268435456);
        }
        return intentA0E;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A00 = AbstractC36438HSt.A0Z(this);
        setTitle(getResources().getString(2132031440));
        setContentView(C01932._name_removed__res_0x7f1e01e1);
        if (BH4().A0a("receipt_fragment_tag") == null) {
            C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
            PaymentsLoggingSessionData paymentsLoggingSessionData = this.A02;
            ReceiptCommonParams receiptCommonParams = this.A03;
            CallerContext callerContext = LTN.A09;
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("extra_receipt_params", receiptCommonParams);
            if (paymentsLoggingSessionData != null) {
                bundleA0G.putParcelable("extra_logging_data", paymentsLoggingSessionData);
            }
            LTN ltn = new LTN();
            ltn.setArguments(bundleA0G);
            c0a7A0F.A0T(ltn, "receipt_fragment_tag", R.id._name_removed__res_0x7f0b08f6);
            c0a7A0F.A06();
        }
        NOF.A02(this, this.A03.A00.paymentsDecoratorAnimation);
        ReceiptComponentControllerParams receiptComponentControllerParams = this.A03.A01;
        if (receiptComponentControllerParams != null) {
            String str = receiptComponentControllerParams.A05;
            this.A04.get();
            NjC.A01(this.A00, str);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A34(Bundle bundle) {
        super.A34(bundle);
        this.A01 = AbstractC44814L6t.A0V();
        Bundle bundleA0B = AbstractC22356AkH.A0B(this);
        this.A03 = (ReceiptCommonParams) bundleA0B.getParcelable("extra_receipt_params");
        this.A02 = (PaymentsLoggingSessionData) bundleA0B.getParcelable("extra_logging_data");
        this.A01.A05(this, this.A03.A00.paymentsTitleBarStyle);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void finish() {
        AbstractC08940Hq.A01(this);
        super.finish();
        NOF.A01(this, this.A03.A00.paymentsDecoratorAnimation);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        LifecycleOwner lifecycleOwner;
        AbstractC08940Hq.A00(this);
        List listA11 = AbstractC22353AkE.A11(BH4());
        if (listA11 != null && !listA11.isEmpty() && (lifecycleOwner = (Fragment) listA11.get(AnonymousClass001.A05(listA11))) != null && (lifecycleOwner instanceof InterfaceC876245z)) {
            ((InterfaceC876245z) lifecycleOwner).Bqr();
        }
        super.onBackPressed();
    }
}
