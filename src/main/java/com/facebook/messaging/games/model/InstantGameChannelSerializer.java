package com.facebook.messaging.games.model;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes7.dex */
public class InstantGameChannelSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new InstantGameChannelSerializer(), InstantGameChannel.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        InstantGameChannel instantGameChannel = (InstantGameChannel) obj;
        if (instantGameChannel == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, "application_id", instantGameChannel.applicationId);
        AbstractC39481nm.A0E(c4mk, "privacy_text", instantGameChannel.privacyText);
        AbstractC39481nm.A07(c4mk, abstractC90784Lo, "permission_list", instantGameChannel.permissionList);
        c4mk.A0j();
    }
}
