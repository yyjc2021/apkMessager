package com.facebook.auth.credentials;

import com.facebook.common.json.FbJsonDeserializer;
import p000X.AbstractC78133k5;
import p000X.AbstractC871043j;
import p000X.C4MV;

/* loaded from: classes3.dex */
public class SessionCookieDeserializer extends FbJsonDeserializer {
    public SessionCookieDeserializer() {
        this.A00 = SessionCookie.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        return AbstractC871043j.A00(abstractC78133k5);
    }
}
