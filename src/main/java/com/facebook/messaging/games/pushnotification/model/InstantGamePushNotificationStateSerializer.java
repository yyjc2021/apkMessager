package com.facebook.messaging.games.pushnotification.model;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes7.dex */
public class InstantGamePushNotificationStateSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new InstantGamePushNotificationStateSerializer(), InstantGamePushNotificationState.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        InstantGamePushNotificationState instantGamePushNotificationState = (InstantGamePushNotificationState) obj;
        if (instantGamePushNotificationState == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        long j = instantGamePushNotificationState.muteUntilSeconds;
        c4mk.A16("mute_until_seconds");
        c4mk.A0u(j);
        AbstractC39481nm.A0E(c4mk, "game_id", instantGamePushNotificationState.gameId);
        c4mk.A0j();
    }
}
