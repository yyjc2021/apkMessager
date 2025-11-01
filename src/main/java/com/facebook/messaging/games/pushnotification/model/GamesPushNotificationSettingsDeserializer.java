package com.facebook.messaging.games.pushnotification.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AbstractC64452vz;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes7.dex */
public class GamesPushNotificationSettingsDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public GamesPushNotificationSettingsDeserializer() {
        this.A00 = GamesPushNotificationSettings.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (GamesPushNotificationSettingsDeserializer.class) {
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
                    if (iHashCode == -240312527 && str.equals("push_notification_states")) {
                        fbJsonFieldA0B = FbJsonField.jsonField(GamesPushNotificationSettings.class.getDeclaredField("pushNotificationStates"), InstantGamePushNotificationState.class, (AbstractC64452vz) null);
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("mute_until_seconds")) {
                        fbJsonFieldA0B = C18Q.A0A(GamesPushNotificationSettings.class, "muteUntilSeconds");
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
