package com.facebook.messaging.xma.template.plugins.core.cta.url.p072ui;

import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.secure.securewebview.SecureWebView;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;

/* loaded from: classes9.dex */
public final class ActionContentBlobActivity extends FbFragmentActivity {
    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        SecureWebView secureWebView = new SecureWebView(this);
        setContentView(secureWebView);
        String stringExtra = getIntent().getStringExtra(AbstractC93724aA.A00(62));
        if (stringExtra == null) {
            throw AnonymousClass001.A0O();
        }
        secureWebView.loadDataWithBaseURL(null, stringExtra, "text/html", "UTF-8", "");
        secureWebView.setOverScrollMode(2);
    }
}
