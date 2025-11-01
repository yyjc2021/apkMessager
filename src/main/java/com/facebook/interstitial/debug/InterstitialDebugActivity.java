package com.facebook.interstitial.debug;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import p000X.AbstractC08940Hq;
import p000X.AbstractC272018e;
import p000X.AbstractC46993MZo;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C33721cX;
import p000X.FU4;
import p000X.OZ3;

/* loaded from: classes9.dex */
public class InterstitialDebugActivity extends FbFragmentActivity implements OZ3 {
    public AbstractC46993MZo A00 = null;
    public C0M4 A01 = C271818c.A00(65646);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        try {
            AbstractC46993MZo abstractC46993MZo = this.A00;
            if (abstractC46993MZo != null) {
                abstractC46993MZo.A06();
            } else {
                super.A2n();
            }
        } finally {
            this.A00 = null;
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A30(Intent intent) {
        AbstractC46993MZo abstractC46993MZo = this.A00;
        if (abstractC46993MZo == null) {
            super.A30(intent);
            return;
        }
        C24750yX.A0G(intent, 0);
        OZ3 oz3 = abstractC46993MZo.A01;
        if (oz3 == null) {
            C24750yX.A0O("proxy");
            throw C0RU.createAndThrow();
        }
        oz3.Bnv(intent);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        AbstractC46993MZo abstractC46993MZo = this.A00;
        if (abstractC46993MZo != null) {
            abstractC46993MZo.A0D(bundle);
        } else {
            super.A31(bundle);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
        super.A32(bundle);
        try {
            ((C33721cX) this.A01.get()).A00("com.facebook.interstitial.debug.InterstitialDebugActivity");
            AbstractC46993MZo abstractC46993MZo = (AbstractC46993MZo) ((FU4) AbstractC272018e.A07(this, 99051)).A00.get();
            this.A00 = abstractC46993MZo;
            abstractC46993MZo.A00 = this;
            abstractC46993MZo.A01 = this;
            if (this == null) {
                C24750yX.A0O("proxy");
                throw C0RU.createAndThrow();
            }
            BrM(bundle);
        } catch (RuntimeException e) {
            throw C18N.A0r("Failed to load module for activity: InterstitialDebugActivity", e);
        }
    }

    @Override // p000X.OZ3
    public void Bnr(Bundle bundle) {
        super.A31(bundle);
    }

    @Override // p000X.OZ3
    public void Bnv(Intent intent) {
        super.A30(intent);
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
        super.A32(bundle);
    }

    @Override // p000X.OZ3
    public Dialog Byc(int i) {
        return super.onCreateDialog(i);
    }

    @Override // p000X.OZ3
    public void C0B() {
        super.A2n();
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

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        AbstractC46993MZo abstractC46993MZo = this.A00;
        if (abstractC46993MZo != null) {
            abstractC46993MZo.A0A(i, i2, intent);
        } else {
            super.onActivityResult(i, i2, intent);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        AbstractC46993MZo abstractC46993MZo = this.A00;
        if (abstractC46993MZo != null) {
            abstractC46993MZo.A05();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public Dialog onCreateDialog(int i) {
        AbstractC46993MZo abstractC46993MZo = this.A00;
        return abstractC46993MZo != null ? abstractC46993MZo.A04(i) : super.onCreateDialog(i);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        int iA00 = C0DX.A00(1993902896);
        AbstractC46993MZo abstractC46993MZo = this.A00;
        if (abstractC46993MZo != null) {
            abstractC46993MZo.A07();
        } else {
            super.onPause();
        }
        C0DX.A07(-286406906, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void onRestart() {
        int iA00 = C0DX.A00(-1708924851);
        AbstractC08940Hq.A02(this);
        AbstractC46993MZo abstractC46993MZo = this.A00;
        if (abstractC46993MZo != null) {
            abstractC46993MZo.A09();
        } else {
            super.onRestart();
        }
        C0DX.A07(-418443441, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(494493175);
        AbstractC46993MZo abstractC46993MZo = this.A00;
        if (abstractC46993MZo != null) {
            abstractC46993MZo.A0B();
        } else {
            super.onResume();
        }
        C0DX.A07(-787071591, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        int iA00 = C0DX.A00(-979406903);
        AbstractC46993MZo abstractC46993MZo = this.A00;
        if (abstractC46993MZo != null) {
            abstractC46993MZo.A08();
        } else {
            super.onStart();
        }
        C0DX.A07(1223436150, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        int iA00 = C0DX.A00(-2038567721);
        AbstractC46993MZo abstractC46993MZo = this.A00;
        if (abstractC46993MZo != null) {
            abstractC46993MZo.A0C();
        } else {
            super.onStop();
        }
        C0DX.A07(-193664202, iA00);
    }
}
