package com.facebook.zero.messenger.semi.activity;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC22357AkI;
import p000X.C0A7;
import p000X.C24750yX;
import p000X.C47858MpT;
import p000X.M2R;

/* loaded from: classes9.dex */
public final class SemiFreeMessengerOptinPreferenceActivity extends FbFragmentActivity {
    public boolean A00;

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    public void A2d(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        super.A2d(fragment);
        if (fragment instanceof M2R) {
            this.A00 = true;
            ((M2R) fragment).A01 = new C47858MpT(this);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e0831);
        if (this.A00) {
            return;
        }
        C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
        c0a7A0F.A0P(new M2R(), R.id._name_removed__res_0x7f0b18de);
        c0a7A0F.A06();
        setTitle(2132032810);
    }
}
