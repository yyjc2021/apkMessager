package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.addresstypeahead.simpleaddresstypeahead.AddressTypeAheadTextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.locale.Country;
import com.facebook.common.locale.LocaleMember;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.orca.R;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.FormFieldProperty;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p093ui.PaymentFormEditTextView;
import com.facebook.payments.shipping.model.MailingAddress;
import com.facebook.payments.shipping.model.ShippingAddressFormInput;
import com.facebook.payments.shipping.model.ShippingCommonParams;
import com.facebook.payments.shipping.model.ShippingParams;
import com.facebook.payments.shipping.model.SimpleMailingAddress;
import com.facebook.resources.p103ui.FbTextView;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LT1 extends C62082rd {
    public static final String __redex_internal_original_name = "ShippingAddressFormControllerFragment";
    public AddressTypeAheadTextView A00;
    public FbUserSession A01;
    public Country A02;
    public NOr A03;
    public FormFieldProperty A04;
    public LSu A05;
    public LSu A06;
    public LSu A07;
    public LSu A08;
    public LSu A09;
    public LSu A0A;
    public C46458M2p A0B;
    public C47823Moq A0C;
    public ShippingParams A0D;
    public PaymentFormEditTextView A0E;
    public PaymentFormEditTextView A0F;
    public PaymentFormEditTextView A0G;
    public PaymentFormEditTextView A0H;
    public PaymentFormEditTextView A0I;
    public PaymentFormEditTextView A0J;
    public C41962JsX A0K;
    public C59130Tii A0L;
    public InterfaceC50845OfH A0M;
    public FbTextView A0N;
    public FbTextView A0O;
    public FbTextView A0P;
    public FbTextView A0Q;
    public FbTextView A0R;
    public HTL A0S;

    /* JADX WARN: Finally extract failed */
    private LSu A01(PaymentFormEditTextView paymentFormEditTextView, String str, int i, int i2, boolean z) {
        LSu lSu = (LSu) getChildFragmentManager().A0a(str);
        if (lSu == null) {
            lSu = new LSu();
            C0A7 c0a7A0L = AbstractC22358AkJ.A0L(this);
            c0a7A0L.A0R(lSu, str);
            c0a7A0L.A06();
        }
        lSu.A03 = paymentFormEditTextView;
        paymentFormEditTextView.A02.setId(i);
        lSu.A01 = new C48776Nao(lSu, this, 3);
        lSu.A05 = z;
        if (!z) {
            HTL htl = this.A0S;
            Context contextRequireContext = requireContext();
            String lowerCaseLocaleSafe = StringLocaleUtil.toLowerCaseLocaleSafe(getString(i2));
            AbstractC272018e.A0F(htl);
            try {
                C49761Nxp c49761Nxp = new C49761Nxp();
                c49761Nxp.A00 = contextRequireContext;
                c49761Nxp.A01 = lowerCaseLocaleSafe;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                lSu.A04 = c49761Nxp;
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        }
        lSu.A02 = new NwJ(this, paymentFormEditTextView, str);
        return lSu;
    }

    public static void A02(LT1 lt1) {
        String strA0f = C18O.A0f(lt1.requireContext(), lt1.getString(2132033105), 2132033126);
        if (NOr.A01() && ((ShippingCommonParams) lt1.A0D).paymentItemType == PaymentItemType.A0W) {
            FbTextView fbTextView = lt1.A0N;
            if (fbTextView != null) {
                fbTextView.setText(strA0f);
                lt1.A0N.setVisibility(0);
                return;
            }
            return;
        }
        AddressTypeAheadTextView addressTypeAheadTextView = lt1.A00;
        if (addressTypeAheadTextView == null || addressTypeAheadTextView.A09) {
            return;
        }
        addressTypeAheadTextView.A0Y(strA0f);
        addressTypeAheadTextView.A0e(AnonymousClass001.A1S(strA0f));
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A01 = ECJ.A09(this);
        this.A0B = (C46458M2p) AbstractC272018e.A05(132271);
        this.A0K = (C41962JsX) AbstractC272018e.A05(114852);
        this.A03 = AbstractC44814L6t.A0W();
        this.A0S = AbstractC36435HSq.A0s(678);
    }

    public void A1X() {
        this.A09.A1X();
        this.A05.A1X();
        this.A06.A1X();
        this.A08.A1X();
        this.A0A.A1X();
        this.A07.A1X();
    }

    public void A1Y(boolean z) {
        this.A0I.setEnabled(z);
        if (Country.A01.equals(this.A02)) {
            this.A00.setEnabled(z);
        }
        this.A0E.setEnabled(z);
        this.A0F.setEnabled(z);
        this.A0H.setEnabled(z);
        this.A0J.setEnabled(z);
        this.A0G.setEnabled(z);
    }

    public boolean A1Z() {
        boolean z;
        if (this.A00.getVisibility() == 8) {
            z = true;
        } else {
            AddressTypeAheadTextView addressTypeAheadTextView = this.A00;
            z = !(addressTypeAheadTextView != null ? AbstractC29281Ij.A09(AbstractC22356AkH.A0p(addressTypeAheadTextView.A06)) : false);
        }
        return (this.A0I.getVisibility() == 8 ? true : this.A09.A1Z()) && z && (this.A0E.getVisibility() == 8 ? true : this.A05.A1Z()) && (this.A0F.getVisibility() == 8 ? true : this.A06.A1Z()) && (this.A0H.getVisibility() == 8 ? true : this.A08.A1Z()) && (this.A0J.getVisibility() == 8 ? true : this.A0A.A1Z()) && (this.A0G.getVisibility() == 8 ? true : this.A07.A1Z());
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01c1 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A1a() {
        LSu lSu;
        AddressTypeAheadTextView addressTypeAheadTextView;
        if (this.A0I.getVisibility() == 8 || this.A09.A1Z()) {
            if (this.A00.getVisibility() != 8 && this.A00.getVisibility() != 8 && (addressTypeAheadTextView = this.A00) != null && AbstractC29281Ij.A09(AbstractC22356AkH.A0p(addressTypeAheadTextView.A06))) {
                this.A00.requestFocus();
                A02(this);
            } else if (this.A0E.getVisibility() != 8 && this.A0E.getVisibility() != 8 && !this.A05.A1Z()) {
                this.A0E.requestFocus();
                lSu = this.A05;
            } else if (this.A0F.getVisibility() != 8 && !this.A06.A1Z()) {
                this.A0F.requestFocus();
                lSu = this.A06;
            } else if (this.A0H.getVisibility() != 8 && !this.A08.A1Z()) {
                this.A0H.requestFocus();
                lSu = this.A08;
            } else if (this.A0J.getVisibility() != 8 && !this.A0A.A1Z()) {
                this.A0J.requestFocus();
                lSu = this.A0A;
            } else if (this.A0G.getVisibility() != 8 && !this.A07.A1Z()) {
                this.A0G.requestFocus();
                lSu = this.A07;
            }
            if (A1Z()) {
                return false;
            }
            LTG ltg = this.A0C.A00;
            LTG.A02(ltg);
            NMB nmb = ltg.A0a;
            ShippingCommonParams shippingCommonParams = (ShippingCommonParams) ltg.A0D;
            nmb.A04(shippingCommonParams.paymentsFlowStep, shippingCommonParams.paymentsLoggingSessionData, "payflows_click");
            ltg.A0B.A00(((ShippingCommonParams) ltg.A0D).shippingStyle).A05 = ltg.A0b;
            ShippingCommonParams shippingCommonParams2 = (ShippingCommonParams) ltg.A0D;
            MailingAddress mailingAddress = shippingCommonParams2.mailingAddress;
            C48633NDj c48633NDjA00 = ltg.A0B.A00(shippingCommonParams2.shippingStyle);
            FbUserSession fbUserSession = ltg.A03;
            AnonymousClass066.A00(fbUserSession);
            PaymentsLoggingSessionData paymentsLoggingSessionData = ((ShippingCommonParams) ltg.A0D).paymentsLoggingSessionData;
            ShippingAddressFormInput shippingAddressFormInputA01 = LTG.A01(ltg, null);
            ShippingCommonParams shippingCommonParams3 = (ShippingCommonParams) ltg.A0D;
            if (mailingAddress != null) {
                C48633NDj.A00(fbUserSession, paymentsLoggingSessionData, shippingCommonParams3.paymentItemType, c48633NDjA00, shippingAddressFormInputA01, ((SimpleMailingAddress) shippingCommonParams3.mailingAddress).mId, false);
                return true;
            }
            PaymentItemType paymentItemType = shippingCommonParams3.paymentItemType;
            PaymentsFlowStep paymentsFlowStep = shippingCommonParams3.paymentsFlowStep;
            Preconditions.checkNotNull(c48633NDjA00.A05);
            c48633NDjA00.A04.A04(paymentsFlowStep, paymentsLoggingSessionData, "payflows_api_init");
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, paymentItemType.toString(), "payment_type");
            C06T.A00(c06tA0Q, shippingAddressFormInputA01.A06, "care_of");
            C06T.A00(c06tA0Q, shippingAddressFormInputA01.A01, "street1");
            String str = shippingAddressFormInputA01.A02;
            if (str != null) {
                C06T.A00(c06tA0Q, str, "street2");
            }
            LocaleMember.A03(c06tA0Q, paymentsLoggingSessionData, shippingAddressFormInputA01);
            C06T.A00(c06tA0Q, Boolean.valueOf(shippingAddressFormInputA01.A0A), "is_default");
            GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, shippingAddressFormInputA01.A08, "state");
            GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
            C2AH c2ahA00 = AbstractC119455kA.A00(AbstractC44813L6s.A0T(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C45882Llm.class, "FBPaymentsAddMailingAddressMutation", null, "input", "fbandroid", 730020854, 288, 2105258952L, 2105258952L, false, true))));
            c48633NDjA00.A05.A07(c2ahA00);
            C1E6.A0C(c48633NDjA00.A01, new C45191LWl(2, paymentsFlowStep, c48633NDjA00, paymentsLoggingSessionData, paymentItemType, shippingAddressFormInputA01), c2ahA00);
            return true;
        }
        this.A0I.requestFocus();
        lSu = this.A09;
        lSu.A1Y(!lSu.A1Z());
        if (A1Z()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0195  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityCreated(Bundle bundle) {
        boolean z;
        int iA02 = C0DX.A02(-1332232551);
        super.onActivityCreated(bundle);
        ShippingParams shippingParams = (ShippingParams) requireArguments().getParcelable("extra_shipping_address_params");
        this.A0D = shippingParams;
        if (bundle != null) {
            this.A02 = (Country) bundle.getParcelable("selected_country");
            String string = bundle.getString("name_edit_text");
            String string2 = bundle.getString("address_typeahead_edit_text");
            String string3 = bundle.getString("address1_edit_text");
            String string4 = bundle.getString("address2_edit_text");
            String string5 = bundle.getString("city_edit_text");
            String string6 = bundle.getString("state_edit_text");
            String string7 = bundle.getString("billing_zip_edit_text");
            if (string != null) {
                this.A0I.A0l(string);
            }
            if (string2 != null) {
                this.A00.A06.setText(string2);
            }
            if (string3 != null) {
                this.A0E.A0l(string3);
            }
            if (string4 != null) {
                this.A0F.A0l(string4);
            }
            if (string5 != null) {
                this.A0H.A0l(string5);
            }
            if (string6 != null) {
                this.A0J.A0l(string6);
            }
            if (string7 != null) {
                this.A0G.A0l(string7);
            }
        } else {
            AnonymousClass066.A00(shippingParams);
            this.A02 = ((ShippingCommonParams) this.A0D).A00;
        }
        C48849Nc3 c48849Nc3 = new C48849Nc3(this, 9);
        this.A0I.A02.setOnEditorActionListener(c48849Nc3);
        this.A0E.A02.setOnEditorActionListener(c48849Nc3);
        this.A0F.A02.setOnEditorActionListener(c48849Nc3);
        this.A0H.A02.setOnEditorActionListener(c48849Nc3);
        this.A0J.A02.setOnEditorActionListener(c48849Nc3);
        this.A0G.A02.setOnEditorActionListener(c48849Nc3);
        this.A09 = A01(this.A0I, "name_input_controller_fragment_tag", R.id._name_removed__res_0x7f0b1481, 2132033113, false);
        this.A05 = A01(this.A0E, "address1_input_controller_fragment_tag", R.id._name_removed__res_0x7f0b147b, 2132033096, false);
        this.A06 = A01(this.A0F, "address2_input_controller_fragment_tag", R.id._name_removed__res_0x7f0b147c, 2132033098, true);
        this.A08 = A01(this.A0H, "city_input_controller_fragment_tag", R.id._name_removed__res_0x7f0b147e, 2132033099, false);
        LSu lSu = (LSu) getChildFragmentManager().A0a("state_input_controller_fragment_tag");
        this.A0A = lSu;
        if (lSu == null) {
            this.A0A = new LSu();
            C0A7 c0a7A0L = AbstractC22358AkJ.A0L(this);
            c0a7A0L.A0R(this.A0A, "state_input_controller_fragment_tag");
            c0a7A0L.A06();
        }
        C48782Nau c48782Nau = new C48782Nau(this);
        LSu lSu2 = this.A0A;
        PaymentFormEditTextView paymentFormEditTextView = this.A0J;
        lSu2.A03 = paymentFormEditTextView;
        paymentFormEditTextView.A02.setId(R.id._name_removed__res_0x7f0b1483);
        LSu lSu3 = this.A0A;
        lSu3.A04 = this.A0L;
        lSu3.A01 = c48782Nau;
        lSu3.A02 = new NwI(this, 1);
        LSu lSu4 = (LSu) getChildFragmentManager().A0a("billing_zip_input_controller_fragment_tag");
        this.A07 = lSu4;
        if (lSu4 == null) {
            this.A07 = new LSu();
            C0A7 c0a7A0L2 = AbstractC22358AkJ.A0L(this);
            c0a7A0L2.A0R(this.A07, "billing_zip_input_controller_fragment_tag");
            c0a7A0L2.A06();
        }
        C48778Naq c48778Naq = new C48778Naq(this, 32);
        LSu lSu5 = this.A07;
        PaymentFormEditTextView paymentFormEditTextView2 = this.A0G;
        lSu5.A03 = paymentFormEditTextView2;
        paymentFormEditTextView2.A02.setId(R.id._name_removed__res_0x7f0b147d);
        LSu lSu6 = this.A07;
        lSu6.A00 = this.A0B;
        lSu6.A04 = this.A0M;
        lSu6.A01 = c48778Naq;
        lSu6.A02 = new NwI(this, 2);
        FormFieldProperty formFieldProperty = this.A04;
        if (formFieldProperty != FormFieldProperty.HIDDEN) {
            z = formFieldProperty == FormFieldProperty.OPTIONAL;
        }
        lSu6.A05 = z;
        AddressTypeAheadTextView addressTypeAheadTextView = this.A00;
        if (addressTypeAheadTextView != null) {
            addressTypeAheadTextView.A06.addTextChangedListener(new C48778Naq(this, 31));
            this.A00.setOnFocusChangeListener(new ViewOnFocusChangeListenerC48821NbY(this, 2));
        }
        C0DX.A08(2049934317, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        Country country = this.A02;
        if (country != null) {
            bundle.putParcelable("selected_country", country);
        }
        PaymentFormEditTextView paymentFormEditTextView = this.A0I;
        if (paymentFormEditTextView != null && AbstractC22356AkH.A0p(paymentFormEditTextView.A02) != null) {
            bundle.putString("name_edit_text", AbstractC22356AkH.A0p(this.A0I.A02));
        }
        AddressTypeAheadTextView addressTypeAheadTextView = this.A00;
        if (addressTypeAheadTextView != null && AbstractC22356AkH.A0p(addressTypeAheadTextView.A06) != null) {
            bundle.putString("address_typeahead_edit_text", AbstractC22356AkH.A0p(this.A00.A06));
        }
        PaymentFormEditTextView paymentFormEditTextView2 = this.A0E;
        if (paymentFormEditTextView2 != null && AbstractC22356AkH.A0p(paymentFormEditTextView2.A02) != null) {
            bundle.putString("address1_edit_text", AbstractC22356AkH.A0p(this.A0E.A02));
        }
        PaymentFormEditTextView paymentFormEditTextView3 = this.A0F;
        if (paymentFormEditTextView3 != null && AbstractC22356AkH.A0p(paymentFormEditTextView3.A02) != null) {
            bundle.putString("address2_edit_text", AbstractC22356AkH.A0p(this.A0F.A02));
        }
        PaymentFormEditTextView paymentFormEditTextView4 = this.A0H;
        if (paymentFormEditTextView4 != null && AbstractC22356AkH.A0p(paymentFormEditTextView4.A02) != null) {
            bundle.putString("city_edit_text", AbstractC22356AkH.A0p(this.A0H.A02));
        }
        PaymentFormEditTextView paymentFormEditTextView5 = this.A0J;
        if (paymentFormEditTextView5 != null && AbstractC22356AkH.A0p(paymentFormEditTextView5.A02) != null) {
            bundle.putString("state_edit_text", AbstractC22356AkH.A0p(this.A0J.A02));
        }
        PaymentFormEditTextView paymentFormEditTextView6 = this.A0G;
        if (paymentFormEditTextView6 != null && AbstractC22356AkH.A0p(paymentFormEditTextView6.A02) != null) {
            bundle.putString("billing_zip_edit_text", AbstractC22356AkH.A0p(this.A0G.A02));
        }
        super.onSaveInstanceState(bundle);
    }
}
