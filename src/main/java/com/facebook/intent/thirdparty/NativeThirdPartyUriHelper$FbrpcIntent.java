package com.facebook.intent.thirdparty;

import android.content.Intent;
import android.net.Uri;
import java.util.Locale;
import p000X.AbstractC14510di;
import p000X.C33651cP;
import p000X.C7b6;

/* loaded from: classes9.dex */
public final class NativeThirdPartyUriHelper$FbrpcIntent extends Intent {
    public transient Uri A00;

    public static NativeThirdPartyUriHelper$FbrpcIntent A00(Uri uri, String str) {
        String scheme;
        return ((uri == null || (scheme = uri.getScheme()) == null || AbstractC14510di.A00(scheme.toLowerCase(Locale.ENGLISH))) && (uri = C7b6.A00(C33651cP.A0F)) == null) ? new NativeThirdPartyUriHelper$FbrpcIntent(str) : new NativeThirdPartyUriHelper$FbrpcIntent(str, uri);
    }

    @Override // android.content.Intent
    public Object clone() {
        return new NativeThirdPartyUriHelper$FbrpcIntent(this);
    }
}
