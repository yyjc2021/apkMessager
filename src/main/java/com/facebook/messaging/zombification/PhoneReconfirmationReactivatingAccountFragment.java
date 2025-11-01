package com.facebook.messaging.zombification;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.fragment.AbstractNavigableFragment;
import com.facebook.messaging.phoneconfirmation.protocol.PhoneNumberParam;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.user.model.User;
import com.facebook.widget.listview.EmptyListViewItem;
import p000X.AbstractC22352AkD;
import p000X.AbstractC272018e;
import p000X.AbstractC44811L6q;
import p000X.AnonymousClass001;
import p000X.AnonymousClass497;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C1DM;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C47774Mny;
import p000X.C48395N2m;
import p000X.C48c;
import p000X.ECF;
import p000X.ECJ;
import p000X.InterfaceC83863v3;
import p000X.LL8;
import p000X.N1H;
import p000X.NGg;

/* loaded from: classes9.dex */
public final class PhoneReconfirmationReactivatingAccountFragment extends AbstractNavigableFragment implements InterfaceC83863v3 {
    public AnonymousClass497 A00;
    public PhoneNumberParam A01;
    public NGg A02;
    public String A03;
    public LL8 A04;
    public C47774Mny A05;
    public EmptyListViewItem A06;
    public final C0M4 A07 = ECF.A0V(this, 49310);

    public static void A01(PhoneReconfirmationReactivatingAccountFragment phoneReconfirmationReactivatingAccountFragment) {
        FbUserSession fbUserSessionA09 = ECJ.A09(phoneReconfirmationReactivatingAccountFragment);
        phoneReconfirmationReactivatingAccountFragment.A02.A04("phone_reconfirmation_reactivating_account_screen", "phone_reconfirmation_reactivate_account_result", null);
        C47774Mny c47774Mny = phoneReconfirmationReactivatingAccountFragment.A05;
        PhoneNumberParam phoneNumberParam = phoneReconfirmationReactivatingAccountFragment.A01;
        boolean zA0V = C24750yX.A0V(fbUserSessionA09, phoneNumberParam);
        C48395N2m c48395N2m = c47774Mny.A00;
        String str = phoneNumberParam.A00;
        String str2 = phoneNumberParam.A01;
        C48c c48cEdit = C273418w.A0B(c48395N2m.A00).edit();
        c48cEdit.CkF(C1DM.A7m, str);
        c48cEdit.CkF(C1DM.A7l, str2);
        C18N.A1I(c48cEdit, C1DM.A7W, zA0V);
        Intent intentA08 = AnonymousClass001.A08("phone_reconfirmation_complete");
        intentA08.putExtra("complete_method", "phone_number_reconfirmed");
        phoneReconfirmationReactivatingAccountFragment.A1Y(intentA08);
    }

    public static void A02(PhoneReconfirmationReactivatingAccountFragment phoneReconfirmationReactivatingAccountFragment) {
        User userAwz = phoneReconfirmationReactivatingAccountFragment.A00.Awz();
        if (userAwz != null && !userAwz.A2A) {
            A01(phoneReconfirmationReactivatingAccountFragment);
        }
        if (phoneReconfirmationReactivatingAccountFragment.A04.A1T()) {
            return;
        }
        phoneReconfirmationReactivatingAccountFragment.A02.A03("phone_reconfirmation_reactivating_account_screen", "phone_reconfirmation_reactivate_account_submit");
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("phoneNumber", phoneReconfirmationReactivatingAccountFragment.A01);
        bundleA0G.putString("confirmationCode", phoneReconfirmationReactivatingAccountFragment.A03);
        phoneReconfirmationReactivatingAccountFragment.A04.A1R(bundleA0G, ECJ.A09(phoneReconfirmationReactivatingAccountFragment), C18M.A00(554));
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A05 = (C47774Mny) AbstractC272018e.A05(98650);
        this.A02 = (NGg) AbstractC272018e.A05(132384);
        this.A00 = (AnonymousClass497) C272118f.A01(65648);
        LL8 ll8A08 = AbstractC44811L6q.A08(this, "reactivateAccountFragment");
        this.A04 = ll8A08;
        N1H.A00(ll8A08, this, 9);
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "phone_reconfirmation_reactivating_account_screen";
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-572991087);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0639);
        C0DX.A08(-1415250096, iA02);
        return viewA0C;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        PhoneNumberParam phoneNumberParam = this.A01;
        String str = this.A03;
        bundle.putParcelable("phoneNumber", phoneNumberParam);
        bundle.putString("confirmationCode", str);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        C18O.A0C().A05(this);
        this.A02.A02("phone_reconfirmation_reactivating_account_screen");
        if (bundle != null || (bundle = this.mArguments) != null) {
            this.A01 = (PhoneNumberParam) bundle.getParcelable("phoneNumber");
            this.A03 = bundle.getString("confirmationCode");
        }
        EmptyListViewItem emptyListViewItem = (EmptyListViewItem) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b129c);
        this.A06 = emptyListViewItem;
        emptyListViewItem.A0G(true);
    }
}
