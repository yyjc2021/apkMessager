package com.facebook.messaging.montage.model.cards;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes7.dex */
public class MontageStickerOverlayBoundsSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new MontageStickerOverlayBoundsSerializer(), MontageStickerOverlayBounds.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        MontageStickerOverlayBounds montageStickerOverlayBounds = (MontageStickerOverlayBounds) obj;
        if (montageStickerOverlayBounds == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        double d = montageStickerOverlayBounds.A00;
        c4mk.A16("bound_x");
        c4mk.A0o(d);
        double d2 = montageStickerOverlayBounds.A01;
        c4mk.A16("bound_y");
        c4mk.A0o(d2);
        double d3 = montageStickerOverlayBounds.A04;
        c4mk.A16("bound_width");
        c4mk.A0o(d3);
        double d4 = montageStickerOverlayBounds.A02;
        c4mk.A16("bound_height");
        c4mk.A0o(d4);
        double d5 = montageStickerOverlayBounds.A03;
        c4mk.A16("bound_rotation");
        c4mk.A0o(d5);
        c4mk.A0j();
    }
}
