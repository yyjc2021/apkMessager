package com.facebook.messaging.zombification;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.TextView;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.fragment.AbstractNavigableFragment;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbRadioButton;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22356AkH;
import p000X.AbstractC272018e;
import p000X.AbstractC44812L6r;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass066;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C48395N2m;
import p000X.ECF;
import p000X.ECJ;
import p000X.InterfaceC83863v3;
import p000X.NGg;
import p000X.ViewOnClickListenerC48818NbV;

/* loaded from: classes9.dex */
public final class PhoneReconfirmationForkFragment extends AbstractNavigableFragment implements InterfaceC83863v3 {
    public View A00;
    public View A01;
    public Button A02;
    public TextView A03;
    public TextView A04;
    public FbUserSession A05;
    public C48395N2m A06;
    public NGg A07;
    public FbRadioButton A08;
    public FbRadioButton A09;
    public TextView A0B;
    public final C0M4 A0C = C271818c.A00(99729);
    public boolean A0A = false;

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A05 = ECJ.A09(this);
        this.A07 = (NGg) AbstractC272018e.A05(132384);
        this.A06 = (C48395N2m) C272118f.A01(98808);
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "phone_reconfirmation_fork_screen";
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1991006315);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0638);
        C0DX.A08(1101969115, iA02);
        return viewA0C;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("use_same_number", this.A0A);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00f6  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        boolean z;
        super.onViewCreated(view, bundle);
        if (bundle != null) {
            this.A0A = bundle.getBoolean("use_same_number", false);
        }
        NGg nGg = this.A07;
        AnonymousClass066.A00(this.A05);
        nGg.A02("phone_reconfirmation_fork_screen");
        InputMethodManager inputMethodManager = (InputMethodManager) AbstractC22356AkH.A0l(this, 131209);
        if (view.getWindowToken() != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
        this.A0B = AbstractC44812L6r.A0G(this, R.id._name_removed__res_0x7f0b1707);
        this.A0B.setText(AbstractC22356AkH.A0q(this, this.A06.A01(""), 2132030437));
        this.A02 = (Button) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b05a8);
        this.A09 = (FbRadioButton) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1380);
        this.A01 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1382);
        this.A04 = AbstractC44812L6r.A0G(this, R.id._name_removed__res_0x7f0b1381);
        this.A08 = (FbRadioButton) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b06c3);
        this.A00 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b06c5);
        this.A03 = AbstractC44812L6r.A0G(this, R.id._name_removed__res_0x7f0b06c4);
        this.A09.setChecked(this.A0A);
        this.A04.setText(AbstractC22356AkH.A0q(this, AbstractC93744aC.A05(this).getString(2132026101), 2132030435));
        ViewOnClickListenerC48818NbV.A01(this.A01, this, MinidumpReader.MODULE_FULL_SIZE);
        this.A08.setChecked(!this.A0A);
        this.A03.setText(AbstractC22356AkH.A0q(this, AbstractC93744aC.A05(this).getString(2132026101), 2132030433));
        ViewOnClickListenerC48818NbV.A01(this.A00, this, 109);
        ViewOnClickListenerC48818NbV.A01(this.A02, this, 110);
        Button button = this.A02;
        if (!this.A09.isChecked()) {
            z = this.A08.isChecked();
        }
        button.setEnabled(z);
    }
}
