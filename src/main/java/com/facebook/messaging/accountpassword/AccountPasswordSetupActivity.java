package com.facebook.messaging.accountpassword;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165617oR;
import p000X.AbstractC22357AkI;
import p000X.AbstractC272018e;
import p000X.C0A7;
import p000X.C133746Pz;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C28231Dh;
import p000X.C33702Fu6;
import p000X.C34934Ghn;
import p000X.InterfaceC50409ORk;
import p000X.LT7;

/* loaded from: classes7.dex */
public class AccountPasswordSetupActivity extends FbFragmentActivity implements InterfaceC50409ORk {
    public LT7 A00;

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    public void A2d(Fragment fragment) {
        super.A2d(fragment);
        if (fragment instanceof LT7) {
            this.A00 = (LT7) fragment;
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e0036);
        if (this.A00 == null) {
            String string = (getIntent() == null || getIntent().getExtras() == null) ? null : getIntent().getExtras().getString("funnel_start_action");
            C33702Fu6 c33702Fu6 = new C33702Fu6(this);
            C34934Ghn c34934Ghn = (C34934Ghn) AbstractC272018e.A05(99728);
            c34934Ghn.A00 = c33702Fu6;
            A2g();
            c34934Ghn.A00();
            if (!C18P.A1Q(66275)) {
                C18O.A0D().DBI("AccountPasswordSetupActivity", AbstractC10760Rg.A0Z("Non-Messenger Only accessed password flow from entrypoint: ", string));
                if (isFinishing()) {
                    return;
                }
                AbstractC165617oR.A1T((C133746Pz) C28231Dh.A01(this, 49494), 2132023194);
                finish();
                return;
            }
            LT7 lt7 = new LT7();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("funnel_start_action", string);
            lt7.setArguments(bundleA0G);
            this.A00 = lt7;
            C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
            c0a7A0F.A0P(this.A00, R.id._name_removed__res_0x7f0b08f6);
            c0a7A0F.A06();
        }
    }
}
