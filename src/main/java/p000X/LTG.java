package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.facebook.addresstypeahead.simpleaddresstypeahead.AddressTypeAheadInput;
import com.facebook.addresstypeahead.simpleaddresstypeahead.AddressTypeAheadParams;
import com.facebook.addresstypeahead.simpleaddresstypeahead.AddressTypeAheadTextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.locale.Country;
import com.facebook.messaging.dialog.ConfirmActionParams;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.legacynavbar.LegacyNavigationBar;
import com.facebook.payments.common.country.PaymentsCountrySelectorView;
import com.facebook.payments.common.country.PaymentsCountrySelectorViewParams;
import com.facebook.payments.dialog.PaymentsConfirmDialogFragment;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p093ui.PaymentFormEditTextView;
import com.facebook.payments.p093ui.ctabutton.SingleTextCtaButtonView;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarTitleStyle;
import com.facebook.payments.shipping.form.ShippingAddressActivity;
import com.facebook.payments.shipping.model.AddressFormConfig;
import com.facebook.payments.shipping.model.MailingAddress;
import com.facebook.payments.shipping.model.ShippingAddressFormInput;
import com.facebook.payments.shipping.model.ShippingCommonParams;
import com.facebook.payments.shipping.model.ShippingParams;
import com.facebook.payments.shipping.model.ShippingStyle;
import com.facebook.payments.shipping.model.SimpleMailingAddress;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.user.model.User;
import com.facebook.widget.titlebar.TitleBarButtonSpec;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LTG extends C62082rd implements InterfaceC876245z {
    public static final String __redex_internal_original_name = "ShippingAddressFragment";
    public LinearLayout A00;
    public ProgressBar A01;
    public AddressTypeAheadTextView A02;
    public FbUserSession A03;
    public Country A04;
    public C99214kJ A05;
    public NNS A06;
    public C45145LSw A07;
    public PaymentsCountrySelectorView A08;
    public C47820Mon A09;
    public LT1 A0A;
    public C46934MWy A0B;
    public AddressFormConfig A0C;
    public ShippingParams A0D;
    public PaymentFormEditTextView A0E;
    public PaymentFormEditTextView A0F;
    public PaymentFormEditTextView A0G;
    public PaymentFormEditTextView A0H;
    public PaymentFormEditTextView A0I;
    public PaymentFormEditTextView A0J;
    public PaymentFormEditTextView A0K;
    public OS4 A0L;
    public C59130Tii A0M;
    public InterfaceC50845OfH A0N;
    public FbTextView A0O;
    public FbTextView A0P;
    public FbTextView A0Q;
    public FbTextView A0R;
    public FbTextView A0S;
    public ListenableFuture A0T;
    public Executor A0U;
    public Context A0V;
    public LinearLayout A0W;
    public NOr A0X;
    public final C1D3 A0c = AbstractC36440HSv.A0J();
    public final NMB A0a = AbstractC44814L6t.A0X();
    public final C0M4 A0Z = AbstractC44814L6t.A0H();
    public boolean A0Y = false;
    public final AbstractC48678NGv A0b = new Lz9(this, 7);

    public static ShippingAddressFormInput A01(LTG ltg, C47959MrA c47959MrA) {
        CompoundButton compoundButton;
        C0M4 c0m4;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        String strA0p = AbstractC22356AkH.A0p(ltg.A0J.A02);
        C2N6.A07(strA0p, "name");
        PaymentFormEditTextView paymentFormEditTextView = ltg.A0I;
        String strA0p2 = paymentFormEditTextView != null ? AbstractC22356AkH.A0p(paymentFormEditTextView.A02) : AbstractC93744aC.A05(ltg).getString(2132033109);
        C2N6.A07(strA0p2, "label");
        String strA0p3 = AbstractC22356AkH.A0p(ltg.A0F.A02);
        String strA0p4 = AbstractC22356AkH.A0p(ltg.A0H.A02);
        C2N6.A07(strA0p4, ServerW3CShippingAddressConstants.CITY);
        String strA0p5 = AbstractC22356AkH.A0p(ltg.A0K.A02);
        C2N6.A07(strA0p5, "state");
        String strA0p6 = AbstractC22356AkH.A0p(ltg.A0G.A02);
        C2N6.A07(strA0p6, "billingZip");
        Country country = ltg.A07.A00;
        C2N6.A07(country, "country");
        HashSet hashSetA0e = AbstractC93764aE.A0e("country", hashSetA0x, hashSetA0x);
        boolean zIsChecked = false;
        if (ltg.A04()) {
            if (c47959MrA != null) {
                String string = c47959MrA.A00.getString("extra_mutation", null);
                if (string != null && string == "make_default_mutation") {
                    zIsChecked = true;
                }
            } else {
                C46934MWy c46934MWy = ltg.A0B;
                ShippingStyle shippingStyle = ((ShippingCommonParams) ltg.A0D).shippingStyle;
                if (shippingStyle == ShippingStyle.TXN_HUB) {
                    c0m4 = c46934MWy.A00;
                } else {
                    ImmutableMap immutableMap = c46934MWy.A01;
                    if (!immutableMap.containsKey(shippingStyle)) {
                        shippingStyle = ShippingStyle.SIMPLE;
                    }
                    c0m4 = ((MUU) immutableMap.get(shippingStyle)).A02;
                }
                compoundButton = ((Nxd) ((InterfaceC50521OWp) c0m4.get())).A06.A02;
                zIsChecked = compoundButton.isChecked();
            }
        } else if (ltg.A0L != null) {
            compoundButton = (CompoundButton) AbstractC22352AkD.A07(ltg, R.id._name_removed__res_0x7f0b0d2f);
            zIsChecked = compoundButton.isChecked();
        }
        String strA0p7 = Country.A01.equals(ltg.A04) ? AbstractC22356AkH.A0p(ltg.A02.A06) : AbstractC22356AkH.A0p(ltg.A0E.A02);
        C2N6.A07(strA0p7, "address1");
        ShippingAddressFormInput shippingAddressFormInput = new ShippingAddressFormInput();
        C2N6.A07(strA0p7, "address1");
        shippingAddressFormInput.A01 = strA0p7;
        shippingAddressFormInput.A02 = strA0p3;
        C2N6.A07(strA0p6, "billingZip");
        shippingAddressFormInput.A03 = strA0p6;
        C2N6.A07(strA0p4, ServerW3CShippingAddressConstants.CITY);
        shippingAddressFormInput.A04 = strA0p4;
        shippingAddressFormInput.A00 = country;
        shippingAddressFormInput.A0A = zIsChecked;
        C2N6.A07(strA0p2, "label");
        shippingAddressFormInput.A05 = strA0p2;
        C2N6.A07(strA0p, "name");
        shippingAddressFormInput.A06 = strA0p;
        shippingAddressFormInput.A07 = null;
        C2N6.A07(strA0p5, "state");
        shippingAddressFormInput.A08 = strA0p5;
        shippingAddressFormInput.A09 = Collections.unmodifiableSet(hashSetA0e);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return shippingAddressFormInput;
    }

    public static void A02(LTG ltg) {
        if (!((ShippingCommonParams) ltg.A0D).paymentsFormDecoratorParams.shouldHideProgressSpinner) {
            ltg.A01.setVisibility(0);
            ltg.A00.setAlpha(0.2f);
        }
        ltg.A0A.A1Y(false);
    }

    public static void A03(LTG ltg, boolean z) {
        ltg.A0Y = true;
        C47820Mon c47820Mon = ltg.A09;
        if (c47820Mon != null) {
            ShippingAddressActivity shippingAddressActivity = c47820Mon.A00;
            if (shippingAddressActivity.A05 != null) {
                JUQ juq = shippingAddressActivity.A08;
                juq.A00 = ECH.A00(z ? 1 : 0);
                juq.A08 = true;
                juq.A03 = C01932._name_removed__res_0x7f1e028e;
                juq.A02 = AbstractC22353AkE.A03(shippingAddressActivity, z ? EnumC41571rt.A1X : EnumC41571rt.A0e);
                LegacyNavigationBar legacyNavigationBar = shippingAddressActivity.A05;
                if (legacyNavigationBar != null) {
                    legacyNavigationBar.Cwm(ImmutableList.m411of((Object) new TitleBarButtonSpec(juq)));
                    return;
                }
                return;
            }
            C48632NDi c48632NDi = shippingAddressActivity.A01;
            shippingAddressActivity.A2g();
            ShippingStyle shippingStyle = ((ShippingCommonParams) c48632NDi.A01).shippingStyle;
            ShippingStyle shippingStyle2 = ShippingStyle.SIMPLE_V2;
            if (shippingStyle != shippingStyle2) {
                JUQ juq2 = c48632NDi.A04;
                juq2.A08 = z;
                InterfaceC50571OZg.A01(c48632NDi.A03, juq2);
            }
            if (((ShippingCommonParams) shippingAddressActivity.A03).shippingStyle == shippingStyle2) {
                SingleTextCtaButtonView singleTextCtaButtonView = shippingAddressActivity.A04;
                if (!z) {
                    singleTextCtaButtonView.CwH();
                    return;
                }
                Drawable drawable = singleTextCtaButtonView.getContext().getDrawable(C01903.payments_button_enabled_green_background);
                if (drawable != null) {
                    singleTextCtaButtonView.setBackground(drawable);
                }
            }
        }
    }

    private boolean A04() {
        return NOr.A01() && ((ShippingCommonParams) this.A0D).paymentItemType == PaymentItemType.A01;
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1B() {
        super.A1B();
        C45145LSw c45145LSw = this.A07;
        c45145LSw.A06.add(new C49691Nua(this));
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        Country country;
        this.A03 = ECJ.A09(this);
        this.A0V = AbstractC44815L6u.A09(this);
        this.A0U = ECH.A17();
        this.A0B = (C46934MWy) C28231Dh.A01(this.A0V, 132277);
        this.A0X = AbstractC44814L6t.A0W();
        this.A06 = (NNS) C272118f.A01(132848);
        this.A05 = (C99214kJ) C272118f.A01(131236);
        ShippingParams shippingParams = (ShippingParams) requireArguments().getParcelable("extra_shipping_address_params");
        this.A0D = shippingParams;
        ShippingCommonParams shippingCommonParams = (ShippingCommonParams) shippingParams;
        MailingAddress mailingAddress = shippingCommonParams.mailingAddress;
        if (mailingAddress == null) {
            Country country2 = shippingCommonParams.A00;
            Locale localeA04 = this.A0c.A04();
            Parcelable.Creator creator = Country.CREATOR;
            country = (Country) MoreObjects.firstNonNull(country2, Country.A00(null, localeA04.getCountry()));
        } else {
            country = ((SimpleMailingAddress) mailingAddress).A00;
        }
        this.A04 = country;
        ShippingCommonParams shippingCommonParams2 = (ShippingCommonParams) this.A0D;
        this.A0C = shippingCommonParams2.A01;
        NMB nmb = this.A0a;
        nmb.A03(bundle, shippingCommonParams2.paymentsFlowStep, shippingCommonParams2.paymentsLoggingSessionData, shippingCommonParams2.paymentItemType);
        ShippingCommonParams shippingCommonParams3 = (ShippingCommonParams) this.A0D;
        nmb.A02(bundle, shippingCommonParams3.paymentsFlowStep, shippingCommonParams3.paymentsLoggingSessionData, shippingCommonParams3.paymentItemType);
        PaymentsFlowStep paymentsFlowStep = ((ShippingCommonParams) this.A0D).paymentsFlowStep;
        String str = paymentsFlowStep == PaymentsFlowStep.A2B ? "client_load_recurringpayments_success" : paymentsFlowStep == PaymentsFlowStep.A2A ? "client_load_stars_success" : null;
        if (!TextUtils.isEmpty(str) && bundle == null) {
            InterfaceC50570OZf.A00(this, str);
        }
        C46934MWy c46934MWy = this.A0B;
        ShippingStyle shippingStyle = ((ShippingCommonParams) this.A0D).shippingStyle;
        ImmutableMap immutableMap = c46934MWy.A01;
        if (!immutableMap.containsKey(shippingStyle)) {
            shippingStyle = ShippingStyle.SIMPLE;
        }
        this.A0M = (C59130Tii) ((MUU) immutableMap.get(shippingStyle)).A01.get();
        C46934MWy c46934MWy2 = this.A0B;
        ShippingStyle shippingStyle2 = ((ShippingCommonParams) this.A0D).shippingStyle;
        ImmutableMap immutableMap2 = c46934MWy2.A01;
        if (!immutableMap2.containsKey(shippingStyle2)) {
            shippingStyle2 = ShippingStyle.SIMPLE;
        }
        this.A0N = (InterfaceC50845OfH) ((MUU) immutableMap2.get(shippingStyle2)).A03.get();
    }

    public void A1X() {
        NMB nmb = this.A0a;
        ShippingCommonParams shippingCommonParams = (ShippingCommonParams) this.A0D;
        nmb.A04(shippingCommonParams.paymentsFlowStep, shippingCommonParams.paymentsLoggingSessionData, "payflows_click");
        this.A0A.A1a();
        if (TextUtils.isEmpty(null)) {
            return;
        }
        InterfaceC50570OZf.A00(this, null);
    }

    @Override // p000X.InterfaceC876245z
    public boolean Bqr() {
        if (!this.A0Y) {
            A1Q().finish();
            return true;
        }
        G5D g5d = new G5D(getString(2132033125), getString(2132033130));
        g5d.A03 = null;
        g5d.A04 = getString(2132033124);
        g5d.A05 = true;
        ConfirmActionParams confirmActionParams = new ConfirmActionParams(g5d);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable(ECE.A00(468), confirmActionParams);
        bundleA0G.putBoolean(ECE.A00(554), true);
        PaymentsConfirmDialogFragment paymentsConfirmDialogFragment = new PaymentsConfirmDialogFragment();
        paymentsConfirmDialogFragment.setArguments(bundleA0G);
        paymentsConfirmDialogFragment.A00 = new NvK(this, 11);
        NMB nmb = this.A0a;
        ShippingCommonParams shippingCommonParams = (ShippingCommonParams) this.A0D;
        nmb.A02(null, shippingCommonParams.paymentsFlowStep, shippingCommonParams.paymentsLoggingSessionData, shippingCommonParams.paymentItemType);
        paymentsConfirmDialogFragment.A0x(this.mFragmentManager, "shipping_added_confirm_dialog");
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-2113547520);
        boolean zA04 = A04();
        int i = C01932._name_removed__res_0x7f1e071e;
        if (zA04) {
            i = C01932._name_removed__res_0x7f1e07d4;
        }
        View viewA0C = ECF.A0C(layoutInflater.cloneInContext(this.A0V), viewGroup, i);
        C0DX.A08(-1781844232, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(830599594);
        this.A09 = null;
        ListenableFuture listenableFuture = this.A0T;
        if (listenableFuture != null) {
            listenableFuture.cancel(true);
            this.A0T = null;
        }
        super.onDestroy();
        C0DX.A08(964491038, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        Country country = this.A04;
        if (country != null) {
            bundle.putParcelable("selected_country", country);
        }
        bundle.putBoolean("text_changed_flag", this.A0Y);
        super.onSaveInstanceState(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:177:0x04a3  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        AddressTypeAheadTextView addressTypeAheadTextView;
        int i;
        String str;
        C0M4 c0m4;
        C47820Mon c47820Mon;
        MailingAddress mailingAddress;
        super.onViewCreated(view, bundle);
        if (bundle != null) {
            this.A04 = (Country) bundle.getParcelable("selected_country");
            this.A0Y = bundle.getBoolean("text_changed_flag");
        }
        if (NOr.A01()) {
            this.A0I = (PaymentFormEditTextView) AbstractC07540Bh.A01(this.mView, R.id._name_removed__res_0x7f0b0c46);
        }
        this.A0J = (PaymentFormEditTextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0f3c);
        this.A0E = (PaymentFormEditTextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b00b9);
        this.A0F = (PaymentFormEditTextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b00ba);
        this.A0H = (PaymentFormEditTextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0468);
        this.A0K = (PaymentFormEditTextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b152b);
        this.A0G = (PaymentFormEditTextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0228);
        this.A08 = (PaymentsCountrySelectorView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b05da);
        this.A00 = (LinearLayout) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1480);
        this.A01 = (ProgressBar) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1482);
        this.A02 = (AddressTypeAheadTextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b00bd);
        if (A04()) {
            this.A0Q = (FbTextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0f3d);
            this.A0O = (FbTextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b00be);
            this.A0P = (FbTextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0469);
            this.A0R = (FbTextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b152c);
            this.A0S = (FbTextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b18ed);
        }
        if (AbstractC272018e.A05(66265) != null) {
            this.A0J.A0l(((User) AbstractC272018e.A05(66265)).A0a.A00());
        }
        PaymentFormEditTextView paymentFormEditTextView = this.A0K;
        C59130Tii c59130Tii = this.A0M;
        Country country = Country.A01;
        paymentFormEditTextView.A0k(country.equals(c59130Tii.A00) ? 2 : Integer.MAX_VALUE);
        this.A0G.A0k(this.A0N.Ay2(this.A04));
        if (bundle == null && (mailingAddress = ((ShippingCommonParams) this.A0D).mailingAddress) != null) {
            String str2 = ((SimpleMailingAddress) mailingAddress).mAddressee;
            if (str2 != null) {
                this.A0J.A0l(str2);
            }
            AddressTypeAheadTextView addressTypeAheadTextView2 = this.A02;
            if (addressTypeAheadTextView2 != null) {
                addressTypeAheadTextView2.A06.setText(((SimpleMailingAddress) mailingAddress).mStreet);
            }
            SimpleMailingAddress simpleMailingAddress = (SimpleMailingAddress) mailingAddress;
            this.A0E.A0l(simpleMailingAddress.mStreet);
            this.A0F.A0l(simpleMailingAddress.mBuilding);
            this.A0H.A0l(simpleMailingAddress.mCityName);
            this.A0K.A0l(simpleMailingAddress.mRegionName);
            this.A0G.A0l(simpleMailingAddress.mPostalCode);
        }
        ShippingCommonParams shippingCommonParams = (ShippingCommonParams) this.A0D;
        if (!shippingCommonParams.paymentsFormDecoratorParams.shouldHideTitleBar && (c47820Mon = this.A09) != null) {
            String string = getString(shippingCommonParams.mailingAddress == null ? 2132033094 : 2132033104);
            ShippingAddressActivity shippingAddressActivity = c47820Mon.A00;
            if (shippingAddressActivity.A05 != null) {
                TextView textView = (TextView) AbstractC44810L6p.A06(shippingAddressActivity.getLayoutInflater(), C01932._name_removed__res_0x7f1e0293);
                textView.setText(string);
                shippingAddressActivity.A05.A0I(textView);
            } else {
                C48632NDi c48632NDi = shippingAddressActivity.A01;
                shippingAddressActivity.A2g();
                ShippingParams shippingParams = c48632NDi.A01;
                if (shippingParams != null) {
                    PaymentsTitleBarTitleStyle paymentsTitleBarTitleStyle = ((ShippingCommonParams) shippingParams).paymentsDecoratorParams.paymentsTitleBarTitleStyle;
                    PaymentsTitleBarTitleStyle paymentsTitleBarTitleStyle2 = PaymentsTitleBarTitleStyle.A03;
                    if (paymentsTitleBarTitleStyle == paymentsTitleBarTitleStyle2) {
                        c48632NDi.A02.A03.A00(paymentsTitleBarTitleStyle2, string, 0);
                        C48632NDi.A00(c48632NDi);
                        c48632NDi.A03 = c48632NDi.A02.A06;
                    } else {
                        c48632NDi.A03.D5Z(string);
                    }
                }
            }
        }
        ShippingCommonParams shippingCommonParams2 = (ShippingCommonParams) this.A0D;
        if (!shippingCommonParams2.paymentsFormDecoratorParams.shouldHideFooter) {
            C46934MWy c46934MWy = this.A0B;
            ShippingStyle shippingStyle = shippingCommonParams2.shippingStyle;
            if (shippingStyle == ShippingStyle.TXN_HUB) {
                c0m4 = c46934MWy.A00;
            } else {
                ImmutableMap immutableMap = c46934MWy.A01;
                if (!immutableMap.containsKey(shippingStyle)) {
                    shippingStyle = ShippingStyle.SIMPLE;
                }
                c0m4 = ((MUU) immutableMap.get(shippingStyle)).A02;
            }
            InterfaceC50521OWp interfaceC50521OWp = (InterfaceC50521OWp) c0m4.get();
            interfaceC50521OWp.D2e(this.A0b);
            FbUserSession fbUserSession = this.A03;
            AnonymousClass066.A00(fbUserSession);
            OS4 os4ApL = interfaceC50521OWp.ApL(this.A00, fbUserSession, this.A0D);
            this.A0L = os4ApL;
            this.A00.addView((View) os4ApL);
        }
        LT1 lt1 = (LT1) getChildFragmentManager().A0a("shipping_address_form_input_controller_fragment_tag");
        this.A0A = lt1;
        if (lt1 == null) {
            ShippingParams shippingParams2 = this.A0D;
            LT1 lt12 = new LT1();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("extra_shipping_address_params", shippingParams2);
            lt12.setArguments(bundleA0G);
            this.A0A = lt12;
            C0A7 c0a7A0L = AbstractC22358AkJ.A0L(this);
            c0a7A0L.A0R(this.A0A, "shipping_address_form_input_controller_fragment_tag");
            c0a7A0L.A06();
        }
        LT1 lt13 = this.A0A;
        lt13.A0L = this.A0M;
        lt13.A0M = this.A0N;
        PaymentFormEditTextView paymentFormEditTextView2 = this.A0J;
        AddressTypeAheadTextView addressTypeAheadTextView3 = this.A02;
        PaymentFormEditTextView paymentFormEditTextView3 = this.A0E;
        PaymentFormEditTextView paymentFormEditTextView4 = this.A0F;
        PaymentFormEditTextView paymentFormEditTextView5 = this.A0H;
        PaymentFormEditTextView paymentFormEditTextView6 = this.A0K;
        PaymentFormEditTextView paymentFormEditTextView7 = this.A0G;
        FbTextView fbTextView = this.A0Q;
        FbTextView fbTextView2 = this.A0O;
        FbTextView fbTextView3 = this.A0P;
        FbTextView fbTextView4 = this.A0R;
        FbTextView fbTextView5 = this.A0S;
        lt13.A0I = paymentFormEditTextView2;
        AbstractC44813L6s.A16(paymentFormEditTextView2, 8193);
        lt13.A00 = addressTypeAheadTextView3;
        lt13.A0P = fbTextView;
        lt13.A0N = fbTextView2;
        lt13.A0O = fbTextView3;
        lt13.A0Q = fbTextView4;
        lt13.A0R = fbTextView5;
        if (addressTypeAheadTextView3 != null) {
            addressTypeAheadTextView3.A06.setInputType(8193);
        }
        lt13.A0E = paymentFormEditTextView3;
        AbstractC44813L6s.A16(paymentFormEditTextView3, 8193);
        lt13.A0F = paymentFormEditTextView4;
        AbstractC44813L6s.A16(paymentFormEditTextView4, 8193);
        lt13.A0H = paymentFormEditTextView5;
        AbstractC44813L6s.A16(paymentFormEditTextView5, 8193);
        lt13.A0J = paymentFormEditTextView6;
        AbstractC44813L6s.A16(paymentFormEditTextView6, 4097);
        lt13.A0G = paymentFormEditTextView7;
        this.A0A.A0C = new C47823Moq(this);
        C45145LSw c45145LSw = (C45145LSw) getChildFragmentManager().A0a("country_selector_component_controller_tag");
        this.A07 = c45145LSw;
        if (c45145LSw == null) {
            HashSet hashSetA0x = AnonymousClass001.A0x();
            PaymentItemType paymentItemType = ((ShippingCommonParams) this.A0D).paymentItemType;
            C2N6.A07(paymentItemType, "paymentItemType");
            Country country2 = this.A04;
            C2N6.A07(country2, "selectedCountry");
            HashSet hashSetA0e = AbstractC93764aE.A0e("selectedCountry", hashSetA0x, hashSetA0x);
            PaymentsCountrySelectorViewParams paymentsCountrySelectorViewParams = new PaymentsCountrySelectorViewParams();
            C2N6.A07(paymentItemType, "paymentItemType");
            paymentsCountrySelectorViewParams.A01 = paymentItemType;
            paymentsCountrySelectorViewParams.A00 = country2;
            paymentsCountrySelectorViewParams.A02 = Collections.unmodifiableSet(hashSetA0e);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AnonymousClass066.A00(this.A03);
            Bundle bundleA0G2 = C18N.A0G();
            bundleA0G2.putParcelable("view_params", paymentsCountrySelectorViewParams);
            C45145LSw c45145LSw2 = new C45145LSw();
            c45145LSw2.setArguments(bundleA0G2);
            this.A07 = c45145LSw2;
            C0A7 c0a7A0L2 = AbstractC22358AkJ.A0L(this);
            c0a7A0L2.A0R(this.A07, "country_selector_component_controller_tag");
            c0a7A0L2.A06();
        }
        PaymentsCountrySelectorView paymentsCountrySelectorView = this.A08;
        C45145LSw c45145LSw3 = this.A07;
        C48045Msf c48045Msf = paymentsCountrySelectorView.A00;
        Preconditions.checkNotNull(c48045Msf);
        c48045Msf.A00 = c45145LSw3;
        c45145LSw3.A06.add(c48045Msf.A02);
        this.A07.A06.add(new C49692Nub(this));
        NNS nns = this.A06;
        AnonymousClass066.A00(nns);
        C48673NGf c48673NGfA03 = nns.A03(__redex_internal_original_name, MJh.A0u);
        Location location = c48673NGfA03 != null ? new Location(c48673NGfA03.A00) : new Location("");
        AddressTypeAheadParams addressTypeAheadParams = AddressTypeAheadParams.A02;
        FbUserSession fbUserSession2 = this.A03;
        AnonymousClass066.A00(fbUserSession2);
        ImmutableList immutableListA00 = NOr.A00(C18O.A0k(C1CO.A0B(fbUserSession2, 0), 36873462477946943L));
        AddressTypeAheadInput addressTypeAheadInput = new AddressTypeAheadInput();
        addressTypeAheadInput.A0A = false;
        addressTypeAheadInput.A07 = "checkout_typeahead_payment_tag";
        addressTypeAheadInput.A02 = addressTypeAheadParams;
        addressTypeAheadInput.A01 = location;
        addressTypeAheadInput.A06 = null;
        addressTypeAheadInput.A05 = "STREET_TYPEAHEAD";
        addressTypeAheadInput.A04 = "MESSENGER_TRANSPORTATION_ANDROID";
        addressTypeAheadInput.A03 = immutableListA00;
        addressTypeAheadInput.A00 = 3;
        addressTypeAheadInput.A09 = true;
        addressTypeAheadInput.A08 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AddressTypeAheadTextView addressTypeAheadTextView4 = this.A02;
        addressTypeAheadTextView4.A02 = addressTypeAheadInput;
        addressTypeAheadTextView4.A03.A00 = 3;
        addressTypeAheadTextView4.A05 = new C47822Mop(this);
        if (A04()) {
            PaymentFormEditTextView paymentFormEditTextView8 = this.A0I;
            if (paymentFormEditTextView8 != null) {
                paymentFormEditTextView8.A0h();
                PaymentFormEditTextView paymentFormEditTextView9 = this.A0I;
                if (paymentFormEditTextView9 != null) {
                    AbstractC44814L6t.A12(AbstractC93744aC.A05(this), paymentFormEditTextView9, 2132033108);
                    this.A0I.setVisibility(0);
                    ViewOnClickListenerC48816NbT.A00(this.A0I, this, new String[]{AbstractC93744aC.A05(this).getString(2132033109), AbstractC93744aC.A05(this).getString(2132033111), AbstractC93744aC.A05(this).getString(2132033110)}, 34);
                    MailingAddress mailingAddress2 = ((ShippingCommonParams) this.A0D).mailingAddress;
                    if (mailingAddress2 == null || (str = ((SimpleMailingAddress) mailingAddress2).mLabel) == null) {
                        this.A0I.A0l(AbstractC93744aC.A05(this).getString(2132033109));
                    } else {
                        this.A0I.A0l(str);
                    }
                }
            }
            this.A0J.A0h();
            this.A0E.A0h();
            this.A0F.A0h();
            this.A0H.A0h();
            this.A0K.A0h();
            this.A0G.A0h();
            this.A08.A0h();
            AddressTypeAheadTextView addressTypeAheadTextView5 = this.A02;
            addressTypeAheadTextView5.A09 = true;
            addressTypeAheadTextView5.setBackgroundResource(C01903.tetra_typeahead_background);
            Resources resources = addressTypeAheadTextView5.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(2132344837);
            addressTypeAheadTextView5.setPadding(dimensionPixelSize, resources.getDimensionPixelSize(2132344832), dimensionPixelSize, dimensionPixelSize);
            addressTypeAheadTextView5.A06.setTextSize(0, resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190033));
            addressTypeAheadTextView5.A06.setBackground(null);
            addressTypeAheadTextView5.A0m = true;
        }
        boolean zEquals = country.equals(this.A04);
        PaymentFormEditTextView paymentFormEditTextView10 = this.A0E;
        if (zEquals) {
            paymentFormEditTextView10.setVisibility(8);
            addressTypeAheadTextView = this.A02;
            i = 0;
        } else {
            paymentFormEditTextView10.setVisibility(0);
            addressTypeAheadTextView = this.A02;
            i = 8;
        }
        addressTypeAheadTextView.setVisibility(i);
        if (((ShippingCommonParams) this.A0D).paymentsFormDecoratorParams.shouldStripPadding) {
            LinearLayout linearLayout = (LinearLayout) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b147f);
            this.A0W = linearLayout;
            linearLayout.setPadding(0, 0, 0, 0);
        }
        int iA0A = AbstractC44815L6u.A0Q(this, this.A0Z).A0A();
        AbstractC165617oR.A11(requireView(), iA0A);
        AbstractC165617oR.A11(AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b147f), iA0A);
        AbstractC165617oR.A11(AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b02cb), iA0A);
    }
}
