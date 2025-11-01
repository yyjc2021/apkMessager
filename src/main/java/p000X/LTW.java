package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.auth.pin.newpin.PaymentPinParams;
import com.facebook.payments.auth.pin.newpinv2.PaymentsPinHeaderV2View;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.widget.text.BetterButton;
import com.facebookpay.logging.FBPayLoggerData;
import com.google.android.material.textfield.TextInputLayout;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LTW extends C62082rd implements InterfaceC50579Oau {
    public static final String __redex_internal_original_name = "ResetPinV3Fragment";
    public EditText A00;
    public ProgressBar A01;
    public TextView A02;
    public FbUserSession A03;
    public C46754MOi A04;
    public C45210LZu A05;
    public OU8 A06;
    public PaymentPinParams A07;
    public BetterButton A08;
    public Context A09;
    public final C0M4 A0E = C271918d.A00(132010);
    public final C0M4 A0B = C271818c.A00(131993);
    public final C0M4 A0D = C271818c.A00(132002);
    public final C0M4 A0C = AbstractC44814L6t.A0I();
    public final TextWatcher A0A = new C48778Naq(this, 19);

    private void A01() {
        if (this.A07 != null) {
            NNb nNb = (NNb) this.A0E.get();
            AnonymousClass066.A00(this.A03);
            PaymentPinParams paymentPinParams = this.A07;
            PaymentsLoggingSessionData paymentsLoggingSessionData = paymentPinParams.A09;
            PaymentItemType paymentItemType = paymentPinParams.A0A;
            EnumC46577MGe enumC46577MGe = paymentPinParams.A06;
            nNb.A07(NNb.A00(enumC46577MGe), paymentsLoggingSessionData, paymentItemType, NNb.A01(enumC46577MGe));
        }
    }

    public static void A02(LTW ltw) {
        String str;
        DialogInterfaceOnClickListenerC48749NQv dialogInterfaceOnClickListenerC48749NQvA01 = DialogInterfaceOnClickListenerC48749NQv.A01(ltw, 45);
        AnonymousClass066.A00(ltw.A04);
        AnonymousClass066.A00(ltw.A03);
        Context context = ltw.A09;
        C46754MOi c46754MOi = ltw.A04;
        Bundle bundleA0C = AbstractC22356AkH.A0C(c46754MOi, 0);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        bundleA0C.putString("BUNDLE_KEY_PAYMENT_TYPE", c46754MOi.A00.getString("BUNDLE_KEY_PAYMENT_TYPE"));
        bundleA0C.putString("BUNDLE_KEY_PRIMARY_FLOW_TYPE", c46754MOi.A00.getString("BUNDLE_KEY_PRIMARY_FLOW_TYPE"));
        bundleA0C.putString("BUNDLE_KEY_PRIMARY_FLOW_STEP_TYPE", AbstractC44810L6p.A0i(c46754MOi.A00, "BUNDLE_KEY_PRIMARY_FLOW_STEP_TYPE", "NONE"));
        if ("NONE".equals(AbstractC44810L6p.A0i(c46754MOi.A00, "BUNDLE_KEY_SECONDARY_FLOW_TYPE", "NONE"))) {
            bundleA0C.putString("BUNDLE_KEY_SECONDARY_FLOW_TYPE", "CANCEL_OUT_OF_FLOW");
            str = "BUNDLE_KEY_SECONDARY_FLOW_STEP_TYPE";
        } else {
            bundleA0C.putString("BUNDLE_KEY_SECONDARY_FLOW_TYPE", AbstractC44810L6p.A0i(c46754MOi.A00, "BUNDLE_KEY_SECONDARY_FLOW_TYPE", "NONE"));
            bundleA0C.putString("BUNDLE_KEY_SECONDARY_FLOW_STEP_TYPE", AbstractC44810L6p.A0i(c46754MOi.A00, "BUNDLE_KEY_SECONDARY_FLOW_STEP_TYPE", "NONE"));
            bundleA0C.putString("BUNDLE_KEY_TERTIARY_FLOW_TYPE", "CANCEL_OUT_OF_FLOW");
            str = "BUNDLE_KEY_TERTIARY_FLOW_STEP_TYPE";
        }
        bundleA0C.putString(str, "CONFIRMATION_DIALOG");
        AbstractC47313Mg0.A00(context, NvN.A04, dialogInterfaceOnClickListenerC48749NQvA01, ltw, AbstractC47144Md4.A00(bundleA0C), ltw.A07.A09);
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1P(boolean z, boolean z2) {
        super.A1P(z, z2);
        if (z) {
            A01();
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A03 = ECJ.A09(this);
        this.A09 = AbstractC44815L6u.A09(this);
    }

    @Override // p000X.InterfaceC50579Oau
    public void AFo() {
        this.A00.setText("");
    }

    @Override // p000X.InterfaceC50579Oau
    public void AS1(String str) {
        this.A02.setVisibility(0);
        this.A00.requestFocus();
        AbstractC1072652a.A02(this.A00);
    }

    @Override // p000X.InterfaceC50579Oau
    public void BSY() {
        this.A01.setVisibility(8);
    }

    @Override // p000X.InterfaceC50579Oau
    public boolean BjM(ServiceException serviceException) {
        Context context = getContext();
        if (context != null) {
            if (serviceException.errorCode != EnumC37701k2.API_ERROR) {
                FbUserSession fbUserSession = this.A03;
                AnonymousClass066.A00(fbUserSession);
                AbstractC48732NOf.A04(fbUserSession, serviceException, context);
                return true;
            }
            if (((ApiErrorResult) serviceException.result.A09()).A00() != 100) {
                AS1(null);
                return true;
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC876245z
    public boolean Bqr() {
        if (this.A07.A06 != EnumC46577MGe.A07) {
            return false;
        }
        A02(this);
        return true;
    }

    @Override // p000X.InterfaceC50579Oau
    public void D2b(OU8 ou8) {
        this.A06 = ou8;
    }

    @Override // p000X.InterfaceC50579Oau
    public void DAR() {
        this.A01.setVisibility(0);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1058763820);
        View viewA0C = ECF.A0C(layoutInflater.cloneInContext(this.A09), viewGroup, C01932._name_removed__res_0x7f1e0624);
        C0DX.A08(592260689, iA02);
        return viewA0C;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0147  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        C46754MOi c46754MOiA00;
        int i;
        FBPayLoggerData fBPayLoggerData;
        super.onViewCreated(view, bundle);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            this.A07 = (PaymentPinParams) bundle2.getParcelable("savedPaymentParams");
            if (bundle2.getBundle("savedAuthContentParams") != null) {
                Bundle bundle3 = bundle2.getBundle("savedAuthContentParams");
                C24750yX.A0G(bundle3, 0);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c46754MOiA00 = AbstractC47144Md4.A00(bundle3);
            } else {
                c46754MOiA00 = null;
            }
            this.A04 = c46754MOiA00;
            AnonymousClass066.A00(this.A03);
            AbstractC47304Mfr.A00(ViewOnClickListenerC48815NbS.A00(this, 22), AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b171c));
            view.setId(bundle2.getInt("page_id", 0));
            this.A01 = (ProgressBar) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1226);
            EditText editText = (EditText) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0803);
            this.A00 = editText;
            editText.addTextChangedListener(this.A0A);
            TextView textViewA0G = AbstractC44812L6r.A0G(this, R.id._name_removed__res_0x7f0b12fc);
            TextView textViewA0G2 = AbstractC44812L6r.A0G(this, R.id._name_removed__res_0x7f0b18b4);
            this.A02 = textViewA0G2;
            textViewA0G2.setVisibility(8);
            BetterButton betterButton = (BetterButton) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b05a8);
            this.A08 = betterButton;
            betterButton.setClickable(false);
            this.A08.setSelected(false);
            textViewA0G.setText(bundle2.getString("savedActionButtonText", getString(2132030219)));
            this.A00.setOnEditorActionListener(new C48849Nc3(this, 5));
            ViewOnClickListenerC48815NbS.A01(this.A08, this, 19);
            ViewOnClickListenerC48815NbS.A01(textViewA0G, this, 20);
            ViewOnClickListenerC48815NbS.A01(AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0802), this, 21);
            this.A00.requestFocus();
            AbstractC1072652a.A02(this.A00);
            PaymentsPinHeaderV2View paymentsPinHeaderV2View = (PaymentsPinHeaderV2View) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b09bc);
            TextInputLayout textInputLayout = (TextInputLayout) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1697);
            this.A05 = (C45210LZu) N3L.A00(this).get(C45210LZu.class);
            if (this.A04 != null) {
                this.A0C.get();
                if (NOr.A02()) {
                    C45210LZu c45210LZu = this.A05;
                    PaymentsLoggingSessionData paymentsLoggingSessionData = this.A07.A09;
                    if (paymentsLoggingSessionData != null) {
                        fBPayLoggerData = AbstractC47315Mg3.A00(paymentsLoggingSessionData);
                    } else {
                        HashSet hashSetA0x = AnonymousClass001.A0x();
                        fBPayLoggerData = new FBPayLoggerData(null, this.A04.A00.getString("BUNDLE_KEY_PAYMENT_TYPE"), AbstractC104534v3.A01(), null, AbstractC93764aE.A0e("sessionId", hashSetA0x, hashSetA0x));
                    }
                    C24750yX.A0G(fBPayLoggerData, 0);
                    c45210LZu.A01 = fBPayLoggerData;
                    this.A05.A00(this.A04).observe(this, new C48886Nci(3, textViewA0G, paymentsPinHeaderV2View, textInputLayout, this));
                } else {
                    paymentsPinHeaderV2View.A00.setText(bundle2.getString("savedTitleText", ""));
                    AnonymousClass066.A00(this.A03);
                    int iIntValue = ((C46966MYl) this.A0B.get()).A00().intValue();
                    EnumC46577MGe enumC46577MGe = this.A07.A06;
                    EnumC46577MGe enumC46577MGe2 = EnumC46577MGe.A07;
                    Resources resourcesA05 = AbstractC93744aC.A05(this);
                    if (iIntValue != 0) {
                        i = 2132026269;
                        if (enumC46577MGe == enumC46577MGe2) {
                            i = 2132026268;
                        }
                    } else {
                        i = 2132022590;
                        if (enumC46577MGe == enumC46577MGe2) {
                            i = 2132022642;
                        }
                    }
                    paymentsPinHeaderV2View.A01.setText(resourcesA05.getString(i));
                    AbstractC44814L6t.A12(AbstractC93744aC.A05(this), textInputLayout, 2132022643);
                }
            }
        }
        if (this.mUserVisibleHint) {
            A01();
        }
    }
}
