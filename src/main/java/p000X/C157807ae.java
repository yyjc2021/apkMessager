package p000X;

import com.facebook.push.constants.PushProperty;
import com.facebook.user.model.UserKey;
import java.util.Map;

/* renamed from: X.7ae */
/* loaded from: classes4.dex */
public final class C157807ae {
    public final C273418w A00 = C273518x.A00(82986);
    public final C1ZI A01 = AbstractC93764aE.A0M();

    public static final C03R A00(Map map) {
        Object obj = map.get("notification.notificationId");
        String str = (String) ((!(obj instanceof String) || obj == null) ? C18N.A17(null, "notifId not found") : C18N.A17(obj, null)).first;
        Object obj2 = map.get("notification.message_id");
        C03R c03rA17 = (!(obj2 instanceof String) || obj2 == null) ? C18N.A17(null, "messageId not found") : C18N.A17(obj2, null);
        String str2 = (String) c03rA17.first;
        Object obj3 = c03rA17.second;
        if (obj3 != null || str2 == null) {
            return C18N.A17(null, obj3);
        }
        Object obj4 = map.get("notification.senderId");
        UserKey userKey = (UserKey) (obj4 == null ? C18N.A17(null, "senderId not found") : C18N.A17(new UserKey(EnumC27841Bf.FACEBOOK, obj4.toString()), null)).first;
        Object obj5 = map.get("notification.notif_type");
        String str3 = (String) ((!(obj5 instanceof String) || obj5 == null) ? C18N.A17(null, "notifType not found") : C18N.A17(obj5, null)).first;
        Object obj6 = map.get("notification.timestampMs");
        Number number = (Number) ((!(obj6 instanceof Long) || obj6 == null) ? C18N.A17(null, "timestampMs not found, or isn't a Long") : C18N.A17(obj6, null)).first;
        return C18N.A17(new PushProperty(EnumC110885Ia.A0M, null, null, null, str, str2, str3, userKey != null ? userKey.f3830id : null, null, null, null, null, null, null, null, 0, AbstractC93754aD.A0A(number), 0L, 0L, false), null);
    }
}
