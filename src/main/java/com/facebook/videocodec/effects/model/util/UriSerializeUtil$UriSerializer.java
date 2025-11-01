package com.facebook.videocodec.effects.model.util;

import com.facebook.proxygen.TraceFieldType;
import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93764aE;
import p000X.C4MK;

/* loaded from: classes10.dex */
public final class UriSerializeUtil$UriSerializer extends JsonSerializer {
    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        AbstractC93764aE.A13(obj, c4mk, abstractC90784Lo);
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, TraceFieldType.Uri, obj.toString());
        c4mk.A0j();
    }
}
