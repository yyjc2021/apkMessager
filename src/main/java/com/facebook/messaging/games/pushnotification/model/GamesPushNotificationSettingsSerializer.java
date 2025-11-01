package com.facebook.messaging.games.pushnotification.model;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes7.dex */
public class GamesPushNotificationSettingsSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new GamesPushNotificationSettingsSerializer(), GamesPushNotificationSettings.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        GamesPushNotificationSettings gamesPushNotificationSettings = (GamesPushNotificationSettings) obj;
        if (gamesPushNotificationSettings == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        long j = gamesPushNotificationSettings.muteUntilSeconds;
        c4mk.A16("mute_until_seconds");
        c4mk.A0u(j);
        AbstractC39481nm.A07(c4mk, abstractC90784Lo, "push_notification_states", gamesPushNotificationSettings.pushNotificationStates);
        c4mk.A0j();
    }
}
