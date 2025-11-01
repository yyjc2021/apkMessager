package com.facebook.assistant.stella.ipc.common.model;

import com.facebook.proxygen.TraceFieldType;
import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes7.dex */
public class InboxMessageAttachmentSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new InboxMessageAttachmentSerializer(), InboxMessageAttachment.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        InboxMessageAttachment inboxMessageAttachment = (InboxMessageAttachment) obj;
        if (inboxMessageAttachment == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        int i = inboxMessageAttachment.type;
        c4mk.A16("type");
        c4mk.A0q(i);
        AbstractC39481nm.A0E(c4mk, TraceFieldType.Uri, inboxMessageAttachment.uri);
        AbstractC39481nm.A0E(c4mk, "attachmentId", inboxMessageAttachment.attachmentId);
        AbstractC39481nm.A0E(c4mk, "mimeType", inboxMessageAttachment.mimeType);
        AbstractC39481nm.A0E(c4mk, "mediaKey", inboxMessageAttachment.mediaKey);
        AbstractC39481nm.A0E(c4mk, "encHash", inboxMessageAttachment.encHash);
        AbstractC39481nm.A0E(c4mk, "decHash", inboxMessageAttachment.decHash);
        c4mk.A0j();
    }
}
