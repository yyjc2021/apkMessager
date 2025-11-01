package com.facebookpay.offsite.models.message;

import android.net.Uri;
import android.webkit.URLUtil;
import p000X.AbstractC44811L6q;
import p000X.AbstractC93734aB;
import p000X.C24750yX;

/* loaded from: classes9.dex */
public final class UriUtils {
    public static final UriUtils INSTANCE = new UriUtils();

    public final String checkUriFormat(String str) {
        C24750yX.A0G(str, 0);
        if (URLUtil.isValidUrl(str)) {
            return str;
        }
        return null;
    }

    public final String toUriAuthorityAndPath(String str) {
        C24750yX.A0G(str, 0);
        try {
            Uri uriA0F = AbstractC93734aB.A0F(str);
            String strA0U = AbstractC44811L6q.A0U(new Uri.Builder().scheme(uriA0F.getScheme()).authority(uriA0F.getAuthority()));
            C24750yX.A0F(strA0U);
            return strA0U;
        } catch (SecurityException unused) {
            return new String();
        }
    }
}
