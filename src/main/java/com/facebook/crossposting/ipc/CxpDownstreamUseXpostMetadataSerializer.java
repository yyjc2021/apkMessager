package com.facebook.crossposting.ipc;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes9.dex */
public class CxpDownstreamUseXpostMetadataSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new CxpDownstreamUseXpostMetadataSerializer(), CxpDownstreamUseXpostMetadata.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        CxpDownstreamUseXpostMetadata cxpDownstreamUseXpostMetadata = (CxpDownstreamUseXpostMetadata) obj;
        if (cxpDownstreamUseXpostMetadata == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        int i = cxpDownstreamUseXpostMetadata.xpostingFlow;
        c4mk.A16("xpostingFlow");
        c4mk.A0q(i);
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, cxpDownstreamUseXpostMetadata.denyReason, "denyReason");
        c4mk.A0j();
    }
}
