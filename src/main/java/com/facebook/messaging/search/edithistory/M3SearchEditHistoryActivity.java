package com.facebook.messaging.search.edithistory;

import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22361AkM;
import p000X.C0A7;
import p000X.C18N;
import p000X.EVm;

/* loaded from: classes7.dex */
public final class M3SearchEditHistoryActivity extends FbFragmentActivity {
    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e0410);
        if (BH4().A0a("M3SearchEditHistoryActivity") == null) {
            EVm eVm = new EVm();
            eVm.setArguments(C18N.A0G());
            C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
            c0a7A0F.A0S(eVm, "M3SearchEditHistoryActivity", R.id._name_removed__res_0x7f0b13d1);
            c0a7A0F.A06();
        }
        AbstractC22357AkI.A17(this, AbstractC22361AkM.A0B(this));
    }
}
