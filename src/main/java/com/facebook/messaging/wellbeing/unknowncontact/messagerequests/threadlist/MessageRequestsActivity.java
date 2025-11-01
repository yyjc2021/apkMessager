package com.facebook.messaging.wellbeing.unknowncontact.messagerequests.threadlist;

import android.R;
import android.os.Bundle;
import android.view.ViewGroup;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22361AkM;
import p000X.C41161r5;

/* loaded from: classes7.dex */
public final class MessageRequestsActivity extends FbFragmentActivity {
    public C41161r5 A00;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        C41161r5 c41161r5 = this.A00;
        if (c41161r5 != null) {
            c41161r5.A06();
        }
        this.A00 = null;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A00 = C41161r5.A03((ViewGroup) requireViewById(R.id.content), BH4(), null, false);
        AbstractC22357AkI.A17(this, AbstractC22361AkM.A0B(this));
        setTitle(2132025945);
        setContentView(C01932._name_removed__res_0x7f1e040c);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        C41161r5 c41161r5 = this.A00;
        if (c41161r5 == null || !c41161r5.A07()) {
            super.onBackPressed();
            overridePendingTransition(com.facebook.orca.R.anim._name_removed__res_0x7f010068, com.facebook.orca.R.anim._name_removed__res_0x7f01006c);
        }
    }
}
