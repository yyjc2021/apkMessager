package com.facebook.zero.internal;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.webkit.WebSettings;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R$drawable.C01892;
import com.google.common.base.Preconditions;
import p000X.AbstractC272018e;
import p000X.AbstractC36436HSr;
import p000X.AbstractC76803hP;
import p000X.C0RG;
import p000X.C121695oB;
import p000X.C21260rM;
import p000X.NLN;

/* loaded from: classes9.dex */
public class ZeroDogfoodingAppActivity extends FbFragmentActivity {
    public C121695oB A00;
    public NLN A01;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A00 = (C121695oB) AbstractC272018e.A07(this, 49448);
        this.A01 = (NLN) AbstractC272018e.A05(101184);
        C121695oB c121695oB = this.A00;
        Preconditions.checkNotNull(c121695oB);
        Bitmap bitmapA04 = c121695oB.A04(getDrawable(C01892.zero_optin_celltower));
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.setAction("android.intent.action.VIEW");
        AbstractC36436HSr.A12(intentA03, "https://m.facebook.com/zero/dogfooding");
        C121695oB c121695oB2 = this.A00;
        Preconditions.checkNotNull(c121695oB2);
        c121695oB2.A06(intentA03, bitmapA04, null, null, C0RG.A00, "Iorg Dogfooding", null, null, null, false);
        C21260rM c21260rM = new C21260rM(this);
        WebSettings settings = c21260rM.getSettings();
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setMixedContentMode(1);
        setContentView(c21260rM);
        NLN nln = this.A01;
        Preconditions.checkNotNull(nln);
        nln.A01(c21260rM, "https://m.facebook.com/zero/dogfooding");
    }
}
