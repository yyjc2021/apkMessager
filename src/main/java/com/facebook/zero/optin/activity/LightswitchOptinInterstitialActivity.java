package com.facebook.zero.optin.activity;

import android.text.Html;
import android.widget.ImageView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.orca.R$color.C01872;
import com.facebook.resources.p103ui.FbTextView;
import p000X.AbstractC10760Rg;
import p000X.AbstractC29281Ij;
import p000X.AbstractC36439HSu;
import p000X.AnonymousClass001;
import p000X.K07;

/* loaded from: classes8.dex */
public class LightswitchOptinInterstitialActivity extends ZeroOptinInterstitialActivity implements CallerContextable {
    public static final CallerContext A02 = CallerContext.A08(LightswitchOptinInterstitialActivity.class, "lightswitch_optin_interstitial");
    public ImageView A00;
    public FbTextView A01;

    @Override // com.facebook.zero.optin.activity.ZeroOptinInterstitialActivity
    public void A3F() {
        FbTextView fbTextView;
        K07 k07;
        super.A3F();
        boolean zA1O = AnonymousClass001.A1O(this.A02.getVisibility());
        this.A0I.setVisibility(8);
        if (!AbstractC29281Ij.A0A(this.A0T)) {
            this.A0I.setText(this.A0T);
            this.A0I.setContentDescription(this.A0T);
            AbstractC36439HSu.A0z(this, this.A0I, C01872._name_removed__res_0x7f180100);
            if (AbstractC29281Ij.A0A(this.A0L) || super.A00 == null) {
                fbTextView = this.A0I;
                k07 = null;
            } else {
                FbTextView fbTextView2 = this.A0I;
                String strA0x = AbstractC10760Rg.A0x("<font color=black>", this.A0T, " </font>", this.A0L);
                if (strA0x == null) {
                    strA0x = "";
                }
                fbTextView2.setText(Html.fromHtml(strA0x));
                AbstractC36439HSu.A0z(this, this.A0I, C01872._name_removed__res_0x7f180285);
                fbTextView = this.A0I;
                k07 = new K07(this, 83);
            }
            fbTextView.setOnClickListener(k07);
            this.A0I.setVisibility(0);
        } else if (!zA1O) {
            this.A02.setVisibility(8);
            return;
        }
        this.A02.setVisibility(0);
    }
}
