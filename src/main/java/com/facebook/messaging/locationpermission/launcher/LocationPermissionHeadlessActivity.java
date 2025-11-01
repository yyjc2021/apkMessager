package com.facebook.messaging.locationpermission.launcher;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.locationpermission.LocationPermissionRequest;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC38772IYj;
import p000X.AbstractC47207MeG;
import p000X.C0RU;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C28291Dn;
import p000X.C34354GJp;
import p000X.C41816Jo9;
import p000X.C42545KBr;
import p000X.N3H;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class LocationPermissionHeadlessActivity extends FbFragmentActivity {
    public FbUserSession A00;
    public N3H A01;

    public static final void A1A(LocationPermissionHeadlessActivity locationPermissionHeadlessActivity) {
        ((C28291Dn) C272118f.A01(131200)).A02(new Intent("com.facebook.orca.location.permission.ACTION_FLOW_COMPLETE"));
        C34354GJp c34354GJp = (C34354GJp) AbstractC272018e.A05(100994);
        FbUserSession fbUserSession = locationPermissionHeadlessActivity.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        c34354GJp.A00(locationPermissionHeadlessActivity, fbUserSession);
        locationPermissionHeadlessActivity.finish();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        N3H n3h = this.A01;
        if (n3h != null) {
            n3h.A00();
            this.A01 = null;
        }
        super.A2n();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A00 = AbstractC22361AkM.A0B(this);
        LocationPermissionRequest locationPermissionRequest = (LocationPermissionRequest) getIntent().getParcelableExtra("location_permission_request");
        C272118f.A01(131140);
        if (locationPermissionRequest == null) {
            finish();
            return;
        }
        AbstractC272018e.A05(115410);
        if (this.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        AbstractC38772IYj abstractC38772IYjA00 = C41816Jo9.A00(this);
        this.A01 = abstractC38772IYjA00;
        C24750yX.A0F(abstractC38772IYjA00);
        abstractC38772IYjA00.A02(new C42545KBr(this, 2), locationPermissionRequest);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        AbstractC47207MeG.A00(this, intent, fbUserSession, i);
    }
}
