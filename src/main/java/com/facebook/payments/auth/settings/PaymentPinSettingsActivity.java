package com.facebook.payments.auth.settings;

import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.fbpay.platforms.messenger.config.FBPayMessengerConfig;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.p093ui.titlebar.PaymentsTitleBarViewStub;
import com.facebookpay.logging.FBPayLoggerData;
import java.util.HashSet;
import p000X.AbstractC08940Hq;
import p000X.AbstractC104534v3;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22357AkI;
import p000X.AbstractC36438HSt;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44814L6t;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C0A7;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C18N;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C46974MYt;
import p000X.C48685NKi;
import p000X.C95914eP;
import p000X.LT5;
import p000X.N2D;
import p000X.N2O;
import p000X.NOF;
import p000X.NOr;
import p000X.O11;

/* loaded from: classes9.dex */
public class PaymentPinSettingsActivity extends FbFragmentActivity {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public PaymentPinSettingsParams A05;
    public NOr A06;
    public NOF A07;
    public final C0M4 A08 = C271818c.A00(132011);

    public static void A1A(PaymentPinSettingsActivity paymentPinSettingsActivity) {
        PaymentsTitleBarViewStub paymentsTitleBarViewStub = (PaymentsTitleBarViewStub) paymentPinSettingsActivity.A2h().B3W(R.id._name_removed__res_0x7f0b171f);
        if (paymentsTitleBarViewStub != null) {
            PaymentsDecoratorParams paymentsDecoratorParams = paymentPinSettingsActivity.A05.A01;
            AnonymousClass066.A00(paymentPinSettingsActivity.A00);
            AbstractC44814L6t.A18((ViewGroup) paymentPinSettingsActivity.findViewById(R.id._name_removed__res_0x7f0b0191), paymentsDecoratorParams, paymentsTitleBarViewStub, new O11(paymentPinSettingsActivity, 1));
            paymentsTitleBarViewStub.A06.D5Y(((C46974MYt) AbstractC44810L6p.A0d(paymentPinSettingsActivity.A02)).A01() ? 2132030229 : 2132030228);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00cb  */
    @Override // com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A31(Bundle bundle) {
        C0A7 c0a7A0F;
        super.A31(bundle);
        this.A00 = AbstractC36438HSt.A0Z(this);
        setContentView(C01932._name_removed__res_0x7f1e0093);
        if (bundle == null) {
            AnonymousClass066.A00(this.A06);
            if (NOr.A01()) {
                N2D n2d = (N2D) AbstractC44810L6p.A0d(this.A03);
                FbUserSession fbUserSession = this.A00;
                AnonymousClass066.A00(fbUserSession);
                if (!C18N.A1W(C18N.A0Q(n2d.A00), C18N.A0S(N2D.A04, ((FbUserSessionImpl) fbUserSession).A00))) {
                    N2D n2d2 = (N2D) AbstractC44810L6p.A0d(this.A03);
                    FbUserSession fbUserSession2 = this.A00;
                    AnonymousClass066.A00(fbUserSession2);
                    if (n2d2.A01(fbUserSession2)) {
                        C46974MYt c46974MYt = (C46974MYt) AbstractC44810L6p.A0d(this.A02);
                        FbUserSession fbUserSession3 = this.A00;
                        AnonymousClass066.A00(fbUserSession3);
                        if (c46974MYt.A00(fbUserSession3, (N2O) AbstractC44810L6p.A0d(this.A04)) == C0RG.A0N) {
                            C48685NKi c48685NKi = (C48685NKi) AbstractC44810L6p.A0d(this.A01);
                            FbUserSession fbUserSession4 = this.A00;
                            AnonymousClass066.A00(fbUserSession4);
                            if (C48685NKi.A01(c48685NKi, fbUserSession4)) {
                                if (BH4().A0a("payment_pin_settings_fragment") == null) {
                                    PaymentPinSettingsParams paymentPinSettingsParams = this.A05;
                                    LT5 lt5 = new LT5();
                                    AnonymousClass066.A00(paymentPinSettingsParams);
                                    Bundle bundleA0G = C18N.A0G();
                                    bundleA0G.putParcelable("payment_pin_settings_params", paymentPinSettingsParams);
                                    lt5.setArguments(bundleA0G);
                                    c0a7A0F = AbstractC22357AkI.A0F(this);
                                    c0a7A0F.A0T(lt5, "payment_pin_settings_fragment", R.id._name_removed__res_0x7f0b08f6);
                                    c0a7A0F.A06();
                                }
                            }
                        }
                    }
                }
                A1A(this);
                HashSet hashSetA0x = AnonymousClass001.A0x();
                FBPayLoggerData fBPayLoggerData = new FBPayLoggerData(null, "PAYMENT_SETTINGS", AbstractC104534v3.A01(), null, AbstractC93764aE.A0e("sessionId", hashSetA0x, hashSetA0x));
                Bundle bundleA0G2 = C18N.A0G();
                bundleA0G2.putParcelable("logger_data", fBPayLoggerData);
                Fragment fragmentA00 = C95914eP.A09().A08.A00(bundleA0G2, "PIN_BIO_SETTINGS");
                c0a7A0F = AbstractC22357AkI.A0F(this);
                c0a7A0F.A0T(fragmentA00, "payment_pin_settings_fragment", R.id._name_removed__res_0x7f0b08f6);
                c0a7A0F.A06();
            } else if (BH4().A0a("payment_pin_settings_fragment") == null) {
            }
        }
        NOF.A02(this, this.A05.A01.paymentsDecoratorAnimation);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A34(Bundle bundle) {
        super.A34(bundle);
        this.A00 = AbstractC36438HSt.A0Z(this);
        this.A07 = AbstractC44814L6t.A0V();
        this.A06 = AbstractC44814L6t.A0W();
        this.A03 = AbstractC22352AkD.A0J(this, 131997);
        this.A04 = AbstractC22352AkD.A0J(this, 132013);
        this.A01 = C271918d.A00(132324);
        this.A02 = AbstractC22352AkD.A0J(this, 132012);
        ((FBPayMessengerConfig) this.A08.get()).A01();
        this.A05 = (PaymentPinSettingsParams) getIntent().getParcelableExtra("payment_pin_settings_params");
        NOF nof = this.A07;
        AnonymousClass066.A00(nof);
        nof.A05(this, this.A05.A01.paymentsTitleBarStyle);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void finish() {
        AbstractC08940Hq.A01(this);
        super.finish();
        NOF.A01(this, this.A05.A01.paymentsDecoratorAnimation);
    }
}
