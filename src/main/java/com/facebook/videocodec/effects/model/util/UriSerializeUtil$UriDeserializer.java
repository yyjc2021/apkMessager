package com.facebook.videocodec.effects.model.util;

import android.net.Uri;
import com.fasterxml.jackson.databind.JsonDeserializer;
import p000X.AbstractC39461ni;
import p000X.AbstractC78133k5;
import p000X.C0C4;
import p000X.C24750yX;
import p000X.C4MV;
import p000X.EnumC39391nP;

/* loaded from: classes10.dex */
public final class UriSerializeUtil$UriDeserializer extends JsonDeserializer {
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        C24750yX.A0G(abstractC78133k5, 0);
        Uri uriA04 = null;
        while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02) {
            if (abstractC78133k5.A19() == EnumC39391nP.A0C) {
                uriA04 = C0C4.A04(abstractC78133k5.A25());
            }
            abstractC78133k5.A2B();
        }
        return uriA04;
    }
}
