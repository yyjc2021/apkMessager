package com.facebook.assistant.stella.ipc.common.model;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes7.dex */
public class StellaInboxMessageSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new StellaInboxMessageSerializer(), StellaInboxMessage.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        StellaInboxMessage stellaInboxMessage = (StellaInboxMessage) obj;
        if (stellaInboxMessage == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, "mid", stellaInboxMessage.mid);
        AbstractC39481nm.A0E(c4mk, "prev_mid", stellaInboxMessage.prevMid);
        AbstractC39481nm.A0E(c4mk, "type", stellaInboxMessage.type);
        AbstractC39481nm.A0E(c4mk, "senderName", stellaInboxMessage.senderName);
        AbstractC39481nm.A0E(c4mk, "senderId", stellaInboxMessage.senderId);
        long j = stellaInboxMessage.timestamp;
        c4mk.A16("timestamp");
        c4mk.A0u(j);
        AbstractC39481nm.A0E(c4mk, "content", stellaInboxMessage.content);
        boolean z = stellaInboxMessage.isAdminMessage;
        c4mk.A16("isAdminMessage");
        c4mk.A1D(z);
        int i = stellaInboxMessage.adminMessageContentSubTypeId;
        c4mk.A16("adminMessageContentSubTypeId");
        c4mk.A0q(i);
        AbstractC39481nm.A07(c4mk, abstractC90784Lo, "attachments", stellaInboxMessage.attachments);
        AbstractC39481nm.A0E(c4mk, "messageDelivery", stellaInboxMessage.messageDelivery);
        c4mk.A0j();
    }
}
