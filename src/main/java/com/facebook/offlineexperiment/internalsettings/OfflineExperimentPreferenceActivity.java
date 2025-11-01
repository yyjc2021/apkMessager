package com.facebook.offlineexperiment.internalsettings;

import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import p000X.C0A7;
import p000X.C0X0;
import p000X.C37750Hwq;
import p000X.InterfaceC44113KrJ;

/* loaded from: classes8.dex */
public class OfflineExperimentPreferenceActivity extends FbFragmentActivity implements InterfaceC44113KrJ {
    public C0X0 A00;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A00 = BH4();
        C37750Hwq c37750Hwq = new C37750Hwq();
        C0A7 c0a7 = new C0A7(this.A00);
        c0a7.A0O(c37750Hwq, R.id._name_removed__res_0x7f0b0fc2);
        c0a7.A06();
        setContentView(C01932._name_removed__res_0x7f1e053e);
    }
}
