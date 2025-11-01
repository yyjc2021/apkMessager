package com.facebook.assistant.stella.ipc.common.model;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;
import p000X.ECK;

/* loaded from: classes7.dex */
public class MWAPSISearchedMessageSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new MWAPSISearchedMessageSerializer(), MWAPSISearchedMessage.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        MWAPSISearchedMessage mWAPSISearchedMessage = (MWAPSISearchedMessage) obj;
        if (mWAPSISearchedMessage == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, "messageContent", mWAPSISearchedMessage.messageContent);
        AbstractC39481nm.A0E(c4mk, "senderName", mWAPSISearchedMessage.senderName);
        boolean z = mWAPSISearchedMessage.isContextMessage;
        c4mk.A16("isContextMessage");
        c4mk.A1D(z);
        boolean z2 = mWAPSISearchedMessage.isUnreadMessage;
        c4mk.A16("isUnreadMessage");
        c4mk.A1D(z2);
        AbstractC39481nm.A0A(c4mk, mWAPSISearchedMessage.confidenceScore, "confidenceScore");
        ECK.A1X(c4mk, "timestampMs", mWAPSISearchedMessage.timestampMs);
    }
}
