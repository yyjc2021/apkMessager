package com.facebook.messaging.games.pushnotification.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes7.dex */
public class InstantGamePushNotificationStateDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public InstantGamePushNotificationStateDeserializer() {
        this.A00 = InstantGamePushNotificationState.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (InstantGamePushNotificationStateDeserializer.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                int iHashCode = str.hashCode();
                if (iHashCode != -1819658504) {
                    if (iHashCode == -195606392 && str.equals("game_id")) {
                        fbJsonFieldA0B = C18Q.A0A(InstantGamePushNotificationState.class, "gameId");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("mute_until_seconds")) {
                        fbJsonFieldA0B = C18Q.A0A(InstantGamePushNotificationState.class, "muteUntilSeconds");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                }
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
        return fbJsonFieldA0B;
    }
}
