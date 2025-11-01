package com.facebook.zero.messenger.free;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC22357AkI;
import p000X.C0A7;
import p000X.C37778HxJ;

/* loaded from: classes7.dex */
public class FreeMessengerOptinPreferenceActivity extends FbFragmentActivity {
    public boolean A00 = false;

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    public void A2d(Fragment fragment) {
        super.A2d(fragment);
        if (fragment instanceof C37778HxJ) {
            this.A00 = true;
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e0829);
        if (this.A00) {
            return;
        }
        C37778HxJ c37778HxJ = new C37778HxJ();
        C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
        c0a7A0F.A0P(c37778HxJ, R.id._name_removed__res_0x7f0b18d5);
        c0a7A0F.A06();
        setTitle(2132022862);
    }
}
