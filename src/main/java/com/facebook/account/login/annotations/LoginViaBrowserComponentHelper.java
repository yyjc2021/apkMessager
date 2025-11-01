package com.facebook.account.login.annotations;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C4BJ;
import p000X.C4T5;
import p000X.C62112rg;
import p000X.InterfaceC12540aG;

/* loaded from: classes9.dex */
public final class LoginViaBrowserComponentHelper extends C4T5 {
    @Override // p000X.C4T5
    public Intent A00(Context context, Intent intent) {
        C24750yX.A0G(intent, 1);
        String stringExtra = intent.getStringExtra("key_uri");
        if (stringExtra != null) {
            Uri uriA0F = AbstractC93734aB.A0F(stringExtra);
            if (!((C4BJ) C272118f.A01(66262)).BYw()) {
                Uri.Builder builderPath = new Uri.Builder().scheme("fblogin").authority(uriA0F.getAuthority()).path(uriA0F.getPath());
                Iterator<String> it = uriA0F.getQueryParameterNames().iterator();
                while (it.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it);
                    builderPath.appendQueryParameter(strA0h, uriA0F.getQueryParameter(strA0h));
                }
                Uri uriBuild = builderPath.build();
                C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) C272118f.A01(16518), "fb4a_login_via_browser_component_helper_triggered");
                List<String> queryParameters = uriA0F.getQueryParameters("referrer");
                C24750yX.A0F(queryParameters);
                String str = !queryParameters.isEmpty() ? (String) C18N.A0p(queryParameters) : "";
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f("referrer", str);
                    c62112rgA0A.Beo();
                }
                return AbstractC93734aB.A0D(uriBuild);
            }
        }
        return null;
    }
}
