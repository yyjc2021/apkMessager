package com.facebook.debug.debugoverlay;

import android.content.Intent;
import android.os.Bundle;
import android.preference.PreferenceScreen;
import com.facebook.base.activity.FbPreferenceActivity;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC22355AkG;
import p000X.AbstractC272018e;
import p000X.AbstractC36439HSu;
import p000X.AbstractC44812L6r;
import p000X.C0M4;
import p000X.C133746Pz;
import p000X.C18N;
import p000X.C272118f;
import p000X.C28R;
import p000X.C28S;
import p000X.C4GG;
import p000X.ECF;
import p000X.ECG;
import p000X.InterfaceC882049a;
import p000X.L77;
import p000X.LIL;

/* loaded from: classes9.dex */
public class DebugOverlaySettingsActivity extends FbPreferenceActivity {
    public C0M4 A00;
    public Set A01;
    public final L77 A03 = (L77) C272118f.A01(65777);
    public final C0M4 A02 = AbstractC36439HSu.A0Q();

    @Override // com.facebook.base.activity.FbPreferenceActivity
    public void A0F(Bundle bundle) {
        super.A0F(bundle);
        this.A01 = AbstractC272018e.A0A(326);
        this.A00 = ECF.A0U(this, 49494);
        PreferenceScreen preferenceScreenA00 = FbPreferenceActivity.A00(this);
        Iterator it = this.A01.iterator();
        while (it.hasNext()) {
            C4GG it2 = ((InterfaceC882049a) it.next()).BHo().iterator();
            while (it2.hasNext()) {
                C28R c28r = (C28R) it2.next();
                LIL lil = new LIL(this);
                String str = c28r.A02;
                lil.setTitle(str);
                lil.setSummary(c28r.A01);
                lil.A01(C18N.A0S(C28S.A00, str));
                lil.setDefaultValue(C18N.A0g());
                preferenceScreenA00.addPreference(lil);
            }
        }
        setPreferenceScreen(preferenceScreenA00);
        L77 l77 = this.A03;
        if (l77.A0B()) {
            return;
        }
        AbstractC22355AkG.A1V((C133746Pz) ECG.A0t(this.A00), "Need to give permission to draw overlay first");
        AbstractC44812L6r.A0n(this.A02).A0A(this, l77.A01(true), 1337);
    }

    @Override // com.facebook.base.activity.FbPreferenceActivity, android.preference.PreferenceActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i != 1337 || i2 == -1) {
            return;
        }
        finish();
    }
}
