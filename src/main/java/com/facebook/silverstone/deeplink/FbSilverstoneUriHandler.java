package com.facebook.silverstone.deeplink;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import p000X.C0C4;
import p000X.C24750yX;
import p000X.C48735NOn;
import p000X.C4T5;

/* loaded from: classes9.dex */
public final class FbSilverstoneUriHandler extends C4T5 {
    @Override // p000X.C4T5
    public Intent A00(Context context, Intent intent) {
        C24750yX.A0I(context, intent);
        String stringExtra = intent.getStringExtra("key_uri");
        if (stringExtra == null) {
            return intent;
        }
        C48735NOn c48735NOn = C48735NOn.A00;
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(stringExtra);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        c48735NOn.A04(context, uriA04);
        return intent;
    }
}
