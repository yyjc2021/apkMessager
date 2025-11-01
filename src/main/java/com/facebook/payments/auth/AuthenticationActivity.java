package com.facebook.payments.auth;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.reauth.ReauthActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.payments.auth.pin.newpin.PaymentPinParams;
import com.facebook.payments.auth.pin.newpinv2.PaymentPinV2Activity;
import com.facebook.payments.decorator.PaymentsDecoratorAnimation;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarStyle;
import com.fbpay.auth.models.AuthTicketType;
import com.google.common.base.Preconditions;
import java.security.KeyStoreException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC10200Or;
import p000X.AbstractC22352AkD;
import p000X.AbstractC272018e;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44813L6s;
import p000X.AbstractC44814L6t;
import p000X.AbstractC47144Md4;
import p000X.AbstractC47303Mfq;
import p000X.AbstractC47305Mfs;
import p000X.AbstractC47941Mqs;
import p000X.AbstractC76803hP;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C1C7;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C28231Dh;
import p000X.C46320Lwg;
import p000X.C46340Lx1;
import p000X.C46341Lx2;
import p000X.C46342Lx3;
import p000X.C46828MRt;
import p000X.C46974MYt;
import p000X.C47307Mfu;
import p000X.C48074MtB;
import p000X.C48315Mz9;
import p000X.C48685NKi;
import p000X.C48888Nck;
import p000X.C48897Nct;
import p000X.C49188Niv;
import p000X.C49678Ntn;
import p000X.C95914eP;
import p000X.EnumC46577MGe;
import p000X.L9u;
import p000X.LBf;
import p000X.LFk;
import p000X.MGQ;
import p000X.MPX;
import p000X.N2D;
import p000X.N2O;
import p000X.N3L;
import p000X.N6W;
import p000X.NG5;
import p000X.NLQ;
import p000X.NNO;
import p000X.NNb;
import p000X.NOF;
import p000X.NOr;
import p000X.O4L;
import p000X.OY7;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class AuthenticationActivity extends FbFragmentActivity {
    public C46828MRt A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public NNb A05;
    public AuthenticationParams A06;
    public C46974MYt A07;
    public N2D A08;
    public N2O A09;
    public NG5 A0A;
    public NOr A0B;
    public C0M4 A0D;
    public NOF A0E;
    public final C47307Mfu A0I = (C47307Mfu) C272118f.A01(131448);
    public final C48315Mz9 A0F = (C48315Mz9) C272118f.A01(132038);
    public boolean A0C = false;
    public final AtomicBoolean A0H = new AtomicBoolean();
    public final OY7 A0G = new C49678Ntn(this, 0);

    public static void A1A(AuthenticationActivity authenticationActivity) {
        if (!authenticationActivity.A0H.getAndSet(false)) {
            C18960nH.A0E("AuthenticationActivity", "authentication not in progress when finishing authentication!");
        }
        authenticationActivity.finish();
    }

    public static void A1B(AuthenticationActivity authenticationActivity, String str) {
        NOr nOr = authenticationActivity.A0B;
        AnonymousClass066.A00(authenticationActivity.A01);
        boolean zA06 = nOr.A06(str);
        C48315Mz9 c48315Mz9 = authenticationActivity.A0F;
        AbstractC47941Mqs c46340Lx1 = zA06 ? new C46340Lx1(MGQ.CLIENT_AUTH_TOKEN, str) : new C46341Lx2(MGQ.FINGERPRINT, str);
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.putExtra("auth_result_type", c46340Lx1.A00);
        intentA03.putExtra("auth_token_extra", c46340Lx1.A01);
        intentA03.setAction("com.facebook.payments.auth.ACTION_AUTH_COMPLETE");
        c48315Mz9.A01.Cur(intentA03);
        A1A(authenticationActivity);
    }

    public static void A1C(@AuthTicketType AuthenticationActivity authenticationActivity, String str) {
        Bundle bundle;
        List listSingletonList = Collections.singletonList("CHARGE");
        PaymentItemType paymentItemType = authenticationActivity.A06.A04;
        AnonymousClass066.A00(paymentItemType);
        String str2 = paymentItemType.mValue;
        PaymentsLoggingSessionData paymentsLoggingSessionData = authenticationActivity.A06.A03;
        AnonymousClass066.A00(paymentsLoggingSessionData);
        MPX mpxA01 = N6W.A01(str, str2, paymentsLoggingSessionData.sessionId, listSingletonList);
        N3L n3lA09 = C95914eP.A09();
        NNO nno = new NNO(NNO.A07, null, authenticationActivity, n3lA09, n3lA09.A0A);
        Bundle bundle2 = authenticationActivity.A06.A00;
        HashMap mapA0w = AnonymousClass001.A0w();
        if (bundle2 != null && (bundle = bundle2.getBundle("FBPAT_PTT_DATA_BUNDLE")) != null) {
            Iterator itA0z = AnonymousClass001.A0z(bundle);
            while (itA0z.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itA0z);
                mapA0w.put(strA0h, bundle.get(strA0h));
            }
        }
        MediatorLiveData mediatorLiveDataA02 = nno.A02(mpxA01, mapA0w, "CHARGE");
        mediatorLiveDataA02.observe(authenticationActivity, new C48897Nct((LiveData) mediatorLiveDataA02, (Observer) LBf.A00(authenticationActivity, 15), 18));
    }

    public static void A1D(AuthenticationActivity authenticationActivity, String str) {
        EnumC46577MGe enumC46577MGe = EnumC46577MGe.A08;
        PaymentsDecoratorAnimation paymentsDecoratorAnimation = PaymentsDecoratorAnimation.A01;
        new PaymentsDecoratorParams(paymentsDecoratorAnimation, null, null, null, null, null, false);
        AnonymousClass066.A00(authenticationActivity.A01);
        String strA00 = AbstractC47305Mfs.A00(authenticationActivity.getResources());
        PaymentsDecoratorParams paymentsDecoratorParams = new PaymentsDecoratorParams(paymentsDecoratorAnimation, PaymentsTitleBarStyle.A05, null, null, null, null, false);
        AuthenticationParams authenticationParams = authenticationActivity.A06;
        AbstractC10200Or.A06(authenticationActivity, PaymentPinV2Activity.A1A(authenticationActivity, new PaymentPinParams(authenticationParams.A00, enumC46577MGe, paymentsDecoratorParams, authenticationParams.A03, authenticationParams.A04, str, strA00, null, -1.0f)), 5001);
    }

    public static void A1E(AuthenticationActivity authenticationActivity, String str, int i) {
        float dimension = authenticationActivity.getResources().getDimension(C01882._name_removed__res_0x7f1900c6);
        EnumC46577MGe enumC46577MGe = EnumC46577MGe.A08;
        PaymentsDecoratorAnimation paymentsDecoratorAnimation = PaymentsDecoratorAnimation.A01;
        new PaymentsDecoratorParams(paymentsDecoratorAnimation, null, null, null, null, null, false);
        AnonymousClass066.A00(authenticationActivity.A01);
        String strA00 = AbstractC47305Mfs.A00(authenticationActivity.getResources());
        PaymentsDecoratorParams paymentsDecoratorParams = new PaymentsDecoratorParams(paymentsDecoratorAnimation, PaymentsTitleBarStyle.A05, null, null, null, null, false);
        AuthenticationParams authenticationParams = authenticationActivity.A06;
        AbstractC10200Or.A06(authenticationActivity, PaymentPinV2Activity.A1A(authenticationActivity, new PaymentPinParams(authenticationParams.A00, enumC46577MGe, paymentsDecoratorParams, authenticationParams.A03, authenticationParams.A04, "VERIFY_PIN_TO_PAY", strA00, str, dimension)), i);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        AbstractC36439HSu.A0b(this.A0D).A06("FETCH_PIN_API_REQUEST");
        this.A0A.A01();
        super.A2n();
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00e3  */
    @Override // com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A31(Bundle bundle) throws Resources.NotFoundException {
        Boolean boolA0g;
        String string;
        int i;
        Bundle bundle2;
        super.A31(bundle);
        this.A01 = AbstractC36438HSt.A0Z(this);
        if (bundle == null) {
            AuthenticationParams authenticationParams = this.A06;
            if (authenticationParams.A08) {
                AnonymousClass066.A00(authenticationParams.A07);
                C46828MRt c46828MRt = this.A00;
                AnonymousClass066.A00(c46828MRt);
                AnonymousClass066.A00(this.A01);
                String str = this.A06.A07;
                LFk lFkA00 = LFk.A00(this, 28);
                C49188Niv c49188Niv = c46828MRt.A00;
                L9u l9uA00 = L9u.A00(lFkA00, c46828MRt, 2);
                Context context = c49188Niv.A00;
                c49188Niv.A06 = l9uA00;
                Intent intentA0E = C18N.A0E(context, ReauthActivity.class);
                intentA0E.putExtra("message", str);
                AbstractC44814L6t.A10(intentA0E, context);
                return;
            }
            if (authenticationParams.A04 == null) {
                C18960nH.A0E("AuthenticationActivity", "PaymentItemType should not be null!!");
            }
            if (NOr.A01()) {
                N2D n2d = this.A08;
                FbUserSession fbUserSession = this.A01;
                AnonymousClass066.A00(fbUserSession);
                if (!C18N.A1W(C18N.A0Q(n2d.A00), C18N.A0S(N2D.A04, ((FbUserSessionImpl) fbUserSession).A00))) {
                    N2D n2d2 = this.A08;
                    FbUserSession fbUserSession2 = this.A01;
                    AnonymousClass066.A00(fbUserSession2);
                    if (n2d2.A01(fbUserSession2)) {
                        C46974MYt c46974MYt = this.A07;
                        FbUserSession fbUserSession3 = this.A01;
                        AnonymousClass066.A00(fbUserSession3);
                        if (c46974MYt.A00(fbUserSession3, this.A09) == C0RG.A0N) {
                            C48685NKi c48685NKi = (C48685NKi) AbstractC44810L6p.A0d(this.A02);
                            FbUserSession fbUserSession4 = this.A01;
                            AnonymousClass066.A00(fbUserSession4);
                            try {
                                if (C48685NKi.A01(c48685NKi, fbUserSession4)) {
                                    boolA0g = this.A06.A05;
                                    if (boolA0g == null) {
                                        boolA0g = C18N.A0g();
                                    }
                                    if (boolA0g.booleanValue()) {
                                        if (this.A0H.getAndSet(true)) {
                                            return;
                                        }
                                        C48315Mz9 c48315Mz9 = this.A0F;
                                        Intent intentA03 = AbstractC76803hP.A03();
                                        intentA03.setAction("com.facebook.payments.auth.ACTION_AUTH_BEGIN");
                                        c48315Mz9.A01.Cur(intentA03);
                                        if (this.A0C && NOr.A02()) {
                                            EnumC46577MGe enumC46577MGe = EnumC46577MGe.A07;
                                            PaymentsDecoratorAnimation paymentsDecoratorAnimation = PaymentsDecoratorAnimation.A01;
                                            new PaymentsDecoratorParams(paymentsDecoratorAnimation, null, null, null, null, null, false);
                                            PaymentsDecoratorParams paymentsDecoratorParams = new PaymentsDecoratorParams(paymentsDecoratorAnimation, PaymentsTitleBarStyle.A05, null, null, null, null, false);
                                            AuthenticationParams authenticationParams2 = this.A06;
                                            AbstractC10200Or.A06(this, PaymentPinV2Activity.A1A(this, new PaymentPinParams(authenticationParams2.A00, enumC46577MGe, paymentsDecoratorParams, authenticationParams2.A03, authenticationParams2.A04, "LOCKED_PIN_RECOVER_WITH_PASSWORD_TO_PAY", null, null, -1.0f)), 5001);
                                            return;
                                        }
                                        N2D n2d3 = this.A08;
                                        FbUserSession fbUserSession5 = this.A01;
                                        AnonymousClass066.A00(fbUserSession5);
                                        if (n2d3.A01(fbUserSession5)) {
                                            C46974MYt c46974MYt2 = this.A07;
                                            FbUserSession fbUserSession6 = this.A01;
                                            AnonymousClass066.A00(fbUserSession6);
                                            Integer numA00 = c46974MYt2.A00(fbUserSession6, this.A09);
                                            NNb nNb = this.A05;
                                            AnonymousClass066.A00(this.A01);
                                            nNb.A09(this.A06.A03, AbstractC47303Mfq.A00(numA00));
                                            int iIntValue = numA00.intValue();
                                            if (iIntValue == 0) {
                                                string = getResources().getString(2132030218);
                                                i = 5001;
                                            } else if (iIntValue != 1) {
                                                if (iIntValue != 2) {
                                                    N2O n2o = this.A09;
                                                    FbUserSession fbUserSession7 = this.A01;
                                                    AnonymousClass066.A00(fbUserSession7);
                                                    if (n2o.A01(fbUserSession7)) {
                                                        NLQ nlq = (NLQ) this.A04.get();
                                                        FbUserSession fbUserSession8 = this.A01;
                                                        AnonymousClass066.A00(fbUserSession8);
                                                        AuthenticationParams authenticationParams3 = this.A06;
                                                        OY7 oy7 = this.A0G;
                                                        nlq.A00 = this;
                                                        if (!NOr.A02() || (bundle2 = authenticationParams3.A01) == null) {
                                                            NLQ.A01(null, this, authenticationParams3, nlq, oy7, true);
                                                            return;
                                                        } else {
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            NLQ.A02(this, new C48888Nck(1, this, fbUserSession8, nlq, oy7, authenticationParams3), AbstractC47144Md4.A00(bundle2), nlq, authenticationParams3.A03);
                                                            return;
                                                        }
                                                    }
                                                }
                                                string = getResources().getString(2132030217);
                                                i = 5002;
                                            } else {
                                                N2D n2d4 = this.A08;
                                                FbUserSession fbUserSession9 = this.A01;
                                                AnonymousClass066.A00(fbUserSession9);
                                                n2d4.A00(fbUserSession9, false);
                                            }
                                            A1E(this, string, i);
                                            return;
                                        }
                                        A1D(this, "VERIFY_PIN_TO_PAY");
                                        return;
                                    }
                                }
                            } catch (KeyStoreException unused) {
                            }
                        }
                    }
                }
                Boolean bool = this.A06.A05;
                if (bool != null && bool.booleanValue()) {
                    if (this.A0H.getAndSet(true)) {
                        return;
                    }
                    C48315Mz9 c48315Mz92 = this.A0F;
                    Intent intentA032 = AbstractC76803hP.A03();
                    intentA032.setAction("com.facebook.payments.auth.ACTION_AUTH_BEGIN");
                    c48315Mz92.A01.Cur(intentA032);
                    A1C(this, "BIO_OR_PIN");
                    return;
                }
            } else {
                boolA0g = this.A06.A05;
                if (boolA0g == null) {
                }
                if (boolA0g.booleanValue()) {
                }
            }
            this.A0F.A01.Cur(AbstractC44813L6s.A04("", MGQ.NOT_REQUIRED));
            finish();
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A34(Bundle bundle) {
        super.A34(bundle);
        this.A07 = (C46974MYt) AbstractC272018e.A07(this, 132012);
        this.A09 = (N2O) AbstractC272018e.A07(this, 132013);
        this.A08 = (N2D) AbstractC272018e.A07(this, 131997);
        this.A0B = AbstractC44814L6t.A0W();
        this.A0E = AbstractC44814L6t.A0V();
        this.A05 = AbstractC44814L6t.A0T();
        this.A03 = C271918d.A00(132009);
        this.A0D = AbstractC44814L6t.A0G();
        this.A04 = AbstractC22352AkD.A0J(this, 132035);
        this.A02 = C271918d.A00(132324);
        this.A0A = (NG5) C28231Dh.A01(this, 132032);
        FbUserSession fbUserSessionA0Z = AbstractC36438HSt.A0Z(this);
        this.A00 = (C46828MRt) C1C7.A04(fbUserSessionA0Z, 131922);
        AuthenticationParams authenticationParams = (AuthenticationParams) getIntent().getParcelableExtra("extra_authentication_params");
        this.A06 = authenticationParams;
        this.A0C = authenticationParams.A09;
        this.A0E.A04(this, fbUserSessionA0Z, PaymentsTitleBarStyle.A05, false);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i != 5001 && i != 5002) {
            super.onActivityResult(i, i2, intent);
            return;
        }
        if (i2 != -1) {
            C48315Mz9 c48315Mz9 = this.A0F;
            AnonymousClass066.A00(this.A01);
            c48315Mz9.A00();
        } else {
            if (intent.getStringExtra("user_fingerprint_nonce") != null) {
                A1B(this, intent.getStringExtra("user_fingerprint_nonce"));
                return;
            }
            String stringExtra = intent.getStringExtra("user_entered_pin");
            AnonymousClass066.A00(stringExtra);
            if (i == 5002) {
                boolean zA05 = this.A0B.A05();
                PaymentsFlowStep paymentsFlowStep = zA05 ? PaymentsFlowStep.A1l : PaymentsFlowStep.A0U;
                NG5 ng5 = this.A0A;
                FbUserSession fbUserSession = this.A01;
                AnonymousClass066.A00(fbUserSession);
                if (zA05) {
                    this.A03.get();
                }
                ng5.A00 = NG5.A00(C48074MtB.A03, new C46320Lwg(this, paymentsFlowStep, 0), ng5, new O4L(fbUserSession, ng5, stringExtra), ng5.A00);
            }
            C48315Mz9 c48315Mz92 = this.A0F;
            C46342Lx3 c46342Lx3 = new C46342Lx3(MGQ.PIN, stringExtra);
            Preconditions.checkArgument(AnonymousClass001.A1P(stringExtra.length(), 4));
            Intent intentA03 = AbstractC76803hP.A03();
            intentA03.putExtra("auth_result_type", c46342Lx3.A00);
            intentA03.putExtra("auth_token_extra", c46342Lx3.A01);
            intentA03.setAction("com.facebook.payments.auth.ACTION_AUTH_COMPLETE");
            c48315Mz92.A01.Cur(intentA03);
        }
        A1A(this);
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        this.A0H.set(bundle.getBoolean("auth_state"));
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("auth_state", this.A0H.get());
    }
}
