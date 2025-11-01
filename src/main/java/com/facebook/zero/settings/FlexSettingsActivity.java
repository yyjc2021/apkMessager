package com.facebook.zero.settings;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.zero.service.ZeroInterstitialEligibilityManager;
import org.json.JSONException;
import p000X.AbstractC22352AkD;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36438HSt;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C18M;
import p000X.C18O;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C42039JuN;
import p000X.C62112rg;
import p000X.ECF;
import p000X.JXO;
import p000X.KIX;

/* loaded from: classes8.dex */
public class FlexSettingsActivity extends FbFragmentActivity {
    public FbUserSession A00;
    public final C0M4 A02 = AbstractC36436HSr.A0d();
    public final C0M4 A04 = ECF.A0U(this, 115187);
    public final C0M4 A05 = C271818c.A00(16674);
    public final C0M4 A03 = AbstractC22352AkD.A0J(this, 115181);
    public final C0M4 A06 = C271818c.A00(49438);
    public final C0M4 A01 = C271918d.A00(49251);

    /* JADX WARN: Removed duplicated region for block: B:23:0x006d A[PHI: r10
      0x006d: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v3 java.lang.String) binds: [B:21:0x006a, B:8:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0095 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A31(Bundle bundle) throws NumberFormatException {
        String stringExtra;
        String stringExtra2;
        boolean booleanExtra;
        C0M4 c0m4;
        C62112rg c62112rgA0A;
        super.A31(bundle);
        this.A00 = AbstractC36438HSt.A0Z(this);
        Intent intent = getIntent();
        if (intent == null || intent.getStringExtra("location") == null) {
            stringExtra = "bookmark";
            if (intent == null) {
                stringExtra2 = "";
            }
            booleanExtra = false;
            if (intent != null && intent.getBooleanExtra("notification_acked", false)) {
                booleanExtra = intent.getBooleanExtra("notification_acked", false);
            }
            c0m4 = this.A05;
            boolean zA05 = AbstractC93734aB.A0t(c0m4).A05(C18M.A00(74));
            if (!AbstractC93734aB.A0t(c0m4).A05("optin_group_interstitial") && !zA05) {
                ((ZeroInterstitialEligibilityManager) this.A06.get()).A03(this.A00, true, "bookmark");
                finish();
                return;
            }
            JXO jxo = (JXO) this.A03.get();
            FbUserSession fbUserSession = this.A00;
            AnonymousClass066.A00(fbUserSession);
            jxo.A01(this, fbUserSession, new KIX(this), stringExtra, stringExtra2, booleanExtra);
            c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "setting_page_seen");
            if (c62112rgA0A.isSampled()) {
                return;
            }
            try {
                C0M4 c0m42 = this.A02;
                c62112rgA0A.A7f("carrier_id", AbstractC93734aB.A0S(c0m42).A0E());
                c62112rgA0A.A7f("event_location", stringExtra);
                c62112rgA0A.A7f("extra", AnonymousClass001.A15().put("page", zA05 ? "setting_page_seen" : "carrier_page_seen").toString());
                c62112rgA0A.A5N("is_in_free_mode", Boolean.valueOf(AbstractC36438HSt.A1Z(c0m42)));
                c62112rgA0A.Beo();
                return;
            } catch (JSONException unused) {
                return;
            }
        }
        stringExtra = intent.getStringExtra("location");
        if (intent.getStringExtra("promo") != null) {
            stringExtra2 = intent.getStringExtra("promo");
        }
        booleanExtra = false;
        if (intent != null) {
            booleanExtra = intent.getBooleanExtra("notification_acked", false);
        }
        c0m4 = this.A05;
        boolean zA052 = AbstractC93734aB.A0t(c0m4).A05(C18M.A00(74));
        if (!AbstractC93734aB.A0t(c0m4).A05("optin_group_interstitial")) {
        }
        JXO jxo2 = (JXO) this.A03.get();
        FbUserSession fbUserSession2 = this.A00;
        AnonymousClass066.A00(fbUserSession2);
        jxo2.A01(this, fbUserSession2, new KIX(this), stringExtra, stringExtra2, booleanExtra);
        c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "setting_page_seen");
        if (c62112rgA0A.isSampled()) {
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        int iA00 = C0DX.A00(-8604627);
        super.onPause();
        ((C42039JuN) this.A04.get()).A02.DGl();
        C0DX.A07(1244912449, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(-1663546769);
        super.onResume();
        C42039JuN c42039JuN = (C42039JuN) this.A04.get();
        FbUserSession fbUserSession = this.A00;
        AnonymousClass066.A00(fbUserSession);
        c42039JuN.A0I(fbUserSession);
        C0DX.A07(-330114501, iA00);
    }
}
