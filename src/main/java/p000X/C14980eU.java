package p000X;

/* renamed from: X.0eU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C14980eU implements InterfaceC14870eJ {
    @Override // p000X.InterfaceC14870eJ
    public /* bridge */ /* synthetic */ void Cr1(AbstractC14600ds abstractC14600ds, InterfaceC14920eO interfaceC14920eO) {
        C0JC c0jc = (C0JC) abstractC14600ds;
        C24750yX.A0I(c0jc, interfaceC14920eO);
        long j = c0jc.numLocalMessagesSent;
        if (j > 0) {
            interfaceC14920eO.A53("messenger_num_local_messages_sent", j);
            long j2 = c0jc.numLocalMessagesSent;
            interfaceC14920eO.A51("messenger_average_local_send_latency", j2 == 0 ? 0.0d : c0jc.localSendLatencySum / j2);
        }
        long j3 = c0jc.numThreadViewsSelected;
        if (j3 > 0) {
            interfaceC14920eO.A53("messenger_num_thread_views_selected", j3);
            long j4 = c0jc.numThreadViewsSelected;
            interfaceC14920eO.A51("messenger_average_tltv_latency", j4 == 0 ? 0.0d : c0jc.threadListToThreadViewLatencySum / j4);
        }
        long j5 = c0jc.lukeWarmStartLatency;
        if (j5 > 0) {
            interfaceC14920eO.A53("messenger_luke_warm_start_latency", j5);
        }
        long j6 = c0jc.warmStartLatency;
        if (j6 > 0) {
            interfaceC14920eO.A53("messenger_warm_start_latency", j6);
        }
        long j7 = c0jc.chatHeadCollapsedDuration;
        if (j7 > 0) {
            interfaceC14920eO.A53("messenger_chathead_collapsed_time_ms", j7);
        }
        long j8 = c0jc.chatHeadExpandedDuration;
        if (j8 > 0) {
            interfaceC14920eO.A53("messenger_chathead_expanded_time_ms", j8);
        }
        long j9 = c0jc.gamesActiveDuration;
        if (j9 > 0) {
            interfaceC14920eO.A53("messenger_games_active_time_ms", j9);
        }
        long j10 = c0jc.numUserTypingEvent;
        if (j10 > 0) {
            interfaceC14920eO.A53("messenger_num_user_typing_event", j10);
            long j11 = c0jc.numUserTypingEvent;
            interfaceC14920eO.A51("messenger_average_user_typing_latency_ms", j11 == 0 ? 0.0d : c0jc.userTypingLatencySum / j11);
        }
    }
}
