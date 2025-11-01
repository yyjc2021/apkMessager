package com.facebook.payments.auth.pin.newpinv2;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.auth.pin.newpin.PaymentPinParams;
import com.google.common.base.Preconditions;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22357AkI;
import p000X.AbstractC272018e;
import p000X.AbstractC36438HSt;
import p000X.AbstractC76803hP;
import p000X.AnonymousClass066;
import p000X.C06D;
import p000X.C0A7;
import p000X.C0X0;
import p000X.C18N;
import p000X.C48272MyP;
import p000X.C95914eP;
import p000X.ECF;
import p000X.InterfaceC12750aj;
import p000X.LTY;
import p000X.N3L;
import p000X.NOF;
import p000X.OVB;

/* loaded from: classes9.dex */
public class PaymentPinV2Activity extends FbFragmentActivity implements OVB {
    public PaymentPinParams A00;
    public boolean A01;
    public boolean A02;
    public FbUserSession A03;
    public LTY A04;
    public Integer A05;
    public final C48272MyP A06 = new C48272MyP(this);

    public static Intent A1A(Context context, PaymentPinParams paymentPinParams) {
        AnonymousClass066.A00(context);
        Intent intentA0E = C18N.A0E(context, PaymentPinV2Activity.class);
        intentA0E.putExtra("payment_pin_params", paymentPinParams);
        return intentA0E;
    }

    public static void A1B(PaymentPinParams paymentPinParams, PaymentPinV2Activity paymentPinV2Activity, String str) {
        if (paymentPinV2Activity.BH4().A0a(str) == null) {
            C0A7 c0a7A0F = AbstractC22357AkI.A0F(paymentPinV2Activity);
            Preconditions.checkNotNull(paymentPinParams);
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("payment_pin_params", paymentPinParams);
            LTY lty = new LTY();
            lty.setArguments(bundleA0G);
            c0a7A0F.A0T(lty, str, R.id._name_removed__res_0x7f0b08f5);
            c0a7A0F.A06();
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    public void A2d(Fragment fragment) {
        super.A2d(fragment);
        if (fragment instanceof LTY) {
            LTY lty = (LTY) fragment;
            this.A04 = lty;
            lty.A08 = this.A06;
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A03 = AbstractC36438HSt.A0Z(this);
        setContentView(C01932._name_removed__res_0x7f1e0049);
        if (bundle == null) {
            PaymentPinParams paymentPinParams = this.A00;
            String str = paymentPinParams.A0C;
            if ("CSC".equalsIgnoreCase(str) || "PAYPAL_ACCESS_TOKEN".equalsIgnoreCase(str)) {
                C0X0 c0x0BH4 = BH4();
                if (c0x0BH4.A0a("PAYMENT_CVV_FRAGMENT_TAG") == null) {
                    N3L n3lA09 = C95914eP.A09();
                    Bundle bundle2 = this.A00.A03;
                    InterfaceC12750aj interfaceC12750aj = n3lA09.A08.A00;
                    C06D.A02(interfaceC12750aj);
                    Fragment fragment = (Fragment) interfaceC12750aj.get();
                    Bundle bundleA0G = C18N.A0G();
                    if (bundle2 != null) {
                        bundleA0G.putBundle("CHILD_FRAGMENT_BUNDLE", bundle2);
                    }
                    bundleA0G.putString("CHILD_FRAGMENT_IDENTIFIER", "PIN_RESET_BY_CVV_PAYPAL");
                    fragment.setArguments(bundleA0G);
                    fragment.setTargetFragment(null, 10);
                    C0A7 c0a7A0F = ECF.A0F(c0x0BH4);
                    c0a7A0F.A0T(fragment, "PAYMENT_CVV_FRAGMENT_TAG", R.id._name_removed__res_0x7f0b08f5);
                    c0a7A0F.A06();
                }
            } else {
                A1B(paymentPinParams, this, "payment_pin_fragment");
            }
        } else {
            this.A02 = bundle.getBoolean("EXTRA_IS_PIN_LOCKED");
            this.A01 = bundle.getBoolean("SAVE_IS_BIOS_ASKED");
        }
        NOF.A02(this, this.A00.A08.paymentsDecoratorAnimation);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A34(Bundle bundle) {
        super.A34(bundle);
        this.A05 = (Integer) AbstractC272018e.A05(100730);
        this.A00 = (PaymentPinParams) getIntent().getParcelableExtra("payment_pin_params");
        Resources.Theme theme = getTheme();
        Integer num = this.A05;
        AnonymousClass066.A00(num);
        theme.applyStyle(num.intValue(), false);
    }

    @Override // p000X.OVB
    public boolean C6o(Bundle bundle, int i, boolean z) {
        if (i != 10) {
            return false;
        }
        if (!z) {
            PaymentPinV2Activity paymentPinV2Activity = this.A06.A00;
            paymentPinV2Activity.setResult(0);
            paymentPinV2Activity.finish();
            return true;
        }
        AnonymousClass066.A00(bundle);
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.putExtras(bundle);
        this.A06.A00(-1, intentA03);
        return true;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void finish() {
        AbstractC08940Hq.A01(this);
        super.finish();
        NOF.A01(this, this.A00.A08.paymentsDecoratorAnimation);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        LTY lty = this.A04;
        if (lty != null) {
            lty.Bqr();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (bundle != null) {
            bundle.putBoolean("SAVE_IS_BIOS_ASKED", this.A01);
            bundle.putBoolean("EXTRA_IS_PIN_LOCKED", this.A02);
        }
    }
}
