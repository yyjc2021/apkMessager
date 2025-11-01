package com.facebook.oxygen.preloads.integration.install.fb4a.silverstone;

import android.R;
import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22362AkN;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C23073Awe;
import p000X.C34415GQg;
import p000X.CD3;

/* loaded from: classes6.dex */
public final class SilverstoneInstallActivity extends FbFragmentActivity {
    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        BH4().A1I(new C23073Awe(this, 16), false);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        int iA00 = C0DX.A00(1894995864);
        super.onCreate(bundle);
        C34415GQg c34415GQgA00 = C34415GQg.A00(getIntent().getBundleExtra("utm"));
        C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
        CD3 cd3 = new CD3();
        AbstractC22362AkN.A19(cd3, "utm", c34415GQgA00.A02());
        c0a7A0F.A0O(cd3, R.id.content);
        c0a7A0F.A06();
        C0DX.A07(-1635243689, iA00);
    }
}
