package com.facebookpay.webview;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.secure.securewebview.SecureWebView;
import java.util.ArrayList;
import p000X.AbstractC13030bB;
import p000X.AbstractC18500mL;
import p000X.AnonymousClass001;
import p000X.AnonymousClass154;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C21180rE;
import p000X.C21230rJ;
import p000X.C21480rj;
import p000X.C24750yX;
import p000X.M18;

/* loaded from: classes9.dex */
public final class WebViewActivity extends FragmentActivity {
    public SecureWebView A00;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String stringExtra;
        int iA00 = C0DX.A00(-2146071051);
        super.onCreate(bundle);
        setContentView(C01932._name_removed__res_0x7f1e0804);
        this.A00 = (SecureWebView) findViewById(R.id._name_removed__res_0x7f0b1892);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        AbstractC18500mL abstractC18500mL = AbstractC13030bB.A00;
        C24750yX.A0C(abstractC18500mL);
        arrayListA0t2.add(abstractC18500mL);
        C21180rE c21180rE = new C21180rE(new AnonymousClass154(), new C21230rJ(), arrayListA0t, arrayListA0t2);
        M18 m18 = new M18();
        SecureWebView secureWebView = this.A00;
        if (secureWebView != null) {
            secureWebView.A01 = c21180rE;
            secureWebView.A06(m18);
            SecureWebView secureWebView2 = this.A00;
            if (secureWebView2 != null) {
                secureWebView2.A05(new C21480rj());
                Intent intent = getIntent();
                if (intent == null || (stringExtra = intent.getStringExtra("WEB_VIEW_URL")) == null) {
                    throw AnonymousClass001.A0O();
                }
                SecureWebView secureWebView3 = this.A00;
                if (secureWebView3 != null) {
                    secureWebView3.loadUrl(stringExtra);
                    C0DX.A07(307843907, iA00);
                    return;
                }
            }
        }
        C24750yX.A0O("webView");
        throw C0RU.createAndThrow();
    }
}
