package com.facebook.workmessaging.fragment;

import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.resources.p103ui.FbFrameLayout;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.C0RG;

/* loaded from: classes7.dex */
public final class WorkMessagingFragmentWrapperActivity extends FbFragmentActivity {
    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        FbFrameLayout fbFrameLayout = new FbFrameLayout(this);
        fbFrameLayout.setId(R.id._name_removed__res_0x7f0b18ac);
        setContentView(fbFrameLayout);
        AbstractC22357AkI.A17(this, AbstractC22361AkM.A0B(this));
        if (bundle == null) {
            if (getIntent().getIntExtra("WMFragmentWrapper_FragmentKey", -1) == -1) {
                throw AnonymousClass001.A0P("You should pass WorkMessagingFragmentKey to WorkMessagingFragmentWrapperActivity");
            }
            C0RG.A00(6);
            getIntent().getBundleExtra("WMFragmentWrapper_FragmentArgs");
            getIntent().getStringExtra("WMFragmentWrapper_FragmentTag");
            AbstractC272018e.A05(147558);
            throw AnonymousClass001.A0P("Not Implemented");
        }
    }
}
