package com.facebook.payments.p2p.messenger.core.prefs;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.preference.Preference;
import android.preference.PreferenceCategory;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbpay.platforms.messenger.config.FBPayMessengerConfig;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.auth.pin.model.PaymentPin;
import com.facebook.payments.auth.settings.PaymentPinSettingsActivity;
import com.facebook.payments.auth.settings.PaymentPinSettingsParams;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.logging.PaymentsFlowName;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.reflect.InvocationTargetException;
import p000X.AbstractC22356AkH;
import p000X.AbstractC272018e;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass066;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C18N;
import p000X.C1Dq;
import p000X.C271818c;
import p000X.C28251Dj;
import p000X.C46956MYa;
import p000X.C46974MYt;
import p000X.C47942Mqt;
import p000X.C48205Mvu;
import p000X.C48277MyU;
import p000X.C48773Nai;
import p000X.C4EB;
import p000X.ECF;
import p000X.EnumC46577MGe;
import p000X.InterfaceC50557OYl;
import p000X.LAW;
import p000X.LT4;
import p000X.MWZ;
import p000X.NDK;
import p000X.NOr;
import p000X.NjG;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class SecurityMessengerPayPreferences extends LT4 implements InterfaceC50557OYl {
    public PreferenceCategory A00;
    public FbUserSession A01;
    public C4EB A02;
    public C28251Dj A03;
    public C48277MyU A04;
    public C47942Mqt A06;
    public NOr A07;
    public PaymentsLoggingSessionData A08;
    public final C0M4 A0A = ECF.A0V(this, 132012);
    public final NjG A0B = AbstractC44812L6r.A0i();
    public final C0M4 A09 = C271818c.A00(132011);
    public boolean A05 = false;

    @Override // p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A01 = AbstractC44815L6u.A0B(this);
        this.A06 = (C47942Mqt) AbstractC272018e.A05(131836);
        this.A07 = AbstractC44814L6t.A0W();
        this.A03 = (C28251Dj) AbstractC22356AkH.A0l(this, 66847);
        ((FBPayMessengerConfig) this.A09.get()).A01();
        this.A05 = ((C46974MYt) this.A0A.get()).A01();
        this.A08 = bundle == null ? NDK.A00(PaymentsFlowName.PAYMENT_SETTINGS) : (PaymentsLoggingSessionData) bundle.getParcelable("payments_logging_session_datra");
        PreferenceCategory preferenceCategoryA0K = LT4.A0K(this);
        this.A00 = preferenceCategoryA0K;
        preferenceCategoryA0K.setLayoutResource(C01932._name_removed__res_0x7f1e065f);
        this.A00.setTitle(2132032962);
        this.A02 = AbstractC93734aB.A0N(new C1Dq(this.A03), new LAW(this, 14), "com.facebook.payments.auth.ACTION_PIN_UPDATED");
    }

    @Override // p000X.InterfaceC50557OYl
    public Preference B6q() {
        return this.A00;
    }

    @Override // p000X.InterfaceC50557OYl
    public boolean BaB() {
        return true;
    }

    @Override // p000X.InterfaceC50557OYl
    public ListenableFuture Bdq() {
        NjG njG = this.A0B;
        FbUserSession fbUserSession = this.A01;
        AnonymousClass066.A00(fbUserSession);
        return njG.A01(fbUserSession);
    }

    @Override // p000X.InterfaceC50557OYl
    public /* bridge */ /* synthetic */ void CCS(Object obj) {
        Intent intentA0E;
        PaymentPin paymentPin = (PaymentPin) obj;
        if (paymentPin == null) {
            paymentPin = PaymentPin.A00;
        }
        this.A00.removeAll();
        Preference preferenceA0J = LT4.A0J(this);
        preferenceA0J.setTitle(this.A05 ? 2132030229 : 2132030228);
        this.A00.addPreference(preferenceA0J);
        Context contextA04 = AbstractC44810L6p.A04(this, this.A01);
        if (AbstractC44811L6q.A1X(paymentPin) || NOr.A01()) {
            PaymentsDecoratorParams paymentsDecoratorParamsA01 = PaymentsDecoratorParams.A01();
            boolean zA1X = AbstractC44811L6q.A1X(paymentPin);
            Preconditions.checkNotNull(contextA04);
            PaymentPinSettingsParams paymentPinSettingsParams = new PaymentPinSettingsParams();
            Preconditions.checkNotNull(paymentsDecoratorParamsA01);
            paymentPinSettingsParams.A01 = paymentsDecoratorParamsA01;
            paymentPinSettingsParams.A00 = null;
            paymentPinSettingsParams.A02 = zA1X;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AnonymousClass066.A00(contextA04);
            intentA0E = C18N.A0E(contextA04, PaymentPinSettingsActivity.class);
            intentA0E.putExtra("payment_pin_settings_params", paymentPinSettingsParams);
        } else {
            intentA0E = AbstractC44812L6r.A08(contextA04, new C48205Mvu(EnumC46577MGe.A02));
        }
        C48773Nai.A01(preferenceA0J, intentA0E, this, 7);
        preferenceA0J.setSummary(2132022704);
    }

    @Override // p000X.InterfaceC50557OYl
    public void CJY(C46956MYa c46956MYa) {
    }

    @Override // p000X.InterfaceC50557OYl
    public void D0q(C48277MyU c48277MyU) {
        this.A04 = c48277MyU;
    }

    @Override // p000X.InterfaceC50557OYl
    public void D2h(MWZ mwz) {
    }

    @Override // p000X.LT4, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (i != 4) {
            super.onActivityResult(i, i2, intent);
        } else {
            PaymentsPreferenceActivity.A05(this.A04.A00);
        }
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onDestroy() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iA02 = C0DX.A02(-1973619740);
        super.onDestroy();
        this.A02.DGl();
        C0DX.A08(-1337548374, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-773772501);
        super.onResume();
        this.A02.Cm1();
        C0DX.A08(-1638203247, iA02);
    }

    @Override // p000X.LT4, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) throws NoSuchMethodException, SecurityException {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("payments_logging_session_datra", this.A08);
    }
}
