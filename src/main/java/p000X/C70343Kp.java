package p000X;

import java.util.HashMap;

/* renamed from: X.3Kp */
/* loaded from: classes2.dex */
public final class C70343Kp {
    public final C273418w A00 = C273518x.A00(65723);

    public static void A00(C70343Kp c70343Kp, Integer num, Long l, String str, String str2, String str3) {
        AbstractC62122ri abstractC62122riA02 = C273418w.A02(c70343Kp, "rtc_callsite_impression");
        if (abstractC62122riA02.A0C()) {
            abstractC62122riA02.A09("pigeon_reserved_keyword_module", "webrtc");
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("call_trigger_grouping", "push_notif");
            mapA0w.put(AnonymousClass000.A00(43), null);
            mapA0w.put("reason", null);
            mapA0w.put("peer_id", null);
            mapA0w.put("group_participant_count", 0);
            if (l != null) {
                mapA0w.put("thread_id", l);
            }
            if (str2 != null) {
                mapA0w.put("conference_name", str2);
            }
            if (str3 != null) {
                mapA0w.put("server_info_data", str3);
            }
            mapA0w.put(AbstractC76793hO.A00(39), num);
            AbstractC62122ri.A00(abstractC62122riA02, str, mapA0w);
        }
    }
}
