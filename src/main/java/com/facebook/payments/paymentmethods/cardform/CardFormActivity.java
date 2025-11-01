package com.facebook.payments.paymentmethods.cardform;

import android.os.Bundle;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.dextricks.Constants;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.legacynavbar.LegacyNavigationBar;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.p093ui.titlebar.PaymentsTitleBarViewStub;
import com.facebook.widget.titlebar.TitleBarButtonSpec;
import p000X.AbstractC08940Hq;
import p000X.AbstractC1072652a;
import p000X.AbstractC22357AkI;
import p000X.AbstractC272018e;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.C0A7;
import p000X.C0M4;
import p000X.C46908MVv;
import p000X.C47814Moh;
import p000X.C48719NNc;
import p000X.InterfaceC50571OZg;
import p000X.JUQ;
import p000X.LTH;
import p000X.N6G;
import p000X.NOF;
import p000X.Nw3;
import p000X.Nw6;
import p000X.O11;
import p000X.ViewOnClickListenerC48815NbS;

/* loaded from: classes9.dex */
public class CardFormActivity extends FbFragmentActivity {
    public CardFormParams A00;
    public C46908MVv A01;
    public LTH A02;
    public LegacyNavigationBar A03;
    public C0M4 A04;
    public NOF A05;
    public N6G A06;
    public final JUQ A07;

    public CardFormActivity() {
        TitleBarButtonSpec titleBarButtonSpec = TitleBarButtonSpec.A0Q;
        JUQ juq = new JUQ();
        juq.A00 = 2;
        juq.A08 = false;
        this.A07 = juq;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    public void A2d(Fragment fragment) {
        super.A2d(fragment);
        if (fragment instanceof LTH) {
            LTH lth = (LTH) fragment;
            this.A02 = lth;
            lth.A0C = new Nw3(this);
            lth.A0D = new Nw6(this);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        LTH lth = this.A02;
        lth.A0C = null;
        lth.A0D = null;
        C46908MVv c46908MVv = this.A01;
        c46908MVv.A05 = null;
        c46908MVv.A08 = null;
        c46908MVv.A01 = null;
        this.A03 = null;
        super.A2n();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        getWindow().addFlags(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
        setContentView(C01932._name_removed__res_0x7f1e0100);
        if (this.A00.AeC().cardFormStyleParams.enableHubTitleBar) {
            LegacyNavigationBar legacyNavigationBar = (LegacyNavigationBar) A2h().B3W(R.id._name_removed__res_0x7f0b171c);
            this.A03 = legacyNavigationBar;
            if (legacyNavigationBar != null) {
                legacyNavigationBar.setVisibility(0);
                LegacyNavigationBar legacyNavigationBar2 = this.A03;
                legacyNavigationBar2.A0F();
                legacyNavigationBar2.A0H();
                legacyNavigationBar2.CwY(ViewOnClickListenerC48815NbS.A00(this, 34));
            }
        } else {
            ViewGroup viewGroup = (ViewGroup) A2e(R.id._name_removed__res_0x7f0b0581);
            PaymentsTitleBarViewStub paymentsTitleBarViewStub = (PaymentsTitleBarViewStub) A2e(R.id._name_removed__res_0x7f0b171f);
            paymentsTitleBarViewStub.setVisibility(0);
            C46908MVv c46908MVv = this.A01;
            c46908MVv.A05 = new C47814Moh(this);
            A2g();
            CardFormParams cardFormParams = this.A00;
            c46908MVv.A06 = cardFormParams;
            c46908MVv.A07 = paymentsTitleBarViewStub;
            PaymentsDecoratorParams paymentsDecoratorParams = cardFormParams.AeC().cardFormStyleParams.paymentsDecoratorParams;
            c46908MVv.A03 = paymentsDecoratorParams;
            AbstractC44814L6t.A18(viewGroup, paymentsDecoratorParams, paymentsTitleBarViewStub, new O11(c46908MVv, 5));
            PaymentsTitleBarViewStub paymentsTitleBarViewStub2 = c46908MVv.A07;
            InterfaceC50571OZg interfaceC50571OZg = paymentsTitleBarViewStub2.A06;
            c46908MVv.A08 = interfaceC50571OZg;
            c46908MVv.A01 = paymentsTitleBarViewStub2.A01;
            InterfaceC50571OZg.A02(interfaceC50571OZg, c46908MVv, 4);
        }
        if (bundle == null && BH4().A0a("card_form_fragment") == null) {
            C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
            c0a7A0F.A0T(N6G.A00(this.A00), "card_form_fragment", R.id._name_removed__res_0x7f0b08f5);
            c0a7A0F.A06();
        }
        NOF.A02(this, this.A00.AeC().cardFormStyleParams.paymentsDecoratorParams.paymentsDecoratorAnimation);
        Window window = getWindow();
        if (window != null) {
            C48719NNc.A01(this, window.getDecorView(), AbstractC44810L6p.A0H(this.A04));
        }
        LegacyNavigationBar legacyNavigationBar3 = (LegacyNavigationBar) A2h().B3W(R.id._name_removed__res_0x7f0b171c);
        if (legacyNavigationBar3 != null) {
            legacyNavigationBar3.A06 = true;
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A34(Bundle bundle) {
        super.A34(bundle);
        this.A01 = (C46908MVv) AbstractC272018e.A07(this, 132246);
        this.A05 = AbstractC44814L6t.A0V();
        this.A06 = (N6G) AbstractC272018e.A05(132151);
        this.A04 = AbstractC44814L6t.A0H();
        CardFormParams cardFormParams = (CardFormParams) getIntent().getParcelableExtra("card_form_params");
        this.A00 = cardFormParams;
        this.A05.A05(this, cardFormParams.AeC().cardFormStyleParams.paymentsDecoratorParams.paymentsTitleBarStyle);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void finish() {
        AbstractC08940Hq.A01(this);
        super.finish();
        CardFormParams cardFormParams = this.A00;
        if (cardFormParams != null) {
            NOF.A01(this, cardFormParams.AeC().cardFormStyleParams.paymentsDecoratorParams.paymentsDecoratorAnimation);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        AbstractC44815L6u.A15(BH4(), "card_form_fragment");
        AbstractC1072652a.A00(this);
        super.onBackPressed();
    }
}
