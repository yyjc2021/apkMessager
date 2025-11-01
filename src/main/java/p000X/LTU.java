package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.auth.AuthenticationParams;
import com.facebook.payments.auth.BioPromptContent;
import com.facebook.payments.auth.pin.newpin.PaymentPinParams;
import com.facebook.payments.auth.pin.newpinv2.PaymentsPinHeaderV2View;
import com.facebook.payments.auth.pin.newpinv2.PaymentsPinHeaderView;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.resources.p103ui.FbButton;
import com.facebook.resources.p103ui.FbTextView;
import com.facebookpay.logging.FBPayLoggerData;
import java.io.IOException;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LTU extends C62082rd implements OYj {
    public static final String __redex_internal_original_name = "EnterPinV2Fragment";
    public View A01;
    public View A02;
    public View A03;
    public ImageView A04;
    public ImageView A05;
    public ProgressBar A06;
    public TextView A07;
    public TextView A08;
    public TextView A09;
    public FbUserSession A0A;
    public C46754MOi A0B;
    public C45211LZv A0C;
    public NNb A0D;
    public PaymentPinParams A0E;
    public MWY A0F;
    public PaymentsPinHeaderV2View A0G;
    public PaymentsPinHeaderView A0H;
    public FbTextView A0I;
    public C47P A0J;
    public String A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public Context A0O;
    public C46974MYt A0P;
    public N2D A0Q;
    public N2O A0R;
    public NOr A0S;
    public final C45801zo A0W = (C45801zo) C272118f.A01(67699);
    public final C0M4 A0d = ECF.A0V(this, 132035);
    public final C0M4 A0Y = AbstractC36439HSu.A0Q();
    public final C0M4 A0X = AbstractC93744aC.A0G();
    public final char[] A0Z = new char[4];
    public int A00 = 0;
    public final ImageView[] A0a = new ImageView[4];
    public final FbButton[] A0b = new FbButton[10];
    public final View.OnClickListener A0U = ViewOnClickListenerC48815NbS.A00(this, 10);
    public final C49N A0c = new LWE(this, 4);
    public final View.OnClickListener A0V = ViewOnClickListenerC48815NbS.A00(this, 13);
    public final View.OnClickListener A0T = ViewOnClickListenerC48815NbS.A00(this, 14);

    private void A01() {
        PaymentsFlowStep paymentsFlowStepA00;
        String strA01;
        if (this.A0E != null) {
            boolean z = this.A0L;
            NNb nNb = this.A0D;
            AnonymousClass066.A00(this.A0A);
            PaymentPinParams paymentPinParams = this.A0E;
            PaymentsLoggingSessionData paymentsLoggingSessionData = paymentPinParams.A09;
            PaymentItemType paymentItemType = paymentPinParams.A0A;
            if (z) {
                paymentsFlowStepA00 = PaymentsFlowStep.A0Y;
                strA01 = "set_new_pin_nux_page";
            } else {
                EnumC46577MGe enumC46577MGe = paymentPinParams.A06;
                paymentsFlowStepA00 = NNb.A00(enumC46577MGe);
                strA01 = NNb.A01(enumC46577MGe);
            }
            nNb.A07(paymentsFlowStepA00, paymentsLoggingSessionData, paymentItemType, strA01);
        }
    }

    private void A02() {
        FBPayLoggerData fBPayLoggerData;
        if (NOr.A02()) {
            C45211LZv c45211LZv = this.A0C;
            PaymentsLoggingSessionData paymentsLoggingSessionData = this.A0E.A09;
            if (paymentsLoggingSessionData != null) {
                fBPayLoggerData = AbstractC47315Mg3.A00(paymentsLoggingSessionData);
            } else {
                HashSet hashSetA0x = AnonymousClass001.A0x();
                fBPayLoggerData = new FBPayLoggerData(null, this.A0B.A00.getString("BUNDLE_KEY_PAYMENT_TYPE"), AbstractC104534v3.A01(), null, AbstractC93764aE.A0e("sessionId", hashSetA0x, hashSetA0x));
            }
            C24750yX.A0G(fBPayLoggerData, 0);
            ((C45046LLo) c45211LZv).A01 = fBPayLoggerData;
            LBf.A02(this, this.A0C.A00(this.A0B), 17);
            LBf.A02(this, this.A0C.A00, 18);
        }
    }

    private void A03(int i) throws Resources.NotFoundException {
        Resources resourcesA05;
        int i2;
        String string;
        if (i == 0) {
            resourcesA05 = AbstractC93744aC.A05(this);
            i2 = 2132022682;
        } else if (i == 1) {
            resourcesA05 = AbstractC93744aC.A05(this);
            i2 = 2132022683;
        } else {
            if (i != 2) {
                string = getString(2132022685);
                this.A0I.setVisibility(0);
                AbstractC36439HSu.A0z(getContext(), this.A0I, C01872._name_removed__res_0x7f18020b);
                this.A0I.setText(string);
            }
            resourcesA05 = AbstractC93744aC.A05(this);
            i2 = 2132022686;
        }
        string = resourcesA05.getString(i2);
        this.A0I.setVisibility(0);
        AbstractC36439HSu.A0z(getContext(), this.A0I, C01872._name_removed__res_0x7f18020b);
        this.A0I.setText(string);
    }

    public static void A04(BioPromptContent bioPromptContent, LTU ltu) {
        C46754MOi c46754MOiA00;
        if (ltu.A0B != null) {
            Bundle bundleA0G = C18N.A0G();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            bundleA0G.putString("BUNDLE_KEY_PAYMENT_TYPE", ltu.A0B.A00.getString("BUNDLE_KEY_PAYMENT_TYPE"));
            bundleA0G.putString("BUNDLE_KEY_PRIMARY_FLOW_TYPE", ltu.A0E.A0B);
            bundleA0G.putString("BUNDLE_KEY_PRIMARY_FLOW_STEP_TYPE", "CREATE_BIO");
            c46754MOiA00 = AbstractC47144Md4.A00(bundleA0G);
        } else {
            c46754MOiA00 = null;
        }
        PaymentPinParams paymentPinParams = ltu.A0E;
        AuthenticationParams authenticationParams = new AuthenticationParams(null, c46754MOiA00 != null ? new Bundle(c46754MOiA00.A00) : null, bioPromptContent, paymentPinParams.A09, paymentPinParams.A0A, null, "", null, false, false);
        AnonymousClass066.A00(ltu.getContext());
        NLQ nlq = (NLQ) ltu.A0d.get();
        FbUserSession fbUserSession = ltu.A0A;
        AnonymousClass066.A00(fbUserSession);
        nlq.A03(ltu, ltu, fbUserSession, authenticationParams, ltu.A0F.A00(), false);
    }

    public static void A05(LTU ltu, int i) {
        ltu.A0C.A01.setValue(AbstractC36435HSq.A0e(ltu.A0B, Integer.valueOf(i)));
        ltu.A0I.setVisibility(0);
        AbstractC36439HSu.A0z(ltu.getContext(), ltu.A0I, C01872._name_removed__res_0x7f18020b);
    }

    private boolean A06() {
        PaymentPinParams paymentPinParams;
        MWY mwy = this.A0F;
        if (mwy == null || mwy.A00() == null || this.A0N || this.A0L || !this.A0P.A01() || NOr.A02()) {
            return false;
        }
        C46974MYt c46974MYt = this.A0P;
        FbUserSession fbUserSession = this.A0A;
        AnonymousClass066.A00(fbUserSession);
        Integer numA00 = c46974MYt.A00(fbUserSession, this.A0R);
        NNb nNb = this.A0D;
        AnonymousClass066.A00(this.A0A);
        nNb.A09(this.A0E.A09, AbstractC47303Mfq.A00(numA00));
        if (numA00 != C0RG.A0N || (paymentPinParams = this.A0E) == null || paymentPinParams.A06 != EnumC46577MGe.A08) {
            return false;
        }
        N2D n2d = this.A0Q;
        FbUserSession fbUserSession2 = this.A0A;
        AnonymousClass066.A00(fbUserSession2);
        return n2d.A01(fbUserSession2);
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1P(boolean z, boolean z2) {
        super.A1P(z, z2);
        if (z) {
            A01();
        }
        FragmentActivity activity = getActivity();
        if (activity instanceof FbFragmentActivity) {
            FbFragmentActivity fbFragmentActivity = (FbFragmentActivity) activity;
            C49N c49n = this.A0c;
            if (z) {
                fbFragmentActivity.A5G(c49n);
            } else {
                fbFragmentActivity.Co8(c49n);
            }
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A0A = ECJ.A09(this);
        this.A0O = AbstractC44815L6u.A09(this);
        this.A0R = (N2O) AbstractC165617oR.A0l(this, 132013);
        this.A0P = (C46974MYt) AbstractC165617oR.A0l(this, 132012);
        this.A0Q = (N2D) AbstractC165617oR.A0l(this, 131997);
        this.A0D = AbstractC44814L6t.A0T();
        this.A0S = AbstractC44814L6t.A0W();
        this.A0J = AbstractC44812L6r.A0r();
    }

    @Override // p000X.OYj
    public void ARu(int i) throws Resources.NotFoundException {
        if (!NOr.A02() || this.A0B == null) {
            A03(i);
        } else {
            A05(this, i);
        }
    }

    @Override // p000X.OYj
    public void BSY() {
        this.A06.setVisibility(8);
        this.A0I.setVisibility(0);
        this.A02.setVisibility(0);
        for (ImageView imageView : this.A0a) {
            imageView.setVisibility(0);
        }
        this.A01.setVisibility(0);
        TextView textView = this.A08;
        if (textView != null) {
            textView.setEnabled(true);
        }
    }

    @Override // p000X.OYj
    public void BjL(ServiceException serviceException) throws Resources.NotFoundException {
        int iA06;
        if (serviceException.errorCode != EnumC37701k2.API_ERROR) {
            FbUserSession fbUserSession = this.A0A;
            AbstractC48732NOf.A04(fbUserSession, serviceException, AbstractC44810L6p.A04(this, fbUserSession));
            return;
        }
        ApiErrorResult apiErrorResultA0A = AbstractC44811L6q.A0A(serviceException);
        if (apiErrorResultA0A == null || apiErrorResultA0A.A00() != 10073) {
            return;
        }
        try {
            iA06 = this.A0J.A0F(apiErrorResultA0A.A02()).A0G("remain_attempts_count").A06();
        } catch (IOException e) {
            C18960nH.A0H(__redex_internal_original_name, "Exception when parsing message", e);
            iA06 = 6;
        }
        A03(iA06);
    }

    @Override // p000X.OYj
    public void D4J(String str) {
        (NOr.A02() ? this.A0G.A00 : this.A0H.A02).setText(str);
    }

    @Override // p000X.OYj
    public void D7C() throws Resources.NotFoundException {
        if (getContext() != null) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim._name_removed__res_0x7f010058);
            animationLoadAnimation.setAnimationListener(new FFx(this, 1));
            for (ImageView imageView : this.A0a) {
                imageView.startAnimation(animationLoadAnimation);
            }
        }
    }

    @Override // p000X.OYj
    public void D9V() {
        this.A06.setVisibility(8);
        this.A05.setVisibility(0);
    }

    @Override // p000X.OYj
    public void DAP() {
        if (this.A0B != null) {
            Bundle bundleA00 = AbstractC47306Mft.A00(this.A0E, "PIN_CREATED");
            C24750yX.A0G(bundleA00, 0);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A0B = AbstractC47144Md4.A00(bundleA00);
            A02();
        }
    }

    @Override // p000X.OYj
    public void DAR() {
        this.A06.setVisibility(0);
        this.A0I.setVisibility(8);
        this.A02.setVisibility(8);
        for (ImageView imageView : this.A0a) {
            imageView.setVisibility(8);
        }
        this.A01.setVisibility(8);
        TextView textView = this.A08;
        if (textView != null) {
            textView.setEnabled(false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-572147316);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(this.A0O);
        boolean zA02 = NOr.A02();
        int i = C01932._name_removed__res_0x7f1e0606;
        if (zA02) {
            i = C01932._name_removed__res_0x7f1e0609;
        }
        View viewA0C = ECF.A0C(layoutInflaterCloneInContext, viewGroup, i);
        C0DX.A08(-1584452380, iA02);
        return viewA0C;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        TextView textView;
        TextView textView2;
        int i;
        PaymentPinParams paymentPinParams;
        EnumC46577MGe enumC46577MGe;
        TextView textView3;
        C46754MOi c46754MOiA00;
        super.onViewCreated(view, bundle);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            this.A0E = (PaymentPinParams) bundle2.getParcelable("savedPaymentParams");
            if (this.mArguments.getBundle("savedAuthContentParams") != null) {
                Bundle bundle3 = this.mArguments.getBundle("savedAuthContentParams");
                C24750yX.A0G(bundle3, 0);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c46754MOiA00 = AbstractC47144Md4.A00(bundle3);
            } else {
                c46754MOiA00 = null;
            }
            this.A0B = c46754MOiA00;
        }
        Bundle bundle4 = this.mArguments;
        if (bundle4 != null) {
            view.setId(bundle4.getInt("page_id", 0));
            if (NOr.A02()) {
                AnonymousClass066.A00(this.A0A);
                AbstractC47304Mfr.A00(ViewOnClickListenerC48815NbS.A00(this, 9), AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b171c));
                this.A0G = (PaymentsPinHeaderV2View) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b09bc);
            } else {
                this.A0H = (PaymentsPinHeaderView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b09bc);
            }
            this.A0I = (FbTextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0074);
            this.A02 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0703);
            ImageView[] imageViewArr = this.A0a;
            imageViewArr[0] = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b06fd);
            imageViewArr[1] = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b06fe);
            imageViewArr[2] = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b06ff);
            imageViewArr[3] = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0700);
            this.A01 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0701);
            this.A06 = (ProgressBar) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1190);
            this.A05 = (ImageView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0440);
            FbButton[] fbButtonArr = this.A0b;
            fbButtonArr[0] = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0c34);
            fbButtonArr[1] = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0c35);
            fbButtonArr[2] = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0c36);
            fbButtonArr[3] = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0c37);
            fbButtonArr[4] = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0c38);
            fbButtonArr[5] = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0c39);
            fbButtonArr[6] = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0c3a);
            fbButtonArr[7] = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0c3b);
            fbButtonArr[8] = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0c3c);
            fbButtonArr[9] = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0c3d);
            this.A04 = (ImageView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0c3e);
            this.A03 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0c3f);
            this.A07 = (TextView) AbstractC07540Bh.A01(this.mView, R.id._name_removed__res_0x7f0b08e6);
            this.A09 = (TextView) AbstractC07540Bh.A01(this.mView, R.id._name_removed__res_0x7f0b14aa);
            this.A08 = (TextView) AbstractC07540Bh.A01(this.mView, R.id._name_removed__res_0x7f0b08e8);
            this.A0M = bundle4.getBoolean("savedShowForgetPinButton", false);
            this.A0L = bundle4.getBoolean("savedIsNuxFlow", false);
            PaymentPinParams paymentPinParams2 = this.A0E;
            String string = (paymentPinParams2 == null || TextUtils.isEmpty(paymentPinParams2.A0E)) ? "" : this.A0E.A0E;
            Bundle bundle5 = this.mArguments;
            if (TextUtils.isEmpty(string) && bundle5 != null) {
                string = bundle5.getString("savedHeaderTitle", "");
            }
            (NOr.A02() ? this.A0G.A00 : this.A0H.A02).setText(string);
            if (NOr.A02() || (paymentPinParams = this.A0E) == null || (enumC46577MGe = paymentPinParams.A06) == null || enumC46577MGe != EnumC46577MGe.A06) {
                PaymentPinParams paymentPinParams3 = this.A0E;
                String string2 = (paymentPinParams3 == null || TextUtils.isEmpty(paymentPinParams3.A0D)) ? "" : this.A0E.A0D;
                Bundle bundle6 = this.mArguments;
                if (TextUtils.isEmpty(string2) && bundle6 != null) {
                    string2 = bundle6.getString("savedHeaderSubtitle", "");
                }
                boolean z = this.A0E.A06 == EnumC46577MGe.A06;
                if (!NOr.A02()) {
                    textView = this.A0H.A01;
                } else if (z) {
                    PaymentsPinHeaderV2View paymentsPinHeaderV2View = this.A0G;
                    AnonymousClass066.A00(this.A0A);
                    paymentsPinHeaderV2View.A01(new C49845O0x(this, 0), string2, getString(2132029435), "https://www.facebook.com/help/663265547498941");
                } else {
                    PaymentsPinHeaderV2View paymentsPinHeaderV2View2 = this.A0G;
                    AnonymousClass066.A00(this.A0A);
                    textView = paymentsPinHeaderV2View2.A01;
                }
                textView.setText(string2);
            } else {
                String string3 = getString(2132030221);
                if (NOr.A02()) {
                    PaymentsPinHeaderV2View paymentsPinHeaderV2View3 = this.A0G;
                    AnonymousClass066.A00(this.A0A);
                    textView3 = paymentsPinHeaderV2View3.A01;
                } else {
                    textView3 = this.A0H.A01;
                }
                textView3.setText(string3);
            }
            String string4 = bundle4.getString("savedActionText", "");
            this.A0K = string4;
            this.A0I.setText(string4);
            this.A0N = bundle4.getBoolean("savedShowSkipButton", false);
            if (!NOr.A02()) {
                this.A0N = false;
            }
            if (NOr.A02()) {
                this.A0N = this.A0E.A0F;
            }
            this.A03.setVisibility(A06() ? 0 : 4);
            if (!NOr.A02() || (textView2 = this.A08) == null) {
                TextView textView4 = this.A07;
                if (textView4 != null && this.A09 != null) {
                    textView4.setVisibility(this.A0M ? 0 : 8);
                    this.A09.setVisibility(this.A0N ? 0 : 8);
                    if (this.A0M) {
                        this.A07.setOnClickListener(this.A0T);
                    }
                    if (this.A0N) {
                        this.A09.setOnClickListener(this.A0V);
                    }
                }
            } else {
                textView2.setVisibility(0);
                if (this.A0M) {
                    textView2.setOnClickListener(this.A0T);
                    i = 2132022675;
                } else if (this.A0N) {
                    textView2.setOnClickListener(this.A0V);
                    i = 2132022648;
                } else {
                    textView2.setVisibility(8);
                }
                textView2.setText(i);
            }
            this.A0C = (C45211LZv) N3L.A00(this).get(C45211LZv.class);
            if (this.A0B != null) {
                A02();
            }
        }
        this.A04.setImageDrawable(this.A0W.A01(C01892.fb_ic_backspace_filled_24, AbstractC22353AkE.A03(getContext(), EnumC41571rt.A1x)));
        for (FbButton fbButton : this.A0b) {
            fbButton.setOnClickListener(this.A0U);
        }
        ViewOnClickListenerC48815NbS.A01(this.A04, this, 11);
        if (A06()) {
            ViewOnClickListenerC48815NbS.A01(this.A03, this, 12);
        }
        if (this.mUserVisibleHint) {
            A01();
        }
    }
}
