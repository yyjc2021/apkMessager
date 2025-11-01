package com.facebook.messaging.zombification;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.fragment.AbstractNavigableFragment;
import com.facebook.litho.LithoView;
import com.facebook.messaging.phoneconfirmation.protocol.RequestConfirmationCodeParams;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.phonenumbers.AsYouTypeFormatter;
import com.facebook.phonenumbers.NumberParseException;
import com.facebook.phonenumbers.PhoneNumberUtil;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.collect.ImmutableMap;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165617oR;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22360AkL;
import p000X.AbstractC272018e;
import p000X.AbstractC29281Ij;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.C0CO;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C106444zJ;
import p000X.C18O;
import p000X.C19p;
import p000X.C1QL;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C2R7;
import p000X.C48778Naq;
import p000X.C48780Nas;
import p000X.C48849Nc3;
import p000X.C49610NrP;
import p000X.C93914aV;
import p000X.C93934aX;
import p000X.ECF;
import p000X.ECJ;
import p000X.GD0;
import p000X.HTL;
import p000X.I00;
import p000X.InterfaceC83863v3;
import p000X.L77;
import p000X.LFS;
import p000X.LL8;
import p000X.MaV;
import p000X.NGg;
import p000X.ViewOnClickListenerC48815NbS;
import p000X.ViewOnClickListenerC48818NbV;

/* loaded from: classes9.dex */
public final class PhoneReconfirmationRequestCodeFragment extends AbstractNavigableFragment implements InterfaceC83863v3 {
    public InputMethodManager A00;
    public Button A01;
    public EditText A02;
    public EditText A03;
    public HTL A04;
    public GD0 A05;
    public C106444zJ A06;
    public NGg A07;
    public PhoneNumberUtil A08;
    public I00 A09;
    public String A0A;
    public String A0B;
    public boolean A0G;
    public TextView A0H;
    public C48780Nas A0I;
    public L77 A0J;
    public final C0M4 A0K = AbstractC44814L6t.A0J(this);
    public boolean A0C = false;
    public boolean A0E = false;
    public boolean A0F = false;
    public boolean A0D = false;

    public static void A01(PhoneReconfirmationRequestCodeFragment phoneReconfirmationRequestCodeFragment) {
        phoneReconfirmationRequestCodeFragment.A07.A03("phone_reconfirmation_request_code_screen", "phone_reconfirmation_request_code_continue_button_click_event");
        String strA0p = AbstractC22356AkH.A0p(phoneReconfirmationRequestCodeFragment.A03);
        String str = phoneReconfirmationRequestCodeFragment.A0A;
        LL8 ll8 = phoneReconfirmationRequestCodeFragment.A05.A01;
        if (ll8 == null || !ll8.A1T()) {
            phoneReconfirmationRequestCodeFragment.A07.A03("phone_reconfirmation_request_code_screen", "phone_reconfirmation_request_code_submit");
            phoneReconfirmationRequestCodeFragment.A05.A02(ECJ.A09(phoneReconfirmationRequestCodeFragment), RequestConfirmationCodeParams.A00(str, "", strA0p, phoneReconfirmationRequestCodeFragment.A06.A00.A04(C1QL.A2e)));
        }
    }

    public static void A02(PhoneReconfirmationRequestCodeFragment phoneReconfirmationRequestCodeFragment, String str, String str2) {
        phoneReconfirmationRequestCodeFragment.A0A = str;
        if (str == null || phoneReconfirmationRequestCodeFragment.getContext() == null) {
            return;
        }
        phoneReconfirmationRequestCodeFragment.A03.removeTextChangedListener(phoneReconfirmationRequestCodeFragment.A0I);
        String str3 = phoneReconfirmationRequestCodeFragment.A0A;
        Context applicationContext = phoneReconfirmationRequestCodeFragment.getContext().getApplicationContext();
        C48780Nas c48780Nas = new C48780Nas();
        c48780Nas.A01 = false;
        if (str3 == null) {
            throw new IllegalArgumentException();
        }
        c48780Nas.A00 = new AsYouTypeFormatter(str3, PhoneNumberUtil.getInstance(applicationContext));
        phoneReconfirmationRequestCodeFragment.A0I = c48780Nas;
        phoneReconfirmationRequestCodeFragment.A03.addTextChangedListener(c48780Nas);
        if (!AbstractC29281Ij.A0A(phoneReconfirmationRequestCodeFragment.A03.getText())) {
            EditText editText = phoneReconfirmationRequestCodeFragment.A03;
            editText.setText(editText.getText());
        }
        phoneReconfirmationRequestCodeFragment.A02.setText(str2);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A04 = AbstractC36435HSq.A0s(643);
        this.A08 = (PhoneNumberUtil) C272118f.A01(131168);
        this.A07 = (NGg) AbstractC272018e.A05(132384);
        this.A05 = (GD0) AbstractC165617oR.A0l(this, 100969);
        this.A00 = (InputMethodManager) AbstractC22356AkH.A0l(this, 131209);
        this.A06 = (C106444zJ) AbstractC272018e.A05(49228);
        this.A0J = (L77) C272118f.A01(65777);
        setHasOptionsMenu(true);
        FbUserSession fbUserSessionA09 = ECJ.A09(this);
        this.A05.A01(getContext(), this, fbUserSessionA09, new C49610NrP(fbUserSessionA09, this), 2132029769);
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "phone_reconfirmation_request_code_screen";
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(801563624);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e063b);
        C0DX.A08(1832795930, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return false;
        }
        AbstractC22359AkK.A1A(requireView(), this.A00);
        return A1Z();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        boolean z = this.A0G;
        String str = this.A0A;
        String str2 = this.A0B;
        bundle.putBoolean("use_same_phone_number", z);
        if (str != null) {
            bundle.putString("iso_country_code", str);
        }
        if (str2 != null) {
            bundle.putString("phone_number", str2);
        }
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        ((C19p) C272118f.A01(66011)).A05(this);
        this.A07.A02("phone_reconfirmation_request_code_screen");
        if (bundle != null || (bundle = this.mArguments) != null) {
            boolean z = bundle.getBoolean("use_same_phone_number");
            this.A0G = z;
            if (z) {
                C0CO.A04(bundle.containsKey("iso_country_code"));
                C0CO.A04(bundle.containsKey("phone_number"));
                this.A0A = bundle.getString("iso_country_code");
                this.A0B = bundle.getString("phone_number");
            }
        }
        TextView textViewA0G = AbstractC44812L6r.A0G(this, R.id._name_removed__res_0x7f0b15d0);
        this.A0H = textViewA0G;
        textViewA0G.setText(AbstractC22356AkH.A0q(this, AbstractC22360AkL.A0q(requireContext()), 2132030439));
        this.A02 = (EditText) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b05da);
        this.A03 = (EditText) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b112a);
        Button button = (Button) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b05a8);
        this.A01 = button;
        ViewOnClickListenerC48818NbV.A01(button, this, 114);
        this.A03.setOnEditorActionListener(new C48849Nc3(this, 3));
        LithoView lithoViewA0J = AbstractC22357AkI.A0J(this, R.id._name_removed__res_0x7f0b0ca0);
        C93934aX c93934aXA05 = C93914aV.A05(lithoViewA0J.A0A);
        c93934aXA05.A2c(false);
        c93934aXA05.A2T(ECF.A0v(this.A0K));
        c93934aXA05.A2S(2132030440);
        LFS.A00(c93934aXA05, this, 12);
        AbstractC22355AkG.A1M(lithoViewA0J, c93934aXA05);
        ViewOnClickListenerC48815NbS.A01(this.A02, this, 0);
        C48778Naq.A00(this.A03, this, 17);
        if (this.A0G) {
            this.A03.setText(this.A0B);
            this.A03.setEnabled(false);
            this.A03.setFocusable(false);
            String str = this.A0A;
            A02(this, str, AbstractC10760Rg.A0h(str, " +", this.A08.getCountryCodeForRegion(str)));
            this.A02.setEnabled(false);
        } else {
            this.A0C = false;
            AbstractC272018e.A05(148013);
            ((C19p) C272118f.A01(66011)).A05(this);
            Context context = getContext();
            C24750yX.A0G(context, 0);
            boolean zA00 = MaV.A00(context);
            String str2 = StrictModeDI.empty;
            if (zA00) {
                String str3 = (String) AbstractC165617oR.A0l(this, 114745);
                String str4 = (String) AbstractC165617oR.A0l(this, 69224);
                ImmutableMap.Builder builderA0O = C18O.A0O();
                String str5 = StrictModeDI.empty;
                if (str4 != null) {
                    str5 = str4;
                }
                builderA0O.put("phone_number", str5);
                if (str3 != null) {
                    str2 = str3;
                }
                builderA0O.put("country_code", str2);
                if (AbstractC29281Ij.A0A(str4) || AbstractC29281Ij.A0A(str3)) {
                    builderA0O.put("reason", "null phone number or country code");
                } else {
                    try {
                        this.A03.setText(String.valueOf(this.A08.parse(str4, str3).nationalNumber_));
                        EditText editText = this.A03;
                        editText.setSelection(AbstractC36437HSs.A0J(editText));
                        A02(this, str3, AbstractC10760Rg.A0h(str3, " +", this.A08.getCountryCodeForRegion(str3)));
                        this.A0C = true;
                    } catch (NumberParseException e) {
                        builderA0O.put("reason", e.getMessage());
                    }
                }
                boolean z2 = this.A0C;
                NGg nGg = this.A07;
                ImmutableMap immutableMapBuild = builderA0O.build();
                if (z2) {
                    nGg.A04("phone_reconfirmation_request_code_screen", "phone_reconfirmation_phone_number_prefill_result", immutableMapBuild);
                } else {
                    C2R7 c2r7A0A = AbstractC44815L6u.A0A("phone_reconfirmation_phone_number_prefill_result");
                    c2r7A0A.A0G("success", false);
                    NGg.A00(c2r7A0A, nGg, "phone_reconfirmation_request_code_screen", immutableMapBuild);
                }
            } else {
                ImmutableMap.Builder builderA0O2 = C18O.A0O();
                builderA0O2.put("phone_number", StrictModeDI.empty);
                builderA0O2.put("country_code", StrictModeDI.empty);
                ImmutableMap immutableMapA16 = ECF.A16(builderA0O2, "reason", "permissions not granted to read phone.");
                NGg nGg2 = this.A07;
                C2R7 c2r7A0A2 = AbstractC44815L6u.A0A("phone_reconfirmation_phone_number_prefill_result");
                c2r7A0A2.A0G("success", false);
                NGg.A00(c2r7A0A2, nGg2, "phone_reconfirmation_request_code_screen", immutableMapA16);
            }
        }
        this.A0E = true;
    }
}
