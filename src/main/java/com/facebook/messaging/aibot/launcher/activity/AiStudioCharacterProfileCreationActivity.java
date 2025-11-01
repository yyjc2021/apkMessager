package com.facebook.messaging.aibot.launcher.activity;

import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22363AkO;
import p000X.AbstractC76793hO;
import p000X.C0K4;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C22782ArZ;
import p000X.C23356B5c;
import p000X.C273418w;
import p000X.C29676DwV;
import p000X.C2ON;
import p000X.C41161r5;
import p000X.C62112rg;
import p000X.DA3;

/* loaded from: classes6.dex */
public final class AiStudioCharacterProfileCreationActivity extends FbFragmentActivity {
    public C41161r5 A00;
    public final C273418w A01 = AbstractC22354AkF.A0R();
    public final C0K4 A02 = AbstractC22352AkD.A0C(C22782ArZ.A01(this, 26), C22782ArZ.A01(this, 27), C29676DwV.A00(this, null, 33), AbstractC22355AkG.A10());

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        C41161r5 c41161r5 = this.A00;
        if (c41161r5 == null) {
            AbstractC22352AkD.A16();
            throw C0RU.createAndThrow();
        }
        c41161r5.A06();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A00 = C41161r5.A03(AbstractC22357AkI.A0E(this), BH4(), null, false);
        String stringExtra = getIntent().getStringExtra(AbstractC76793hO.A00(260));
        C2ON c2on = (C2ON) getIntent().getSerializableExtra(AbstractC76793hO.A00(259));
        if (stringExtra == null) {
            C62112rg c62112rgA02 = DA3.A02(AbstractC22358AkJ.A0X(this.A01));
            if (c62112rgA02.isSampled()) {
                AbstractC22352AkD.A1D(c62112rgA02, "ai_character_deeplink_open_profile_upgrade_error");
                AbstractC22363AkO.A1G(c62112rgA02, "error", "Persona ID is null");
            }
            finish();
            return;
        }
        AbstractC22353AkE.A0Z(this.A02).A0O(stringExtra);
        if (C18O.A0G() != null) {
            C41161r5 c41161r5 = this.A00;
            if (c41161r5 == null) {
                AbstractC22352AkD.A16();
                throw C0RU.createAndThrow();
            }
            C23356B5c c23356B5c = new C23356B5c();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("UgcProfileCreationFragment.persona_id", stringExtra);
            bundleA0G.putSerializable("UgcProfileCreationFragment.entry_point", c2on);
            c23356B5c.setArguments(bundleA0G);
            AbstractC22352AkD.A18(c23356B5c, c41161r5, C23356B5c.__redex_internal_original_name);
        }
        AbstractC22357AkI.A17(this, A2g());
        setRequestedOrientation(1);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        if (BH4().A0T() == 1) {
            finish();
        } else if (getFragmentManager().getBackStackEntryCount() > 1) {
            getFragmentManager().popBackStack();
        } else {
            super.onBackPressed();
        }
    }
}
