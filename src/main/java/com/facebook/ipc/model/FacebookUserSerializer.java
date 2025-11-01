package com.facebook.ipc.model;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes9.dex */
public class FacebookUserSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new FacebookUserSerializer(), FacebookUser.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        FacebookUser facebookUser = (FacebookUser) obj;
        if (facebookUser == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        long j = facebookUser.mUserId;
        c4mk.A16("uid");
        c4mk.A0u(j);
        AbstractC39481nm.A0E(c4mk, "first_name", facebookUser.mFirstName);
        AbstractC39481nm.A0E(c4mk, "last_name", facebookUser.mLastName);
        AbstractC39481nm.A0E(c4mk, "name", facebookUser.mDisplayName);
        AbstractC39481nm.A0E(c4mk, "pic_square", facebookUser.mImageUrl);
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, facebookUser.mCoverPhoto, "pic_cover");
        c4mk.A0j();
    }
}
