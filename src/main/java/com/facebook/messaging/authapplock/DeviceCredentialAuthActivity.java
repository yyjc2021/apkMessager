package com.facebook.messaging.authapplock;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C34354GJp;
import p000X.ECJ;
import p000X.FhL;
import p000X.FuH;

/* loaded from: classes7.dex */
public final class DeviceCredentialAuthActivity extends FbFragmentActivity {
    public FbUserSession A00;
    public FuH A01;
    public C34354GJp A02;
    public boolean A03;
    public final C273418w A04 = C273518x.A00(67647);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        String str;
        super.A2n();
        C34354GJp c34354GJp = this.A02;
        if (c34354GJp == null) {
            str = "chatHeadsOpenActivityHelper";
        } else {
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                c34354GJp.A00(this, fbUserSession);
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e04c6);
        this.A00 = AbstractC22361AkM.A0B(this);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
        this.A02 = (C34354GJp) AbstractC272018e.A05(100994);
        this.A01 = (FuH) AbstractC272018e.A05(101069);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == 1102) {
            ECJ.A16(this.A04);
        }
        finish();
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onRestoreInstanceState(bundle);
        this.A03 = bundle.getBoolean("DeviceCredentialLaunched");
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(1408615461);
        super.onResume();
        if (!this.A03) {
            FuH fuH = this.A01;
            if (fuH == null) {
                C24750yX.A0O("authLockStringResolver");
                throw C0RU.createAndThrow();
            }
            FhL.A00(this, fuH, 1102);
            this.A03 = true;
        }
        C0DX.A07(-2047245719, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("DeviceCredentialLaunched", this.A03);
    }
}
