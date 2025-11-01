package com.facebook.messaging.zombification;

import android.content.Intent;
import android.os.Bundle;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.base.fragment.DefaultNavigableFragmentController;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.base.Preconditions;
import p000X.AbstractC08940Hq;
import p000X.AbstractC272018e;
import p000X.AbstractC44810L6p;
import p000X.AbstractC93744aC;
import p000X.C0DX;
import p000X.C272118f;
import p000X.C27427Cuu;
import p000X.C30781Pp;
import p000X.C49028NfJ;
import p000X.ECF;
import p000X.ECH;
import p000X.GDV;
import p000X.InterfaceC33671cR;
import p000X.InterfaceC78293kN;
import p000X.LSz;
import p000X.NEZ;
import p000X.NGg;

/* loaded from: classes9.dex */
public class MessengerOnlyPhoneReconfirmationActivity extends FbFragmentActivity implements InterfaceC33671cR, InterfaceC78293kN {
    public C30781Pp A00;
    public DefaultNavigableFragmentController A01;
    public NGg A02;
    public GDV A03;
    public FbSharedPreferences A04;
    public boolean A05;

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    public void A2d(Fragment fragment) {
        super.A2d(fragment);
        if (fragment instanceof LSz) {
            ((LSz) fragment).A01 = new C49028NfJ(this);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A02 = (NGg) AbstractC272018e.A05(132384);
        this.A03 = (GDV) C272118f.A01(99729);
        this.A00 = (C30781Pp) AbstractC272018e.A05(67074);
        this.A04 = ECH.A0W();
        if (bundle != null) {
            this.A05 = AbstractC44810L6p.A1S(bundle, "is_initialized");
        }
        setContentView(C01932._name_removed__res_0x7f1e0636);
        this.A01 = (DefaultNavigableFragmentController) BH4().A0X(R.id._name_removed__res_0x7f0b1128);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        if (this.A01.A1X()) {
            Window window = getWindow();
            Preconditions.checkNotNull(window);
            window.setSoftInputMode(2);
        } else {
            C27427Cuu c27427Cuu = (C27427Cuu) AbstractC93744aC.A0a(82421);
            A2g();
            c27427Cuu.A00(this);
            this.A05 = false;
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("is_initialized", this.A05);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        int iA00 = C0DX.A00(-274634782);
        super.onStart();
        if (!this.A05) {
            NGg nGg = this.A02;
            A2g();
            NGg.A00(ECF.A0H("phone_reconfirmation_launched_event"), nGg, null, null);
            NEZ nez = new NEZ(PhoneReconfirmationForkFragment.class);
            nez.A01(R.anim._name_removed__res_0x7f010037, R.anim._name_removed__res_0x7f010039, R.anim._name_removed__res_0x7f010037, R.anim._name_removed__res_0x7f010039);
            Intent intent = nez.A00;
            intent.putExtra("com.facebook.fragment.CLEAR_BACK_STACK", true);
            LSz.A02(intent, this.A01, null);
            this.A05 = true;
        }
        C0DX.A07(1763855684, iA00);
    }
}
