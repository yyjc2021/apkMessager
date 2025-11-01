package com.facebook.assistant.stella.ipc.common.model;

import com.facebook.proxygen.TraceFieldType;
import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes7.dex */
public class StellaShareableAttachmentSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new StellaShareableAttachmentSerializer(), StellaShareableAttachment.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        StellaShareableAttachment stellaShareableAttachment = (StellaShareableAttachment) obj;
        if (stellaShareableAttachment == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, TraceFieldType.Uri, stellaShareableAttachment.uri);
        AbstractC39481nm.A0E(c4mk, "type", stellaShareableAttachment.type);
        c4mk.A0j();
    }
}
