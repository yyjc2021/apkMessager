package com.facebook.payments.shipping.form;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.legacynavbar.LegacyNavigationBar;
import com.facebook.payments.p093ui.PaymentsFragmentHeaderView;
import com.facebook.payments.p093ui.ctabutton.SingleTextCtaButtonView;
import com.facebook.payments.p093ui.titlebar.PaymentsTitleBarViewStub;
import com.facebook.payments.shipping.model.ShippingCommonParams;
import com.facebook.payments.shipping.model.ShippingParams;
import com.facebook.payments.shipping.model.ShippingStyle;
import com.facebook.widget.titlebar.TitleBarButtonSpec;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC08940Hq;
import p000X.AbstractC165617oR;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC272018e;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44814L6t;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C18N;
import p000X.C47820Mon;
import p000X.C47821Moo;
import p000X.C48632NDi;
import p000X.C48719NNc;
import p000X.DW7;
import p000X.EnumC41571rt;
import p000X.HU6;
import p000X.InterfaceC44341Kv2;
import p000X.InterfaceC44536KyI;
import p000X.InterfaceC876245z;
import p000X.JUQ;
import p000X.JXM;
import p000X.LTG;
import p000X.NOF;
import p000X.O11;
import p000X.ViewOnClickListenerC48815NbS;

/* loaded from: classes9.dex */
public class ShippingAddressActivity extends FbFragmentActivity {
    public C0M4 A00;
    public C48632NDi A01;
    public LTG A02;
    public ShippingParams A03;
    public SingleTextCtaButtonView A04;
    public LegacyNavigationBar A05;
    public NOF A06;
    public HU6 A07;
    public final JUQ A08;
    public final InterfaceC44536KyI A09;

    public ShippingAddressActivity() {
        TitleBarButtonSpec titleBarButtonSpec = TitleBarButtonSpec.A0Q;
        JUQ juq = new JUQ();
        juq.A00 = 2;
        juq.A08 = false;
        this.A08 = juq;
        this.A09 = new DW7(this, 10);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    public void A2d(Fragment fragment) {
        super.A2d(fragment);
        if (fragment instanceof LTG) {
            LTG ltg = (LTG) fragment;
            this.A02 = ltg;
            ltg.A09 = new C47820Mon(this);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        this.A01.A03 = null;
        this.A05 = null;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e071d);
        if (((ShippingCommonParams) this.A03).shippingStyle == ShippingStyle.TXN_HUB) {
            LegacyNavigationBar legacyNavigationBar = (LegacyNavigationBar) A2h().B3W(R.id._name_removed__res_0x7f0b171c);
            this.A05 = legacyNavigationBar;
            if (legacyNavigationBar != null) {
                legacyNavigationBar.setVisibility(0);
                LegacyNavigationBar legacyNavigationBar2 = this.A05;
                legacyNavigationBar2.A0F();
                legacyNavigationBar2.A0H();
                legacyNavigationBar2.CwY(ViewOnClickListenerC48815NbS.A00(this, 40));
                JUQ juq = this.A08;
                juq.A07 = getResources().getString(2132033106);
                LegacyNavigationBar legacyNavigationBar3 = this.A05;
                if (legacyNavigationBar3 != null) {
                    legacyNavigationBar3.Cwm(ImmutableList.m411of((Object) new TitleBarButtonSpec(juq)));
                    LegacyNavigationBar legacyNavigationBar4 = this.A05;
                    InterfaceC44341Kv2 interfaceC44341Kv2 = new InterfaceC44341Kv2() { // from class: X.O0W
                        @Override // p000X.InterfaceC44341Kv2
                        public final void BnS() {
                            this.A00.A02.A1X();
                        }
                    };
                    JXM jxm = legacyNavigationBar4.A03;
                    if (jxm != null) {
                        jxm.A03 = interfaceC44341Kv2;
                    }
                }
            }
        } else {
            ViewGroup viewGroup = (ViewGroup) A2e(R.id._name_removed__res_0x7f0b0581);
            PaymentsTitleBarViewStub paymentsTitleBarViewStub = (PaymentsTitleBarViewStub) A2e(R.id._name_removed__res_0x7f0b171f);
            paymentsTitleBarViewStub.setVisibility(0);
            C48632NDi c48632NDi = this.A01;
            c48632NDi.A00 = new C47821Moo(this);
            A2g();
            ShippingParams shippingParams = this.A03;
            c48632NDi.A01 = shippingParams;
            c48632NDi.A02 = paymentsTitleBarViewStub;
            AbstractC44814L6t.A18(viewGroup, ((ShippingCommonParams) shippingParams).paymentsDecoratorParams, paymentsTitleBarViewStub, new O11(c48632NDi, 6));
            c48632NDi.A03 = c48632NDi.A02.A06;
            C48632NDi.A00(c48632NDi);
        }
        ((LegacyNavigationBar) A2e(R.id._name_removed__res_0x7f0b171c)).A06 = true;
        if (bundle == null) {
            C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
            ShippingParams shippingParams2 = this.A03;
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("extra_shipping_address_params", shippingParams2);
            LTG ltg = new LTG();
            ltg.setArguments(bundleA0G);
            c0a7A0F.A0T(ltg, "shipping_fragment_tag", R.id._name_removed__res_0x7f0b08f5);
            c0a7A0F.A06();
        }
        if (((ShippingCommonParams) this.A03).shippingStyle == ShippingStyle.SIMPLE_V2) {
            View viewA2e = A2e(R.id._name_removed__res_0x7f0b08d8);
            SingleTextCtaButtonView singleTextCtaButtonView = (SingleTextCtaButtonView) A2e(R.id._name_removed__res_0x7f0b0057);
            this.A04 = singleTextCtaButtonView;
            Drawable drawable = singleTextCtaButtonView.getContext().getDrawable(C01903.payments_button_enabled_green_background);
            if (drawable != null) {
                singleTextCtaButtonView.setBackground(drawable);
            }
            this.A04.A05(getResources().getString(2132033106));
            ViewOnClickListenerC48815NbS.A01(this.A04, this, 39);
            viewA2e.setVisibility(0);
            C48719NNc c48719NNcA1C = AbstractC44810L6p.A0H(this.A00).A1C(this);
            ShapeDrawable shapeDrawable = new ShapeDrawable();
            shapeDrawable.getPaint().setColor(C48719NNc.A03(c48719NNcA1C) ? C48719NNc.A00(c48719NNcA1C).AlR() : AbstractC22353AkE.A03(c48719NNcA1C.A00, EnumC41571rt.A23));
            ShapeDrawable shapeDrawable2 = new ShapeDrawable();
            shapeDrawable2.getPaint().setColor(c48719NNcA1C.A0A());
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable, shapeDrawable2});
            layerDrawable.setLayerInset(1, 0, 1, 0, 0);
            viewA2e.setBackground(layerDrawable);
            PaymentsFragmentHeaderView paymentsFragmentHeaderView = (PaymentsFragmentHeaderView) A2e(R.id._name_removed__res_0x7f0b09bc);
            paymentsFragmentHeaderView.A00.setText(paymentsFragmentHeaderView.getResources().getString(((ShippingCommonParams) this.A03).mailingAddress == null ? 2132033095 : 2132033104));
            paymentsFragmentHeaderView.setVisibility(0);
            this.A07 = new HU6(A2e(R.id._name_removed__res_0x7f0b0581), false);
        }
        NOF.A02(this, ((ShippingCommonParams) this.A03).paymentsDecoratorParams.paymentsDecoratorAnimation);
        Window window = getWindow();
        if (window != null) {
            int iA0A = AbstractC44810L6p.A0H(this.A00).A1C(this).A0A();
            AbstractC44811L6q.A0w(window, iA0A);
            AbstractC165617oR.A11(window.getDecorView(), iA0A);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A34(Bundle bundle) {
        super.A34(bundle);
        this.A01 = (C48632NDi) AbstractC272018e.A05(132243);
        this.A06 = AbstractC44814L6t.A0V();
        this.A00 = AbstractC44814L6t.A0H();
        ShippingParams shippingParams = (ShippingParams) AbstractC22356AkH.A0B(this).getParcelable("extra_shipping_address_params");
        this.A03 = shippingParams;
        this.A06.A05(this, ((ShippingCommonParams) shippingParams).paymentsDecoratorParams.paymentsTitleBarStyle);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void finish() {
        AbstractC08940Hq.A01(this);
        super.finish();
        ShippingParams shippingParams = this.A03;
        if (shippingParams != null) {
            NOF.A01(this, ((ShippingCommonParams) shippingParams).paymentsDecoratorParams.paymentsDecoratorAnimation);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        LifecycleOwner lifecycleOwnerA0a = BH4().A0a("shipping_fragment_tag");
        if (lifecycleOwnerA0a == null || !(lifecycleOwnerA0a instanceof InterfaceC876245z)) {
            return;
        }
        ((InterfaceC876245z) lifecycleOwnerA0a).Bqr();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        int iA00 = C0DX.A00(1736617270);
        super.onPause();
        HU6 hu6 = this.A07;
        if (hu6 != null) {
            hu6.A05(this.A09);
        }
        C0DX.A07(875398952, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(-226214102);
        super.onResume();
        HU6 hu6 = this.A07;
        if (hu6 != null) {
            hu6.A04(this.A09);
        }
        C0DX.A07(1744471741, iA00);
    }
}
