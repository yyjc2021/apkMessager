package com.facebook.messaging.reactions.plugins.reactions.suggestion;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.Map;
import p000X.AbstractC29061Hl;
import p000X.C0X0;
import p000X.C181488gO;
import p000X.C24750yX;
import p000X.C8VR;
import p000X.InterfaceC187048r6;

/* loaded from: classes5.dex */
public final class CustomReactionSuggestionImplementation {
    public final C0X0 A00;
    public final FbUserSession A01;
    public final InterfaceC187048r6 A02;
    public final C181488gO A03;
    public final Capabilities A04;

    public CustomReactionSuggestionImplementation(C0X0 c0x0, FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, C181488gO c181488gO, Capabilities capabilities) {
        C24750yX.A0G(interfaceC187048r6, 4);
        C24750yX.A0G(c0x0, 5);
        this.A01 = fbUserSession;
        this.A03 = c181488gO;
        this.A04 = capabilities;
        this.A02 = interfaceC187048r6;
        this.A00 = c0x0;
    }

    public static final void A00(FbUserSession fbUserSession, C181488gO c181488gO, String str, String str2, Map map) {
        C8VR c8vr = (C8VR) AbstractC29061Hl.A06(fbUserSession, 163904);
        Message message = c181488gO.A03;
        C24750yX.A0B(message);
        ParticipantInfo participantInfo = message.A0L;
        c8vr.A00(message, null, Integer.valueOf(c181488gO.A00), "quick_reaction_pill", str, null, str2, participantInfo != null ? participantInfo.A0G.f3830id : null, map);
    }
}
