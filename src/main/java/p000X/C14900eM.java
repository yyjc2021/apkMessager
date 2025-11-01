package p000X;

/* renamed from: X.0eM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C14900eM implements InterfaceC14870eJ {
    @Override // p000X.InterfaceC14870eJ
    public /* bridge */ /* synthetic */ void Cr1(AbstractC14600ds abstractC14600ds, InterfaceC14920eO interfaceC14920eO) {
        C0DQ c0dq = (C0DQ) abstractC14600ds;
        if (c0dq == null || interfaceC14920eO == null) {
            return;
        }
        long j = c0dq.connectedCount;
        if (j > 0) {
            interfaceC14920eO.A53("chatd_connection_count", j);
        }
        long j2 = c0dq.disconnectedCount;
        if (j2 > 0) {
            interfaceC14920eO.A53("chatd_disconnect_count", j2);
        }
        long j3 = c0dq.sendBytes;
        if (j3 > 0) {
            interfaceC14920eO.A53("chatd_message_send_bytes", j3);
        }
        long j4 = c0dq.sendCount;
        if (j4 > 0) {
            interfaceC14920eO.A53("chatd_message_send_count", j4);
        }
        long j5 = c0dq.receiveBytes;
        if (j5 > 0) {
            interfaceC14920eO.A53("chatd_message_receive_bytes", j5);
        }
        long j6 = c0dq.receiveCount;
        if (j6 > 0) {
            interfaceC14920eO.A53("chatd_message_receive_count", j6);
        }
        long j7 = c0dq.connectedDuration;
        if (j7 > 0) {
            interfaceC14920eO.A53("chatd_current_connect_duration", j7);
        }
        long j8 = c0dq.misfiredEventCounts;
        if (j8 > 0) {
            interfaceC14920eO.A53("chatd_misfired_events_count", j8);
        }
        int i = c0dq.chatdActiveRadioTimeS;
        if (i > 0) {
            interfaceC14920eO.A52("chatd_active_radio_time", i);
        }
        int i2 = c0dq.chatdTailRadioTimeS;
        if (i2 > 0) {
            interfaceC14920eO.A52("chatd_tail_radio_time", i2);
        }
        int i3 = c0dq.chatdRadioWakeupCount;
        if (i3 > 0) {
            interfaceC14920eO.A52("chatd_wakeup_count", i3);
        }
    }
}
