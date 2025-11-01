package com.facebook.messaging.locationsharing.p052ui;

import android.R;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.omnipicker.datamodel.M4OmnipickerParam;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Map;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.C0A7;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C32845FdD;
import p000X.EVP;
import p000X.FLD;
import p000X.GLM;
import p000X.GoR;

/* loaded from: classes7.dex */
public final class LocationSharingShareSheetActivity extends FbFragmentActivity {
    public EVP A00;

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    public void A2d(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        super.A2d(fragment);
        if (fragment instanceof EVP) {
            EVP evp = (EVP) fragment;
            this.A00 = evp;
            C24750yX.A0F(evp);
            evp.A00 = new GoR(this);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        FbUserSession fbUserSessionA0B = AbstractC22361AkM.A0B(this);
        String stringExtra = getIntent().getStringExtra(Property.SYMBOL_Z_ORDER_SOURCE);
        if (((C32845FdD) AbstractC272018e.A07(this, 99876)).A00(stringExtra) == null) {
            finish();
            return;
        }
        Serializable serializableExtra = getIntent().getSerializableExtra("params");
        if (serializableExtra == null) {
            throw AnonymousClass001.A0O();
        }
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) serializableExtra);
        C24750yX.A0C(immutableMapCopyOf);
        if (bundle == null) {
            Serializable serializableExtra2 = getIntent().getSerializableExtra("prepicked_users");
            C24750yX.A0K(serializableExtra2, "null cannot be cast to non-null type java.util.ArrayList<com.facebook.user.model.User>");
            ImmutableList immutableListA0d = C18N.A0d((ArrayList) serializableExtra2);
            C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
            GLM glm = new GLM();
            glm.A03(FLD.A0E);
            glm.A0N = true;
            glm.A0E = stringExtra;
            glm.A02 = immutableMapCopyOf;
            glm.A0Y = true;
            c0a7A0F.A0P(EVP.A01(new M4OmnipickerParam(glm), immutableListA0d, null), R.id.content);
            c0a7A0F.A06();
        }
        AbstractC22357AkI.A17(this, fbUserSessionA0B);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        EVP evp = this.A00;
        if (evp == null) {
            super.onBackPressed();
        } else {
            evp.Bqr();
        }
    }
}
