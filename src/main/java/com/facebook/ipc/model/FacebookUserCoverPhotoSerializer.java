package com.facebook.ipc.model;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.mapbox.mapboxsdk.style.layers.Property;
import p000X.AbstractC39481nm;
import p000X.AbstractC44814L6t;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes10.dex */
public class FacebookUserCoverPhotoSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new FacebookUserCoverPhotoSerializer(), FacebookUserCoverPhoto.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        FacebookUserCoverPhoto facebookUserCoverPhoto = (FacebookUserCoverPhoto) obj;
        if (facebookUserCoverPhoto == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        long j = facebookUserCoverPhoto.coverID;
        c4mk.A16("cover_id");
        c4mk.A0u(j);
        AbstractC39481nm.A0E(c4mk, Property.SYMBOL_Z_ORDER_SOURCE, facebookUserCoverPhoto.source);
        float f = facebookUserCoverPhoto.offsetX;
        c4mk.A16("offset_x");
        c4mk.A0p(f);
        AbstractC44814L6t.A1M(c4mk, "offset_y", facebookUserCoverPhoto.offsetY);
    }
}
