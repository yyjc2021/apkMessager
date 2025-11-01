package com.facebook.messaging.encryptedbackups.web2mobile.p047ui.activity;

import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.encryptedbackups.web2mobile.p047ui.fragment.Web2MobileResetFragment;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22364AkP;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C22832AsQ;
import p000X.C273418w;
import p000X.C36453HTn;

/* loaded from: classes6.dex */
public final class Web2MobileResetActivity extends FbFragmentActivity {
    public final C273418w A00 = AbstractC22354AkF.A0C();
    public final C0K4 A01 = C22832AsQ.A00(C0RG.A0C, this, 1);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e01ce);
        ((C36453HTn) this.A01.getValue()).A01(this);
        AbstractC22364AkP.A0s(new Web2MobileResetFragment(), this);
    }
}
