package com.facebook.assistant.stella.ipc.common.model;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes5.dex */
public class MWAPSISearchedConversationSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new MWAPSISearchedConversationSerializer(), MWAPSISearchedConversation.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        MWAPSISearchedConversation mWAPSISearchedConversation = (MWAPSISearchedConversation) obj;
        if (mWAPSISearchedConversation == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, mWAPSISearchedConversation.messages, "messages");
        c4mk.A0j();
    }
}
