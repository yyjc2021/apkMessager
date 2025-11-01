package com.facebook.ipc.model;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes9.dex */
public class FacebookProfileSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new FacebookProfileSerializer(), FacebookProfile.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        FacebookProfile facebookProfile = (FacebookProfile) obj;
        if (facebookProfile == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        long j = facebookProfile.mId;
        c4mk.A16("id");
        c4mk.A0u(j);
        AbstractC39481nm.A0E(c4mk, "name", facebookProfile.mDisplayName);
        AbstractC39481nm.A0E(c4mk, "pic_square", facebookProfile.mImageUrl);
        AbstractC39481nm.A0E(c4mk, "type", facebookProfile.mTypeString);
        c4mk.A0j();
    }
}
