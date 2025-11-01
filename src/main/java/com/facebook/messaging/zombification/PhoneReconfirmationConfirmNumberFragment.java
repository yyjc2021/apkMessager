package com.facebook.messaging.zombification;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.fragment.AbstractNavigableFragment;
import com.facebook.litho.LithoView;
import com.facebook.messaging.phoneconfirmation.protocol.PhoneNumberParam;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.splitinput.SplitFieldCodeInputView;
import p000X.AbstractC165617oR;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC272018e;
import p000X.AbstractC29281Ij;
import p000X.AbstractC36437HSs;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44814L6t;
import p000X.C0CO;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C106444zJ;
import p000X.C125865w9;
import p000X.C1QL;
import p000X.C272118f;
import p000X.C30841Pv;
import p000X.C34820Gfu;
import p000X.C45213LZx;
import p000X.C46960MYe;
import p000X.C47784MoC;
import p000X.C49611NrQ;
import p000X.C49844O0w;
import p000X.C93914aV;
import p000X.C93934aX;
import p000X.ECF;
import p000X.ECJ;
import p000X.GD0;
import p000X.InterfaceC83863v3;
import p000X.LFS;
import p000X.LL8;
import p000X.MSW;
import p000X.N1H;
import p000X.NGg;
import p000X.ViewOnClickListenerC48798NbB;

/* loaded from: classes9.dex */
public final class PhoneReconfirmationConfirmNumberFragment extends AbstractNavigableFragment implements InterfaceC83863v3 {
    public Button A00;
    public TextView A01;
    public C46960MYe A02;
    public FbUserSession A03;
    public LL8 A04;
    public MSW A05;
    public GD0 A06;
    public PhoneNumberParam A07;
    public C106444zJ A08;
    public NGg A09;
    public C125865w9 A0A;
    public SplitFieldCodeInputView A0B;
    public String A0C;
    public boolean A0D;
    public InputMethodManager A0E;
    public final C0M4 A0F = AbstractC44814L6t.A0J(this);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A0E = (InputMethodManager) AbstractC22356AkH.A0l(this, 131209);
        this.A09 = (NGg) AbstractC272018e.A05(132384);
        this.A02 = (C46960MYe) C272118f.A01(101240);
        this.A06 = (GD0) AbstractC165617oR.A0l(this, 100969);
        this.A05 = (MSW) AbstractC165617oR.A0l(this, 132385);
        this.A08 = (C106444zJ) AbstractC272018e.A05(49228);
        this.A0A = (C125865w9) AbstractC22356AkH.A0l(this, 49309);
        this.A03 = ECJ.A09(this);
        if (bundle != null || (bundle = this.mArguments) != null) {
            if (bundle.containsKey("phone_number")) {
                this.A07 = (PhoneNumberParam) bundle.getParcelable("phone_number");
            }
            if (bundle.containsKey("identifier")) {
                this.A0C = bundle.getString("identifier");
            }
            this.A0D = AbstractC44810L6p.A1S(bundle, "for_login_approvals");
        }
        if (this.A0D) {
            C0CO.A04(AbstractC44810L6p.A1U(this.A0C));
        } else {
            C0CO.A02(this.A07);
        }
        setHasOptionsMenu(true);
        LL8 ll8A08 = AbstractC44811L6q.A08(this, "mAuthenticateOperation");
        this.A04 = ll8A08;
        N1H.A00(ll8A08, this, 7);
        ll8A08.A1S(new C34820Gfu(getContext(), 2132024909));
        GD0 gd0 = this.A06;
        Context context = getContext();
        C49611NrQ c49611NrQ = new C49611NrQ(this, 2);
        FbUserSession fbUserSession = this.A03;
        C0CO.A02(fbUserSession);
        gd0.A01(context, this, fbUserSession, c49611NrQ, 2132029769);
        MSW msw = this.A05;
        FbUserSession fbUserSession2 = this.A03;
        C0CO.A02(fbUserSession2);
        msw.A01 = new C47784MoC(this);
        LL8 ll8A082 = AbstractC44811L6q.A08(this, "confirmPhoneNumberOperation");
        msw.A00 = ll8A082;
        ll8A082.A00 = new C45213LZx(msw, fbUserSession2, 2);
        ll8A082.A1S(new C34820Gfu(getContext(), 2132029770));
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return this.A0D ? "phone_reconfirmation_fb_login_approval_screen" : "phone_reconfirmation_confirm_number_screen";
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(2025344005);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0637);
        C0DX.A08(816612118, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            return A1Z();
        }
        return false;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        PhoneNumberParam phoneNumberParam = this.A07;
        String str = this.A0C;
        boolean z = this.A0D;
        if (phoneNumberParam != null) {
            bundle.putParcelable("phone_number", phoneNumberParam);
        }
        if (str != null) {
            bundle.putString("identifier", str);
        }
        bundle.putBoolean("for_login_approvals", z);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String strA04;
        super.onViewCreated(view, bundle);
        NGg nGg = this.A09;
        C0CO.A02(this.A03);
        nGg.A02(AYw());
        this.A01 = AbstractC44812L6r.A0G(this, R.id._name_removed__res_0x7f0b1127);
        this.A0B = (SplitFieldCodeInputView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b101d);
        this.A00 = (Button) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1020);
        this.A01.setText(getString(2132017849));
        this.A00.setVisibility(AbstractC36437HSs.A04(this.A0D ? 1 : 0));
        C106444zJ c106444zJ = this.A08;
        C0CO.A02(this.A03);
        C30841Pv c30841Pv = c106444zJ.A00;
        C1QL c1ql = C1QL.A2e;
        if (AbstractC29281Ij.A0A(c30841Pv.A04(c1ql))) {
            strA04 = "";
        } else {
            C106444zJ c106444zJ2 = this.A08;
            C0CO.A02(this.A03);
            strA04 = c106444zJ2.A00.A04(c1ql);
        }
        this.A00.setOnClickListener(new ViewOnClickListenerC48798NbB(strA04, this, 3));
        LithoView lithoViewA0J = AbstractC22357AkI.A0J(this, R.id._name_removed__res_0x7f0b0ca0);
        C93934aX c93934aXA05 = C93914aV.A05(lithoViewA0J.A0A);
        c93934aXA05.A2c(false);
        c93934aXA05.A2T(ECF.A0v(this.A0F));
        c93934aXA05.A2S(2132029761);
        LFS.A00(c93934aXA05, this, 10);
        AbstractC22355AkG.A1M(lithoViewA0J, c93934aXA05);
        SplitFieldCodeInputView splitFieldCodeInputView = this.A0B;
        splitFieldCodeInputView.A07 = new C49844O0w(this);
        splitFieldCodeInputView.requestFocus();
        this.A0E.toggleSoftInput(1, 0);
    }
}
