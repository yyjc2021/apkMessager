package com.facebook.messaging.authapplock;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.authapplock.baseactivity.AuthAppLockBaseActivity;
import p000X.AbstractC08940Hq;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18960nH;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C34354GJp;
import p000X.C461120t;
import p000X.C78273kL;
import p000X.ECJ;
import p000X.FhL;
import p000X.FuH;
import p000X.InterfaceC78293kN;

/* loaded from: classes7.dex */
public final class ChatHeadAuthAppLockActivity extends AuthAppLockBaseActivity implements InterfaceC78293kN {
    public C78273kL A00;
    public FbUserSession A01;
    public FuH A02;
    public C34354GJp A03;
    public final C273418w A04 = C273518x.A00(67647);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        String str;
        super.A2n();
        if (((C461120t) C273418w.A0D(this.A04)).A07.get()) {
            C34354GJp c34354GJp = this.A03;
            if (c34354GJp == null) {
                str = "chatHeadsOpenActivityHelper";
            } else {
                FbUserSession fbUserSession = this.A01;
                if (fbUserSession != null) {
                    c34354GJp.A00(this, fbUserSession);
                    return;
                }
                str = "fbUserSession";
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A01 = AbstractC22361AkM.A0B(this);
        this.A03 = (C34354GJp) AbstractC272018e.A05(100994);
        this.A00 = (C78273kL) AbstractC272018e.A05(99351);
        this.A02 = (FuH) AbstractC272018e.A05(101069);
    }

    @Override // p000X.InterfaceC36325HOa
    public void C3C(int i, String str) {
        C24750yX.A0G(str, 1);
        C18960nH.A0E("ChatHeadAppLockActvity", AbstractC10760Rg.A0D(i, str));
        if (i == 10) {
            finish();
            return;
        }
        FuH fuH = this.A02;
        if (fuH == null) {
            C24750yX.A0O("authLockStringResolver");
            throw C0RU.createAndThrow();
        }
        FhL.A00(this, fuH, 211);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 211 && i2 == -1) {
            ECJ.A16(this.A04);
        }
        finish();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        finishAffinity();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(-1908258707);
        super.onResume();
        if (((C461120t) C273418w.A0D(this.A04)).A07.get()) {
            finish();
        } else {
            C78273kL c78273kL = this.A00;
            if (c78273kL == null) {
                C24750yX.A0O("authenticator");
                throw C0RU.createAndThrow();
            }
            c78273kL.A01(this, this, this);
        }
        C0DX.A07(1855142777, iA00);
    }

    @Override // p000X.InterfaceC36325HOa
    public void onSuccess() {
        finish();
    }
}
