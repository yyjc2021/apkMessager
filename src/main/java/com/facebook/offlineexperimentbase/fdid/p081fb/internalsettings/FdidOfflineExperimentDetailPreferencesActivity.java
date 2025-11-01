package com.facebook.offlineexperimentbase.fdid.p081fb.internalsettings;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.base.activity.FbPreferenceActivity;
import p000X.AbstractC08940Hq;
import p000X.AbstractC46993MZo;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C271818c;
import p000X.OZ3;

/* loaded from: classes9.dex */
public class FdidOfflineExperimentDetailPreferencesActivity extends FbPreferenceActivity implements OZ3 {
    public AbstractC46993MZo A00 = null;
    public C0M4 A01 = C271818c.A00(65646);

    @Override // com.facebook.base.activity.FbPreferenceActivity
    public void A0F(Bundle bundle) {
        AbstractC46993MZo abstractC46993MZo = this.A00;
        if (abstractC46993MZo != null) {
            abstractC46993MZo.A0D(bundle);
        } else {
            super.A0F(bundle);
        }
    }

    @Override // p000X.OZ3
    public void Bnr(Bundle bundle) {
        super.A0F(bundle);
    }

    @Override // p000X.OZ3
    public void Bnv(Intent intent) {
        super.A00 = true;
    }

    @Override // p000X.OZ3
    public void Bo7(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
    }

    @Override // p000X.OZ3
    public void Bqw() {
        super.onBackPressed();
    }

    @Override // p000X.OZ3
    public void BrM(Bundle bundle) {
    }

    @Override // p000X.OZ3
    public Dialog Byc(int i) {
        return super.onCreateDialog(i);
    }

    @Override // p000X.OZ3
    public void C0B() {
        super.onDestroy();
    }

    @Override // p000X.OZ3
    public void CJS() {
        super.onPause();
    }

    @Override // p000X.OZ3
    public void CQ9() {
        super.onRestart();
    }

    @Override // p000X.OZ3
    public void CQh() {
        super.onResume();
    }

    @Override // p000X.OZ3
    public void CW7() {
        super.onStart();
    }

    @Override // p000X.OZ3
    public void CX5() {
        super.onStop();
    }

    @Override // com.facebook.base.activity.FbPreferenceActivity, android.preference.PreferenceActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        AbstractC46993MZo abstractC46993MZo = this.A00;
        if (abstractC46993MZo != null) {
            abstractC46993MZo.A0A(i, i2, intent);
        } else {
            super.onActivityResult(i, i2, intent);
        }
    }

    @Override // com.facebook.base.activity.FbPreferenceActivity, android.preference.PreferenceActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        AbstractC46993MZo abstractC46993MZo = this.A00;
        if (abstractC46993MZo != null) {
            abstractC46993MZo.A05();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.facebook.base.activity.FbPreferenceActivity, android.app.Activity
    public Dialog onCreateDialog(int i) {
        AbstractC46993MZo abstractC46993MZo = this.A00;
        return abstractC46993MZo != null ? abstractC46993MZo.A04(i) : super.onCreateDialog(i);
    }

    @Override // com.facebook.base.activity.FbPreferenceActivity, android.preference.PreferenceActivity, android.app.ListActivity, android.app.Activity
    public void onDestroy() {
        int iA00 = C0DX.A00(639673847);
        try {
            AbstractC46993MZo abstractC46993MZo = this.A00;
            if (abstractC46993MZo != null) {
                abstractC46993MZo.A06();
            } else {
                super.onDestroy();
            }
            this.A00 = null;
            C0DX.A07(1231158360, iA00);
        } catch (Throwable th) {
            this.A00 = null;
            C0DX.A07(-2092261624, iA00);
            throw th;
        }
    }

    @Override // com.facebook.base.activity.FbPreferenceActivity, android.app.Activity
    public void onPause() {
        int iA00 = C0DX.A00(1918825446);
        AbstractC46993MZo abstractC46993MZo = this.A00;
        if (abstractC46993MZo != null) {
            abstractC46993MZo.A07();
        } else {
            super.onPause();
        }
        C0DX.A07(1764060872, iA00);
    }

    @Override // android.app.Activity
    public void onRestart() {
        int iA00 = C0DX.A00(245529438);
        AbstractC08940Hq.A02(this);
        AbstractC46993MZo abstractC46993MZo = this.A00;
        if (abstractC46993MZo != null) {
            abstractC46993MZo.A09();
        } else {
            super.onRestart();
        }
        C0DX.A07(-218050275, iA00);
    }

    @Override // com.facebook.base.activity.FbPreferenceActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(-1126372994);
        AbstractC46993MZo abstractC46993MZo = this.A00;
        if (abstractC46993MZo != null) {
            abstractC46993MZo.A0B();
        } else {
            super.onResume();
        }
        C0DX.A07(-147636497, iA00);
    }

    @Override // com.facebook.base.activity.FbPreferenceActivity, android.app.Activity
    public void onStart() {
        int iA00 = C0DX.A00(728820808);
        AbstractC46993MZo abstractC46993MZo = this.A00;
        if (abstractC46993MZo != null) {
            abstractC46993MZo.A08();
        } else {
            super.onStart();
        }
        C0DX.A07(1384010646, iA00);
    }

    @Override // com.facebook.base.activity.FbPreferenceActivity, android.preference.PreferenceActivity, android.app.Activity
    public void onStop() {
        int iA00 = C0DX.A00(1329007775);
        AbstractC46993MZo abstractC46993MZo = this.A00;
        if (abstractC46993MZo != null) {
            abstractC46993MZo.A0C();
        } else {
            super.onStop();
        }
        C0DX.A07(438684613, iA00);
    }
}
