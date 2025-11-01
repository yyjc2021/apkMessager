package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6ic, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC140986ic {
    public static final String A00(ThreadKey threadKey, Boolean bool, Boolean bool2, Integer num) {
        C2M9 c2m9;
        String strValueOf;
        boolean zA1T = (threadKey == null || (strValueOf = String.valueOf(threadKey.A0w())) == null) ? false : ((C34781ei) C272118f.A01(67762)).A1T(strValueOf);
        if (threadKey == null) {
            c2m9 = null;
        } else {
            if (threadKey.A1P()) {
                return "thread:marketplace";
            }
            c2m9 = threadKey.A06;
        }
        if (c2m9 == C2M9.A0I) {
            return "thread:mk";
        }
        if (threadKey != null) {
            if (threadKey.A12()) {
                return "thread_act:one_to_one";
            }
            if (threadKey.A11()) {
                return "thread_act:group";
            }
        }
        return ThreadKey.A0j(threadKey) ? "community_thread_subthread" : ThreadKey.A0X(threadKey) ? zA1T ? AbstractC22351AkC.A00(441) : AbstractC22351AkC.A00(769) : (threadKey == null || !threadKey.A14()) ? ThreadKey.A0a(threadKey) ? (bool == null || bool.equals(true)) ? "thread_community" : "community_thread_preview" : (threadKey == null || threadKey.A06 != C2M9.A0S) ? ThreadKey.A0l(threadKey) ? C24750yX.areEqual(bool2, true) ? "thread_broadcast_channel_message_as_page" : (bool == null || bool.equals(true)) ? "thread_broadcast_channel" : "thread_broadcast_channel_preview" : (threadKey == null || !threadKey.A1W()) ? ThreadKey.A0q(threadKey) ? "thread_open:one_to_one" : (threadKey == null || !threadKey.A1L()) ? "thread" : "thread_open:group" : "thread:self_open" : (bool == null || bool.equals(true)) ? "thread_social_channel" : "thread_social_channel_preview" : (num == null || num.intValue() != 2) ? AbstractC22351AkC.A00(768) : "ugc_agent_1_1_activities_thread";
    }
}
