package p000X;

import java.util.Map;

/* renamed from: X.TJs, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC58499TJs {
    public static final Map A00 = C05A.A0D(C18N.A17("messenger_community_channel_creation", 10095), C18N.A17("messenger_community_level_direct_invite_v2", 10102), C18N.A17("messenger_community_admin_direct_invite_generic", 10092), C18N.A17("messenger_community_chat_join_request_added_single_requester", 10134), C18N.A17("messenger_community_chat_join_request_added_batched", 10134), C18N.A17("messenger_e2ee_missed_call", 10010), C18N.A17("messenger_om_missed_call", 10010));

    public static final int A00(String str) {
        C24750yX.A0G(str, 0);
        Number numberA0m = C18N.A0m(str, A00);
        if (numberA0m != null) {
            return numberA0m.intValue();
        }
        return -1;
    }
}
