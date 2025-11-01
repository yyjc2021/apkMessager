package com.facebook.payments.p2p.messenger.core.prefs.method.verification;

import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.auth.model.NuxFollowUpAction;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.dialog.PaymentsConfirmDialogFragment;
import com.facebook.payments.p2p.messenger.core.share.PaymentEligibleShareExtras;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.style.layers.Property;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22357AkI;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44814L6t;
import p000X.AbstractC76793hO;
import p000X.AbstractC85763z2;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C0A7;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C183928l4;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C1E6;
import p000X.C1EO;
import p000X.C1ER;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C2AA;
import p000X.C2AH;
import p000X.C45067LNk;
import p000X.C45075LNs;
import p000X.C47955Mr6;
import p000X.C48184MvV;
import p000X.C48388N2b;
import p000X.C49733Nvr;
import p000X.ECF;
import p000X.ECK;
import p000X.HQK;
import p000X.L7T;
import p000X.LBG;
import p000X.LFk;
import p000X.MH2;
import p000X.NjN;
import p000X.NvK;

/* loaded from: classes9.dex */
public final class PaymentMethodVerificationHostActivity extends FbFragmentActivity {
    public FrameLayout A00;
    public ProgressBar A01;
    public FbUserSession A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public NuxFollowUpAction A06;
    public PaymentEligibleShareExtras A07;
    public ImmutableList A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public final C0M4 A0F = AbstractC36439HSu.A0Q();
    public final C0M4 A0D = AbstractC93744aC.A0G();
    public final C0M4 A0C = C271818c.A00(66545);
    public final C0M4 A0E = C271818c.A00(131448);
    public final HQK A0G = new NvK(this, 0);
    public final HQK A0H = new NvK(this, 1);
    public final HQK A0I = new NvK(this, 2);
    public final HQK A0K = new NvK(this, 3);
    public final HQK A0J = new NvK(this, 4);

    public static Intent A1A(PaymentMethodVerificationHostActivity paymentMethodVerificationHostActivity) {
        if (paymentMethodVerificationHostActivity.A07 == null) {
            return null;
        }
        Intent intentA08 = AnonymousClass001.A08("com.facebook.orca.notify.SECURE_VIEW");
        AbstractC44814L6t.A11(intentA08, "fb-messenger://share");
        intentA08.putExtra("ShareType", "ShareType.paymentEligible");
        intentA08.putExtra("trigger", "payment_eligible");
        intentA08.putExtra("max_recipients", paymentMethodVerificationHostActivity.A07.A01);
        intentA08.putExtra("share_caption", paymentMethodVerificationHostActivity.A07.A06);
        intentA08.putExtra(AbstractC76793hO.A00(17), paymentMethodVerificationHostActivity.A07.A05);
        intentA08.putExtra("parcelable_share_extras", paymentMethodVerificationHostActivity.A07);
        return intentA08;
    }

    public static void A1B(PaymentMethodVerificationHostActivity paymentMethodVerificationHostActivity) {
        C49733Nvr c49733Nvr = new C49733Nvr(paymentMethodVerificationHostActivity, 1);
        ImmutableList.m410of();
        ImmutableList immutableList = paymentMethodVerificationHostActivity.A08;
        LBG lbg = (LBG) paymentMethodVerificationHostActivity.getIntent().getSerializableExtra("payment_flow_type");
        paymentMethodVerificationHostActivity.getIntent().getStringExtra("sender_name");
        String stringExtra = paymentMethodVerificationHostActivity.getIntent().getStringExtra("transaction_id");
        MH2 mh2 = (MH2) paymentMethodVerificationHostActivity.getIntent().getSerializableExtra("launch_mode");
        PaymentEligibleShareExtras paymentEligibleShareExtras = paymentMethodVerificationHostActivity.A07;
        if (paymentEligibleShareExtras != null) {
            if ("adcampaign".equals(paymentEligibleShareExtras.A05)) {
                paymentMethodVerificationHostActivity.getResources().getString(2132030148);
                paymentMethodVerificationHostActivity.getResources().getString(2132030149);
            }
            C45067LNk c45067LNkA00 = C45067LNk.A00(AbstractC44810L6p.A09(paymentMethodVerificationHostActivity.A05));
            C45075LNs c45075LNsA05 = C45075LNs.A05("p2p_incentives_initiate_add_card", "p2p_incentives");
            c45075LNsA05.A0E("campaign_name", paymentMethodVerificationHostActivity.A07.A04);
            c45075LNsA05.A0E(Property.SYMBOL_Z_ORDER_SOURCE, paymentMethodVerificationHostActivity.A07.A05);
            c45067LNkA00.A03(c45075LNsA05);
        }
        C48388N2b c48388N2b = (C48388N2b) paymentMethodVerificationHostActivity.A0A.get();
        FbUserSession fbUserSession = paymentMethodVerificationHostActivity.A02;
        AnonymousClass066.A00(fbUserSession);
        c48388N2b.A02(fbUserSession, c49733Nvr, new C48184MvV(null, null, lbg, null, mh2, immutableList, stringExtra, false));
    }

    public static void A1C(PaymentMethodVerificationHostActivity paymentMethodVerificationHostActivity) {
        if (paymentMethodVerificationHostActivity.A07 != null) {
            C45067LNk c45067LNkA00 = C45067LNk.A00(AbstractC44810L6p.A09(paymentMethodVerificationHostActivity.A05));
            C45075LNs c45075LNsA05 = C45075LNs.A05("p2p_incentives_cancel_pressed", "p2p_incentives");
            c45075LNsA05.A0E("campaign_name", paymentMethodVerificationHostActivity.A07.A04);
            c45067LNkA00.A03(c45075LNsA05);
        }
    }

    public static void A1D(PaymentMethodVerificationHostActivity paymentMethodVerificationHostActivity) {
        if (paymentMethodVerificationHostActivity.A07 != null) {
            C45067LNk c45067LNkA00 = C45067LNk.A00(AbstractC44810L6p.A09(paymentMethodVerificationHostActivity.A05));
            C45075LNs c45075LNsA05 = C45075LNs.A05("p2p_incentives_initiate_picker", "p2p_incentives");
            c45075LNsA05.A0E("campaign_name", paymentMethodVerificationHostActivity.A07.A04);
            c45075LNsA05.A0E(Property.SYMBOL_Z_ORDER_SOURCE, paymentMethodVerificationHostActivity.A07.A05);
            c45067LNkA00.A03(c45075LNsA05);
        }
    }

    public static void A1E(PaymentMethodVerificationHostActivity paymentMethodVerificationHostActivity) {
        if (!paymentMethodVerificationHostActivity.A06.A03) {
            A1F(paymentMethodVerificationHostActivity);
            return;
        }
        PaymentsConfirmDialogFragment paymentsConfirmDialogFragmentA06 = PaymentsConfirmDialogFragment.A06(paymentMethodVerificationHostActivity.getString(2132029416), paymentMethodVerificationHostActivity.getString(2132029414), paymentMethodVerificationHostActivity.getString(2132029412), paymentMethodVerificationHostActivity.getString(2132021611));
        paymentsConfirmDialogFragmentA06.A00 = paymentMethodVerificationHostActivity.A0H;
        paymentsConfirmDialogFragmentA06.A0x(paymentMethodVerificationHostActivity.BH4(), "create_pin_confirm_dialog");
    }

    public static void A1F(PaymentMethodVerificationHostActivity paymentMethodVerificationHostActivity) {
        PaymentEligibleShareExtras paymentEligibleShareExtras;
        if (paymentMethodVerificationHostActivity.getIntent().getSerializableExtra("payment_flow_type") == LBG.A0O) {
            PaymentEligibleShareExtras paymentEligibleShareExtras2 = paymentMethodVerificationHostActivity.A07;
            if (paymentEligibleShareExtras2 != null) {
                PaymentsConfirmDialogFragment paymentsConfirmDialogFragmentA06 = PaymentsConfirmDialogFragment.A06(C18O.A0f(paymentMethodVerificationHostActivity, ((C183928l4) paymentMethodVerificationHostActivity.A0C.get()).A01(new CurrencyAmount(paymentEligibleShareExtras2.A03.mCurrency, r1.mAmountWithOffset), C0RG.A0C), 2132030238), paymentMethodVerificationHostActivity.getString(2132030236), paymentMethodVerificationHostActivity.getString(2132021612), paymentMethodVerificationHostActivity.getString(2132030237));
                paymentsConfirmDialogFragmentA06.A00 = paymentMethodVerificationHostActivity.A0J;
                paymentsConfirmDialogFragmentA06.A0x(paymentMethodVerificationHostActivity.BH4(), "sender_incentives_redeemed_dialog");
                return;
            }
        } else if (paymentMethodVerificationHostActivity.getIntent().getSerializableExtra("payment_flow_type") == LBG.A08 && ((paymentEligibleShareExtras = paymentMethodVerificationHostActivity.A07) == null || 2 != paymentEligibleShareExtras.A00)) {
            PaymentsConfirmDialogFragment paymentsConfirmDialogFragmentA062 = PaymentsConfirmDialogFragment.A06(paymentMethodVerificationHostActivity.getString(2132030183), C18O.A0f(paymentMethodVerificationHostActivity, Integer.valueOf(paymentMethodVerificationHostActivity.A07.A01), 2132030182), paymentMethodVerificationHostActivity.getString(2132030184), paymentMethodVerificationHostActivity.getString(2132023211));
            paymentsConfirmDialogFragmentA062.A00 = paymentMethodVerificationHostActivity.A0I;
            C0A7 c0a7A0F = AbstractC22357AkI.A0F(paymentMethodVerificationHostActivity);
            c0a7A0F.A0R(paymentsConfirmDialogFragmentA062, "incentives_confirm_dialog");
            c0a7A0F.A07();
            return;
        }
        AbstractC44814L6t.A1B(paymentMethodVerificationHostActivity);
    }

    public static void A1G(PaymentMethodVerificationHostActivity paymentMethodVerificationHostActivity) {
        PaymentEligibleShareExtras paymentEligibleShareExtras = paymentMethodVerificationHostActivity.A07;
        if (paymentEligibleShareExtras == null || paymentEligibleShareExtras.A00 != 2) {
            A1B(paymentMethodVerificationHostActivity);
            return;
        }
        Intent intentA1A = A1A(paymentMethodVerificationHostActivity);
        A1D(paymentMethodVerificationHostActivity);
        AbstractC44812L6r.A0o(paymentMethodVerificationHostActivity.A0F).A0A(paymentMethodVerificationHostActivity, intentA1A, 1003);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        ListenableFuture listenableFutureA00;
        super.A31(bundle);
        this.A02 = AbstractC36438HSt.A0Z(this);
        setContentView(C01932._name_removed__res_0x7f1e0613);
        setRequestedOrientation(1);
        if (bundle != null) {
            this.A06 = (NuxFollowUpAction) bundle.getParcelable("nux_follow_up_action");
            PaymentsConfirmDialogFragment paymentsConfirmDialogFragment = (PaymentsConfirmDialogFragment) BH4().A0a("card_added_confirm_dialog");
            if (paymentsConfirmDialogFragment != null) {
                paymentsConfirmDialogFragment.A00 = this.A0G;
            }
            PaymentsConfirmDialogFragment paymentsConfirmDialogFragment2 = (PaymentsConfirmDialogFragment) BH4().A0a("create_pin_confirm_dialog");
            if (paymentsConfirmDialogFragment2 != null) {
                paymentsConfirmDialogFragment2.A00 = this.A0H;
            }
            PaymentsConfirmDialogFragment paymentsConfirmDialogFragment3 = (PaymentsConfirmDialogFragment) BH4().A0a("incentives_confirm_dialog");
            if (paymentsConfirmDialogFragment3 != null) {
                paymentsConfirmDialogFragment3.A00 = this.A0I;
            }
            PaymentsConfirmDialogFragment paymentsConfirmDialogFragment4 = (PaymentsConfirmDialogFragment) BH4().A0a("setup_incentives_redeem_dialog");
            if (paymentsConfirmDialogFragment4 != null) {
                paymentsConfirmDialogFragment4.A00 = this.A0K;
                return;
            }
            return;
        }
        this.A00 = (FrameLayout) A2e(R.id._name_removed__res_0x7f0b181d);
        this.A01 = (ProgressBar) A2e(R.id._name_removed__res_0x7f0b181e);
        this.A00.setAlpha(0.0f);
        this.A07 = (PaymentEligibleShareExtras) getIntent().getParcelableExtra("parcelable_share_extras");
        this.A01.setVisibility(0);
        this.A00.setAlpha(0.2f);
        this.A08 = ImmutableList.m410of();
        C47955Mr6 c47955Mr6 = (C47955Mr6) this.A09.get();
        FbUserSession fbUserSession = this.A02;
        if (!AbstractC85763z2.A02(c47955Mr6.A00)) {
            NjN njN = c47955Mr6.A01;
            if (AbstractC85763z2.A02(njN.A01)) {
                listenableFutureA00 = njN.A01;
            } else {
                listenableFutureA00 = L7T.A00(C1ER.A00(C1EO.A01(C18N.A0G(), fbUserSession, AbstractC93744aC.A0C(njN), njN.A09, C18M.A00(1312), 0, 1602541398), true), njN, 33);
                njN.A01 = listenableFutureA00;
            }
            c47955Mr6.A00 = listenableFutureA00;
        }
        C2AH c2ahA01 = C2AA.A01(new L7T(c47955Mr6, 49), c47955Mr6.A00);
        C1E6.A0C(this.A0B, LFk.A00(this, 38), c2ahA01);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
        this.A05 = AbstractC44811L6q.A0E();
        this.A0A = AbstractC22352AkD.A0J(this, 132049);
        this.A0B = ECK.A0N();
        this.A04 = AbstractC22352AkD.A0J(this, 132091);
        this.A03 = C271918d.A00(65545);
        this.A09 = ECF.A0U(this, 132075);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        PaymentEligibleShareExtras paymentEligibleShareExtras;
        switch (i) {
            case SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE /* 1000 */:
            case 1001:
                C48388N2b c48388N2b = (C48388N2b) this.A0A.get();
                FbUserSession fbUserSession = this.A02;
                AnonymousClass066.A00(fbUserSession);
                c48388N2b.A01(intent, fbUserSession, i, i2);
                break;
            case 1002:
                break;
            case 1003:
                if (i2 != -1 || (paymentEligibleShareExtras = this.A07) == null || paymentEligibleShareExtras.A00 == 0) {
                    setResult(-1);
                    finish();
                    return;
                } else {
                    PaymentsConfirmDialogFragment paymentsConfirmDialogFragmentA06 = PaymentsConfirmDialogFragment.A06(getString(2132030242), getString(2132030241), getString(2132030239), getString(2132030240));
                    paymentsConfirmDialogFragmentA06.A00 = this.A0K;
                    paymentsConfirmDialogFragmentA06.A0x(BH4(), "setup_incentives_redeem_dialog");
                    return;
                }
            default:
                super.onActivityResult(i, i2, intent);
                return;
        }
        A1F(this);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putParcelable("nux_follow_up_action", this.A06);
        super.onSaveInstanceState(bundle);
    }
}
