package com.facebook.zero.settings;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import p000X.AbstractC22352AkD;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36438HSt;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C18M;
import p000X.C1E6;
import p000X.C271818c;
import p000X.C42039JuN;
import p000X.C49932O4r;
import p000X.C57261Sjt;
import p000X.ECF;
import p000X.JXO;

/* loaded from: classes8.dex */
public class MobileCenterPingActivity extends FbFragmentActivity {
    public FbUserSession A00;
    public final C0M4 A01 = ECF.A0U(this, 115187);
    public final C0M4 A03 = C271818c.A00(16674);
    public final C0M4 A02 = AbstractC22352AkD.A0J(this, 115181);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A00 = AbstractC36438HSt.A0Z(this);
        if (AbstractC93734aB.A0t(this.A03).A05(C18M.A00(74))) {
            JXO jxo = (JXO) this.A02.get();
            FbUserSession fbUserSession = this.A00;
            boolean zA0R = jxo.A00.A0R();
            C57261Sjt c57261SjtA09 = AbstractC36435HSq.A13(jxo.A09).A09(fbUserSession, "upsell_carrier_page");
            String str = c57261SjtA09 != null ? c57261SjtA09.A02 : "";
            if (!str.isEmpty()) {
                C1E6.A0C(jxo.A01, new C49932O4r(5, this, fbUserSession, jxo, null, false), JXO.A00(fbUserSession, jxo, Boolean.valueOf(zA0R), AnonymousClass001.A0K(), str, XplatRemoteAsset.UNKNOWN, "", false));
            }
            finish();
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        int iA00 = C0DX.A00(1184614705);
        super.onPause();
        ((C42039JuN) this.A01.get()).A02.DGl();
        C0DX.A07(-933008748, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(308184147);
        super.onResume();
        C42039JuN c42039JuN = (C42039JuN) this.A01.get();
        FbUserSession fbUserSession = this.A00;
        AnonymousClass066.A00(fbUserSession);
        c42039JuN.A0I(fbUserSession);
        C0DX.A07(699161024, iA00);
    }
}
