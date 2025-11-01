package com.facebook.user.model;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes9.dex */
public class InstagramUserSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new InstagramUserSerializer(), InstagramUser.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        InstagramUser instagramUser = (InstagramUser) obj;
        if (instagramUser == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, "instagramUserId", instagramUser.instagramUserId);
        AbstractC39481nm.A0E(c4mk, "userName", instagramUser.userName);
        AbstractC39481nm.A0E(c4mk, "profilePictureUrl", instagramUser.profilePictureUrl);
        c4mk.A0j();
    }
}
