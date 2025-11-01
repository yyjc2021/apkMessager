package com.facebook.photos.base.analytics.upload.images;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.mapbox.mapboxsdk.style.layers.Property;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;
import p000X.ECK;

/* loaded from: classes10.dex */
public class ImageDataSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new ImageDataSerializer(), ImageData.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        ImageData imageData = (ImageData) obj;
        if (imageData == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        int i = imageData.width;
        c4mk.A16(Property.ICON_TEXT_FIT_WIDTH);
        c4mk.A0q(i);
        int i2 = imageData.height;
        c4mk.A16(Property.ICON_TEXT_FIT_HEIGHT);
        c4mk.A0q(i2);
        AbstractC39481nm.A0E(c4mk, "format", imageData.format);
        long j = imageData.bytes;
        c4mk.A16("bytes");
        c4mk.A0u(j);
        AbstractC39481nm.A0A(c4mk, imageData.msSsim, "ms_ssim");
        ECK.A1W(c4mk, "rotation", imageData.rotation);
    }
}
