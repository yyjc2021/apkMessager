package com.facebook.messaging.authapplock;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.authapplock.baseactivity.AuthAppLockBaseActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.util.Iterator;
import p000X.AbstractC08940Hq;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC33231bW;
import p000X.AbstractC63092tJ;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C1WL;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C33709FuG;
import p000X.C34354GJp;
import p000X.C461120t;
import p000X.C48701NLn;
import p000X.C78273kL;
import p000X.ECJ;
import p000X.FhL;
import p000X.Fi3;
import p000X.FuH;
import p000X.InterfaceC78293kN;
import p000X.ViewOnClickListenerC34510Gai;

/* loaded from: classes7.dex */
public final class AuthAppLockActivity extends AuthAppLockBaseActivity implements InterfaceC78293kN {
    public View A00;
    public FbUserSession A01;
    public C78273kL A02;
    public Fi3 A03;
    public FuH A04;
    public C34354GJp A05;
    public final C273418w A08 = C273518x.A00(67647);
    public final C273418w A09 = C273518x.A00(67820);
    public final ColorDrawable A06 = new ColorDrawable();
    public final C273418w A07 = C273318u.A00(101070);

    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    @Override // com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A2n() {
        super.A2n();
        String str = "fbUserSession";
        if (((C461120t) C273418w.A0D(this.A08)).A07.get()) {
            C34354GJp c34354GJp = this.A05;
            if (c34354GJp == null) {
                str = "chatHeadsOpenActivityHelper";
            } else {
                FbUserSession fbUserSession = this.A01;
                if (fbUserSession != null) {
                    c34354GJp.A00(this, fbUserSession);
                    C33709FuG c33709FuG = (C33709FuG) C273418w.A0D(this.A07);
                    if (this.A01 != null) {
                    }
                }
            }
        } else {
            C33709FuG c33709FuG2 = (C33709FuG) C273418w.A0D(this.A07);
            if (this.A01 != null) {
                C273418w.A0C(c33709FuG2.A00).markerEnd(234886660, (short) 2);
                return;
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        String str;
        super.A31(bundle);
        this.A01 = AbstractC22361AkM.A0B(this);
        this.A03 = (Fi3) AbstractC272018e.A05(98498);
        this.A05 = (C34354GJp) AbstractC272018e.A05(100994);
        this.A02 = (C78273kL) AbstractC272018e.A05(99351);
        this.A04 = (FuH) AbstractC272018e.A05(101069);
        if (this.A03 == null) {
            str = "layoutResourceResolver";
        } else {
            setContentView(C01932._name_removed__res_0x7f1e008f);
            View viewRequireViewById = requireViewById(R.id._name_removed__res_0x7f0b018e);
            this.A00 = viewRequireViewById;
            if (viewRequireViewById != null) {
                viewRequireViewById.setBackground(this.A06);
                View viewRequireViewById2 = requireViewById(R.id._name_removed__res_0x7f0b0193);
                C24750yX.A0C(viewRequireViewById2);
                ViewOnClickListenerC34510Gai.A01(viewRequireViewById2, this, 8);
                return;
            }
            str = "container";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public void A3F() {
        String str;
        C1WL c1wl = (C1WL) C273418w.A0D(this.A09);
        Iterator it = AbstractC12100Xa.A0e(c1wl.A0C, c1wl.A0B).iterator();
        while (it.hasNext()) {
            ((AbstractC63092tJ) it.next()).A0I("app_lock_auth_begin");
        }
        C33709FuG c33709FuG = (C33709FuG) C273418w.A0D(this.A07);
        if (this.A01 == null) {
            str = "fbUserSession";
        } else {
            C273418w.A0C(c33709FuG.A00).markerStart(234886660);
            C78273kL c78273kL = this.A02;
            if (c78273kL != null) {
                c78273kL.A01(this, this, this);
                return;
            }
            str = "authenticator";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC36325HOa
    public void C3C(int i, String str) {
        C24750yX.A0G(str, 1);
        C18960nH.A0E("AuthAppLockActivity", AbstractC10760Rg.A0D(i, str));
        if (i == 10) {
            C273418w.A0C(((C33709FuG) C273418w.A0D(this.A07)).A00).markerEnd(234886660, (short) 4);
            return;
        }
        FuH fuH = this.A04;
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
            ECJ.A16(this.A08);
            C33709FuG c33709FuG = (C33709FuG) C273418w.A0D(this.A07);
            if (this.A01 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            C273418w.A0C(c33709FuG.A00).markerPoint(234886660, "app_lock_success");
            finish();
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        C273418w.A0C(((C33709FuG) C273418w.A0D(this.A07)).A00).markerEnd(234886660, (short) 4);
        finishAffinity();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() throws Throwable {
        int iA00 = C0DX.A00(95103891);
        super.onPause();
        if (!((C461120t) C273418w.A0D(this.A08)).A07.get()) {
            C78273kL c78273kL = this.A02;
            if (c78273kL == null) {
                C24750yX.A0O("authenticator");
                throw C0RU.createAndThrow();
            }
            C48701NLn c48701NLn = c78273kL.A01;
            if (c48701NLn != null) {
                c48701NLn.A01();
            }
        }
        C0DX.A07(722144993, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(140406650);
        super.onResume();
        if (((C461120t) C273418w.A0D(this.A08)).A07.get()) {
            finish();
        } else {
            this.A06.setColor(AbstractC33231bW.A00(getResources()) ? -16777216 : -1);
            A3F();
        }
        C0DX.A07(-1588853017, iA00);
    }

    @Override // p000X.InterfaceC36325HOa
    public void onSuccess() {
        C1WL c1wl = (C1WL) C273418w.A0D(this.A09);
        if (this.A01 != null) {
            Iterator it = AbstractC12100Xa.A0e(c1wl.A0C, c1wl.A0B).iterator();
            while (it.hasNext()) {
                ((AbstractC63092tJ) it.next()).A0I("app_lock_auth_end");
            }
            C33709FuG c33709FuG = (C33709FuG) C273418w.A0D(this.A07);
            if (this.A01 != null) {
                C273418w.A0C(c33709FuG.A00).markerPoint(234886660, "app_lock_success");
                finish();
                return;
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }
}
