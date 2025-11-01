package com.facebook.payments.p2p.paypal;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.google.common.base.Preconditions;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC44814L6t;
import p000X.C0A7;
import p000X.C18N;
import p000X.C45147LTb;
import p000X.C49726Nvk;
import p000X.NOF;

/* loaded from: classes9.dex */
public class P2pPaypalFundingOptionsActivity extends FbFragmentActivity {
    public NOF A00;
    public P2pPaypalFundingOptionsParams A01;

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    public void A2d(Fragment fragment) {
        super.A2d(fragment);
        if (fragment instanceof C45147LTb) {
            ((C45147LTb) fragment).A04 = new C49726Nvk(this);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e01e1);
        Preconditions.checkNotNull(this.A00);
        PaymentsDecoratorParams paymentsDecoratorParamsA00 = this.A01.A00();
        NOF.A03(this, paymentsDecoratorParamsA00.paymentsTitleBarStyle, paymentsDecoratorParamsA00.isFullScreenModal);
        if (bundle == null) {
            C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
            P2pPaypalFundingOptionsParams p2pPaypalFundingOptionsParams = this.A01;
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("extra_paypal_funding_options_param", p2pPaypalFundingOptionsParams);
            C45147LTb c45147LTb = new C45147LTb();
            c45147LTb.setArguments(bundleA0G);
            c0a7A0F.A0T(c45147LTb, "paypal_funding_options_fragment_tag", R.id._name_removed__res_0x7f0b08f6);
            c0a7A0F.A06();
        }
        NOF.A02(this, this.A01.A00().paymentsDecoratorAnimation);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A34(Bundle bundle) {
        super.A34(bundle);
        this.A00 = AbstractC44814L6t.A0V();
        Bundle bundleA0B = AbstractC22356AkH.A0B(this);
        Preconditions.checkNotNull(bundleA0B);
        Parcelable parcelable = bundleA0B.getParcelable("extra_paypal_funding_options_param");
        Preconditions.checkNotNull(parcelable);
        this.A01 = (P2pPaypalFundingOptionsParams) parcelable;
        NOF nof = this.A00;
        Preconditions.checkNotNull(nof);
        FbUserSession fbUserSessionA2g = A2g();
        PaymentsDecoratorParams paymentsDecoratorParamsA00 = this.A01.A00();
        nof.A04(this, fbUserSessionA2g, paymentsDecoratorParamsA00.paymentsTitleBarStyle, paymentsDecoratorParamsA00.isFullScreenModal);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void finish() {
        AbstractC08940Hq.A01(this);
        super.finish();
        NOF.A01(this, this.A01.A00().paymentsDecoratorAnimation);
    }
}
