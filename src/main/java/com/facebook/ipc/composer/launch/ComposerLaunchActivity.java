package com.facebook.ipc.composer.launch;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC41170JdK;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C273418w;
import p000X.C273518x;

/* loaded from: classes8.dex */
public final class ComposerLaunchActivity extends FbFragmentActivity {
    public final C273418w A00 = C273518x.A00(82024);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        if (bundle == null) {
            AbstractC165627oS.A0L().A03(this);
            C273418w.A0G(this.A00);
            if (getIntent().getParcelableExtra("extra_ComposerLaunchActivity_configuration") == null) {
                throw AnonymousClass001.A0O();
            }
            AbstractC41170JdK.A00(getIntent().getStringExtra("extra_ComposerLaunchActivity_session_id"));
            AbstractC165607oQ.A1D(this, 2132024601, 1);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i != 0) {
            throw C18N.A0k();
        }
        setResult(i2, intent);
        finish();
    }
}
