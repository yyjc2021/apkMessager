package com.facebook.checkpoint;

import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.legacynavbar.LegacyNavigationBar;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22357AkI;
import p000X.C0A7;
import p000X.C272118f;
import p000X.C34176GAx;
import p000X.InterfaceC33671cR;
import p000X.LSv;

/* loaded from: classes7.dex */
public class CheckpointActivity extends FbFragmentActivity implements InterfaceC33671cR {
    public final C34176GAx A00 = (C34176GAx) C272118f.A01(101317);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        C34176GAx c34176GAx = this.A00;
        c34176GAx.A01 = null;
        c34176GAx.A02 = false;
        super.A2n();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        setContentView(C01932._name_removed__res_0x7f1e0115);
        ((LegacyNavigationBar) A2e(R.id._name_removed__res_0x7f0b1709)).D5Y(2132020058);
        if (bundle == null) {
            C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
            c0a7A0F.A0O(new LSv(), R.id._name_removed__res_0x7f0b044b);
            c0a7A0F.A06();
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
    }
}
