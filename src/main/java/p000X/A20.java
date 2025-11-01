package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes5.dex */
public final class A20 {
    public final C273418w A00 = C273318u.A00(67836);

    public static final String A00(boolean z, boolean z2, boolean z3, boolean z4) {
        return z ? z2 ? z3 ? "multiway_join_chat_head_video_button" : "multiway_join_thread_view_video_button" : z3 ? "multiway_join_chat_head_button" : "multiway_join_thread_view_button" : z2 ? z3 ? "multiway_call_chat_head_video_button" : "multiway_call_thread_view_video_button" : z4 ? "marketplace_thread" : z3 ? "multiway_call_chat_head_button" : "multiway_call_thread_view_button";
    }

    public final String A01(FbUserSession fbUserSession, ThreadKey threadKey, boolean z, boolean z2) {
        C24750yX.A0G(fbUserSession, 3);
        if (ThreadKey.A0Y(threadKey)) {
            return z2 ? z ? "sc_join_thread_view_button_chat_head" : "sc_join_thread_view_button" : z ? "sc_thread_view_button_chat_head" : "sc_thread_view_button";
        }
        if (ThreadKey.A0X(threadKey)) {
            return z ? "meta_ai_chat_head_button" : "meta_ai_thread_view_button";
        }
        C0M4 c0m4 = this.A00.A00;
        ((C125315v5) c0m4.get()).A01(fbUserSession, threadKey);
        return z ? "chat_head_button" : ((C125315v5) c0m4.get()).A01(fbUserSession, threadKey) ? "page_thread_view_button" : "thread_view_button";
    }

    public final String A02(FbUserSession fbUserSession, ThreadKey threadKey, boolean z, boolean z2) {
        C24750yX.A0G(fbUserSession, 3);
        return ThreadKey.A0Y(threadKey) ? z2 ? z ? "sc_join_thread_view_button_video_chat_head" : "sc_join_thread_view_button_video" : z ? "sc_thread_view_button_video_chat_head" : "sc_thread_view_button_video" : z ? "chat_video_button" : ((C125315v5) C273418w.A0D(this.A00)).A01(fbUserSession, threadKey) ? "page_thread_view_button_video" : "thread_view_button_video";
    }
}
