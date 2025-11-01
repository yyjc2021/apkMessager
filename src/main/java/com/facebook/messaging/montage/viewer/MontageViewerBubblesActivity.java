package com.facebook.messaging.montage.viewer;

import android.content.Context;
import android.os.Bundle;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C48202Ak;
import p000X.HMH;

/* loaded from: classes7.dex */
public final class MontageViewerBubblesActivity extends MontageViewerActivity implements HMH {
    public final C273418w A00 = C273318u.A01(this, 67037);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2z(Context context) {
        C24750yX.A0G(context, 0);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A34(Bundle bundle) {
        super.A34(bundle);
        if (((C48202Ak) C273418w.A0D(this.A00)).A01()) {
            return;
        }
        finish();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        if (((C48202Ak) C273418w.A0D(this.A00)).A01()) {
            return;
        }
        finish();
    }
}
