package com.facebook.messaging.internalprefs.fxpf;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import p000X.A8B;
import p000X.C24750yX;

/* loaded from: classes5.dex */
public final class FXPFDebugActivity extends FbFragmentActivity {
    public final FragmentActivity A00 = this;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e0258);
        View viewFindViewById = findViewById(R.id._name_removed__res_0x7f0b0c53);
        C24750yX.A0C(viewFindViewById);
        A8B.A01(viewFindViewById, this, 15);
        View viewFindViewById2 = findViewById(R.id._name_removed__res_0x7f0b0c52);
        C24750yX.A0C(viewFindViewById2);
        A8B.A01(viewFindViewById2, this, 16);
        View viewFindViewById3 = findViewById(R.id._name_removed__res_0x7f0b0c51);
        C24750yX.A0C(viewFindViewById3);
        A8B.A01(viewFindViewById3, this, 17);
    }
}
