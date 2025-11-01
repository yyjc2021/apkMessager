package com.facebook.assistant.stella.ipc.common.model;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;
import p000X.ECK;

/* loaded from: classes7.dex */
public class StellaInboxThreadSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new StellaInboxThreadSerializer(), StellaInboxThread.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        StellaInboxThread stellaInboxThread = (StellaInboxThread) obj;
        if (stellaInboxThread == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, "threadId", stellaInboxThread.threadId);
        AbstractC39481nm.A0E(c4mk, "threadName", stellaInboxThread.threadName);
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, stellaInboxThread.messageList, "messageList");
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, stellaInboxThread.participantIds, "participantIds");
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, stellaInboxThread.participantNames, "participantNames");
        boolean z = stellaInboxThread.isE2ee;
        c4mk.A16("isE2ee");
        c4mk.A1D(z);
        boolean z2 = stellaInboxThread.isGroup;
        c4mk.A16("isGroup");
        c4mk.A1D(z2);
        boolean z3 = stellaInboxThread.isMuted;
        c4mk.A16("isMuted");
        c4mk.A1D(z3);
        AbstractC39481nm.A0E(c4mk, "viewerId", stellaInboxThread.viewerId);
        ECK.A1X(c4mk, "unreadCount", stellaInboxThread.unreadCount);
    }
}
