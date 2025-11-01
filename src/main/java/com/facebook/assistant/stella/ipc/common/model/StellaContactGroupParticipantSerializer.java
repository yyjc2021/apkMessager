package com.facebook.assistant.stella.ipc.common.model;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes7.dex */
public class StellaContactGroupParticipantSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new StellaContactGroupParticipantSerializer(), StellaContactGroupParticipant.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        StellaContactGroupParticipant stellaContactGroupParticipant = (StellaContactGroupParticipant) obj;
        if (stellaContactGroupParticipant == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, "id", stellaContactGroupParticipant.f3499id);
        AbstractC39481nm.A0E(c4mk, "name", stellaContactGroupParticipant.name);
        c4mk.A0j();
    }
}
