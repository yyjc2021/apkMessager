package com.facebook.messaging.media.photoquality;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;
import p000X.ECK;

/* loaded from: classes9.dex */
public class PhotoQualityCacheItemSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new PhotoQualityCacheItemSerializer(), PhotoQualityCacheItem.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        PhotoQualityCacheItem photoQualityCacheItem = (PhotoQualityCacheItem) obj;
        if (photoQualityCacheItem == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, "threadKey", photoQualityCacheItem.threadKey);
        int i = photoQualityCacheItem.resolution;
        c4mk.A16("resolution");
        c4mk.A0q(i);
        int i2 = photoQualityCacheItem.thumbnailResolution;
        c4mk.A16("thumbnailResolution");
        c4mk.A0q(i2);
        ECK.A1X(c4mk, "expirationTimeMs", photoQualityCacheItem.expirationTimeMs);
    }
}
