package com.facebook.auth.credentials;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes3.dex */
public class SessionCookieSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new SessionCookieSerializer(), SessionCookie.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        SessionCookie sessionCookie = (SessionCookie) obj;
        c4mk.A0m();
        String str = sessionCookie.mName;
        if (str != null) {
            c4mk.A16("name");
            c4mk.A1A(str);
        }
        String str2 = sessionCookie.mValue;
        if (str2 != null) {
            c4mk.A16("value");
            c4mk.A1A(str2);
        }
        String str3 = sessionCookie.mExpires;
        if (str3 != null) {
            c4mk.A16("expires");
            c4mk.A1A(str3);
        }
        String str4 = sessionCookie.mDomain;
        if (str4 != null) {
            c4mk.A16("domain");
            c4mk.A1A(str4);
        }
        boolean z = sessionCookie.mSecure;
        c4mk.A16("secure");
        c4mk.A1D(z);
        String str5 = sessionCookie.mPath;
        if (str5 != null) {
            c4mk.A16("path");
            c4mk.A1A(str5);
        }
        boolean z2 = sessionCookie.mHttpOnly;
        c4mk.A16("HttpOnly");
        c4mk.A1D(z2);
        String str6 = sessionCookie.mSameSite;
        if (str6 != null) {
            c4mk.A16("SameSite");
            c4mk.A1A(str6);
        }
        c4mk.A0j();
    }
}
