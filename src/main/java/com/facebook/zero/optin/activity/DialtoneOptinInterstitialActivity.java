package com.facebook.zero.optin.activity;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.resources.p103ui.FbTextView;
import p000X.AbstractC29281Ij;
import p000X.AnonymousClass001;

/* loaded from: classes8.dex */
public class DialtoneOptinInterstitialActivity extends ZeroOptinInterstitialActivity implements CallerContextable {
    public static final CallerContext A02 = CallerContext.A08(DialtoneOptinInterstitialActivity.class, "dialtone_optin_interstitial");
    public FbTextView A00;
    public FbTextView A01;

    @Override // com.facebook.zero.optin.activity.ZeroOptinInterstitialActivity
    public void A3F() {
        super.A3F();
        boolean zA1O = AnonymousClass001.A1O(this.A02.getVisibility());
        this.A01.setVisibility(8);
        if (!AbstractC29281Ij.A0A(this.A0a)) {
            this.A01.setText(this.A0a);
            this.A01.setContentDescription(this.A0a);
            this.A01.setVisibility(0);
        } else if (!zA1O) {
            this.A02.setVisibility(8);
            return;
        }
        this.A02.setVisibility(0);
    }
}
