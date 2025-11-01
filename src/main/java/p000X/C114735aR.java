package p000X;

import android.app.NotificationChannel;
import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;
import java.util.Map;

/* renamed from: X.5aR */
/* loaded from: classes4.dex */
public final class C114735aR {
    public static final void A00(NotificationChannel notificationChannel, FbUserSession fbUserSession, Long l, Long l2, Long l3, String str, String str2) {
        C24750yX.A0G(fbUserSession, 0);
        C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC93754aD.A0K(), C1OD.A02, "msgr_notif_channels");
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A7f("event_type", str);
            c62112rgA00.A6X("sdk_version", C18N.A0l(Build.VERSION.SDK_INT));
            if (notificationChannel != null) {
                c62112rgA00.A7f("channel_id", notificationChannel.getId());
                c62112rgA00.A6X("channel_mask", C18N.A0l(C3lY.A00(notificationChannel)));
            }
            if (l != null) {
                c62112rgA00.A6X("create_total", l);
            }
            if (l2 != null) {
                c62112rgA00.A6X("delete_total", l2);
            }
            if (str2 != null) {
                c62112rgA00.A7f("callsite_identifier", str2);
            }
            if (l3 != null) {
                c62112rgA00.A6X("unread_notif_delete_count", l3);
            }
            c62112rgA00.Beo();
        }
    }

    public static final void A01(FbUserSession fbUserSession, String str, String str2) {
        C62112rg c62112rgA0A = C18O.A0A(C18P.A0J(fbUserSession), "msgr_notif_channels");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("event_type", str);
            c62112rgA0A.A6X("sdk_version", C18N.A0l(Build.VERSION.SDK_INT));
            c62112rgA0A.A7f("channel_id", str2);
            c62112rgA0A.Beo();
        }
    }

    public static final void A02(String str, List list, Map map) {
        C24750yX.A0G(map, 4);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "msgr_fg_service_notif_channel_error");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7u("active_channels", list);
            c62112rgA0A.A7f("fg_service_type", str);
            c62112rgA0A.A0E("is_fix_enabled");
            c62112rgA0A.A6Z("notif_to_channel_map", map);
            c62112rgA0A.A69("sdk_version", Integer.valueOf(Build.VERSION.SDK_INT));
            c62112rgA0A.Beo();
        }
    }
}
