package com.facebook.browser.lite.chrome.container;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.facebook.browser.lite.chrome.widgets.progressbar.BrowserLiteLEProgressBar;
import com.facebook.orca.R;
import com.facebook.widget.FbImageView;
import java.util.HashSet;
import p000X.AbstractC36437HSs;
import p000X.AbstractC44815L6u;
import p000X.AbstractC47077Mbv;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C45005LJk;
import p000X.EnumC41571rt;
import p000X.InterfaceC50550OYb;
import p000X.InterfaceC50561OYr;
import p000X.OTD;

/* loaded from: classes9.dex */
public class DefaultBrowserLiteChrome extends RelativeLayout implements OTD {
    public Context A00;
    public Intent A01;
    public Bundle A02;
    public ChromeUrlBar A03;
    public C45005LJk A04;
    public BrowserLiteLEProgressBar A05;
    public InterfaceC50561OYr A06;
    public InterfaceC50550OYb A07;
    public FbImageView A08;
    public FbImageView A09;
    public final HashSet A0A;

    public DefaultBrowserLiteChrome(Context context) {
        this(context, null);
    }

    public static void A00(DefaultBrowserLiteChrome defaultBrowserLiteChrome) {
        View viewFindViewById;
        Context context = defaultBrowserLiteChrome.A00;
        if (!AbstractC47077Mbv.A00(context) || (viewFindViewById = defaultBrowserLiteChrome.findViewById(R.id._name_removed__res_0x7f0b0459)) == null) {
            return;
        }
        C24750yX.A0G(context, 0);
        AbstractC44815L6u.A13(viewFindViewById, EnumC41571rt.A29, AbstractC36437HSs.A0e(context));
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C45005LJk c45005LJk = this.A04;
        if (c45005LJk != null && c45005LJk.isShowing()) {
            this.A04.dismiss();
        }
        A00(this);
    }

    @Override // p000X.OTD
    public void setProgress(int i) {
        BrowserLiteLEProgressBar browserLiteLEProgressBar = this.A05;
        if (browserLiteLEProgressBar != null) {
            browserLiteLEProgressBar.A00(i);
        }
    }

    public DefaultBrowserLiteChrome(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A00 = context;
        Intent intent = ((Activity) context).getIntent();
        this.A01 = intent;
        this.A02 = intent.getBundleExtra("BrowserLiteIntent.EXTRA_TRACKING");
        this.A0A = AnonymousClass001.A0x();
    }
}
