package com.facebook.messaging.groups.create;

import android.app.Dialog;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.create.model.CreateGroupFragmentParams;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import p000X.AbstractC165617oR;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC35491g3;
import p000X.AbstractC48312Ay;
import p000X.AnonymousClass066;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C18N;
import p000X.C33919Fy8;
import p000X.C35125Gkz;
import p000X.ECF;
import p000X.EK2;
import p000X.EVq;
import p000X.InterfaceC90234Iy;

/* loaded from: classes7.dex */
public class CreateGroupFragmentDialog extends AbstractC48312Ay {
    public FbUserSession A00;
    public EVq A01;
    public CreateGroupFragmentParams A02;
    public C33919Fy8 A03;

    @Override // androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        if (fragment instanceof EVq) {
            EVq eVq = (EVq) fragment;
            this.A01 = eVq;
            eVq.A06 = new C35125Gkz(this);
            eVq.A0I = this.A03;
        }
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(979532634);
        super.onCreate(bundle);
        this.A00 = AbstractC35491g3.A00(this, (InterfaceC90234Iy) AbstractC165617oR.A0l(this, 65552));
        Bundle bundle2 = this.mArguments;
        AnonymousClass066.A00(bundle2);
        Parcelable parcelable = bundle2.getParcelable("create_group_fragment_params");
        AnonymousClass066.A00(parcelable);
        CreateGroupFragmentParams createGroupFragmentParams = (CreateGroupFragmentParams) parcelable;
        this.A02 = createGroupFragmentParams;
        boolean z = createGroupFragmentParams.A0M;
        int i = C01942._name_removed__res_0x7f1f0511;
        if (z) {
            i = C01942._name_removed__res_0x7f1f0512;
        }
        A0q(0, i);
        C0DX.A08(2017533091, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(625978786);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e046c);
        C0DX.A08(29695413, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-905103555);
        super.onResume();
        Dialog dialog = this.mDialog;
        AnonymousClass066.A00(dialog);
        dialog.setOnKeyListener(new EK2(this, 0));
        C0DX.A08(909272437, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (getChildFragmentManager().A0a("msgr_create_group_fragment") == null) {
            C0A7 c0a7A0L = AbstractC22358AkJ.A0L(this);
            CreateGroupFragmentParams createGroupFragmentParams = this.A02;
            EVq eVq = new EVq();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("create_group_fragment_params", createGroupFragmentParams);
            eVq.setArguments(bundleA0G);
            c0a7A0L.A0S(eVq, "msgr_create_group_fragment", R.id._name_removed__res_0x7f0b098a);
            c0a7A0L.A06();
        }
    }
}
