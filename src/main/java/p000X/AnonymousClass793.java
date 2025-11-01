package p000X;

import com.facebook.messaging.communitymessaging.notify.analytics.CommunityMessagingNotificationsLoggerModel;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.793 */
/* loaded from: classes4.dex */
public final class AnonymousClass793 {
    public final CommunityMessagingNotificationsLoggerModel A00(Map map) {
        LinkedHashMap linkedHashMapA10;
        Long lA0g;
        if (map != null) {
            String strA0c = AnonymousClass001.A0c("notification_logger_surface", map);
            CNX cnxValueOf = null;
            if (strA0c != null) {
                try {
                    cnxValueOf = CNX.valueOf(strA0c);
                } catch (IllegalArgumentException e) {
                    C18960nH.A0I("CommunityMessagingNotificationsLoggerModel", AbstractC10760Rg.A0Z("Failed to parse surface: ", strA0c), e);
                }
            }
            String strA0c2 = AnonymousClass001.A0c("notification_logger_action", map);
            CNC cncValueOf = null;
            if (strA0c2 != null) {
                try {
                    cncValueOf = CNC.valueOf(strA0c2);
                } catch (IllegalArgumentException e2) {
                    C18960nH.A0I("CommunityMessagingNotificationsLoggerModel", AbstractC10760Rg.A0Z("Failed to parse action: ", strA0c2), e2);
                }
            }
            if (cnxValueOf != null && cncValueOf != null) {
                String strA0c3 = AnonymousClass001.A0c("notification_logger_community_id", map);
                Long lA0g2 = strA0c3 != null ? AbstractC18180ln.A0g(strA0c3) : null;
                String strA0c4 = AnonymousClass001.A0c("notification_logger_thread_id", map);
                Long lA0g3 = strA0c4 != null ? AbstractC18180ln.A0g(strA0c4) : null;
                String strA0c5 = AnonymousClass001.A0c("notification_logger_group_id", map);
                Long lA0g4 = strA0c5 != null ? AbstractC18180ln.A0g(strA0c5) : null;
                String strA0c6 = AnonymousClass001.A0c("notification_logger_event", map);
                if (strA0c6 == null || strA0c6.length() == 0) {
                    strA0c6 = null;
                }
                String strA0c7 = AnonymousClass001.A0c("notification_logger_source", map);
                if (strA0c7 == null || strA0c7.length() == 0) {
                    strA0c7 = null;
                }
                String strA0c8 = AnonymousClass001.A0c("notification_logger_notification_type", map);
                if (strA0c8 == null || strA0c8.length() == 0) {
                    strA0c8 = null;
                }
                String strA0c9 = AnonymousClass001.A0c("notification_logger_sender_id", map);
                Long lA0g5 = strA0c9 != null ? AbstractC18180ln.A0g(strA0c9) : null;
                String strA0c10 = AnonymousClass001.A0c("notification_logger_community_notification_id", map);
                if (strA0c10 == null || strA0c10.length() == 0) {
                    strA0c10 = null;
                }
                String strA0c11 = AnonymousClass001.A0c("notification_logger_push_notification_id", map);
                if (strA0c11 == null || strA0c11.length() == 0) {
                    strA0c11 = null;
                }
                String strA0c12 = AnonymousClass001.A0c("notification_logger_message_id", map);
                if (strA0c12 == null || strA0c12.length() == 0) {
                    strA0c12 = null;
                }
                String strA0c13 = AnonymousClass001.A0c("notification_logger_join_behavior", map);
                Integer numA0e = strA0c13 != null ? AbstractC18180ln.A0e(strA0c13) : null;
                String strA0c14 = AnonymousClass001.A0c("notification_logger_extras_count", map);
                if (strA0c14 == null || (lA0g = AbstractC18180ln.A0g(strA0c14)) == null) {
                    linkedHashMapA10 = null;
                } else {
                    long jLongValue = lA0g.longValue();
                    linkedHashMapA10 = C18N.A10();
                    for (long j = 0; j < jLongValue; j++) {
                        Object obj = map.get(AbstractC10760Rg.A0W("notification_logger_extras_key_", j));
                        Object obj2 = map.get(AbstractC10760Rg.A0W("notification_logger_extras_value_", j));
                        if (obj != null && obj2 != null) {
                            linkedHashMapA10.put(obj, obj2);
                        }
                    }
                }
                return new CommunityMessagingNotificationsLoggerModel(cncValueOf, cnxValueOf, numA0e, lA0g2, lA0g3, lA0g4, lA0g5, strA0c6, strA0c7, strA0c8, strA0c10, strA0c11, strA0c12, linkedHashMapA10);
            }
        }
        return null;
    }
}
