package com.facebook.assistant.stella.ipc.common.model;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes7.dex */
public class StellaContactSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new StellaContactSerializer(), StellaContact.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        StellaContact stellaContact = (StellaContact) obj;
        if (stellaContact == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, "threadId", stellaContact.threadId);
        AbstractC39481nm.A0E(c4mk, "fullName", stellaContact.fullName);
        AbstractC39481nm.A0E(c4mk, "profilePictureSquareUrl", stellaContact.profilePictureSquareUrl);
        boolean z = stellaContact.isEpdRestricted;
        c4mk.A16("epdStatus");
        c4mk.A1D(z);
        boolean z2 = stellaContact.isGroup;
        c4mk.A16("isGroup");
        c4mk.A1D(z2);
        float f = stellaContact.userRank;
        c4mk.A16("userRank");
        c4mk.A0p(f);
        AbstractC39481nm.A0E(c4mk, "nickName", stellaContact.nickName);
        AbstractC39481nm.A07(c4mk, abstractC90784Lo, "groupChatParticipant", stellaContact.groupChatParticipant);
        AbstractC39481nm.A0E(c4mk, "relationship", stellaContact.relationship);
        boolean z3 = stellaContact.isE2ee;
        c4mk.A16("isE2ee");
        c4mk.A1D(z3);
        AbstractC39481nm.A0C(c4mk, stellaContact.msgRank, "msgRank");
        AbstractC39481nm.A0C(c4mk, stellaContact.callRank, "callRank");
        AbstractC39481nm.A0C(c4mk, stellaContact.incomingCallRank, "incomingCallRank");
        AbstractC39481nm.A0C(c4mk, stellaContact.outgoingCallRank, "outgoingCallRank");
        AbstractC39481nm.A0C(c4mk, stellaContact.incomingMsgRank, "incomingMsgRank");
        AbstractC39481nm.A0C(c4mk, stellaContact.outgoingMsgRank, "outgoingMsgRank");
        c4mk.A0j();
    }
}
