package p000X;

import com.facebook.quicklog.EventBuilder;

/* renamed from: X.3Ks, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C70373Ks {
    public static int A01 = 1;
    public final C0M4 A00 = C271818c.A00(16494);

    public static void A00(C70373Ks c70373Ks, C14650dx c14650dx, String str, int i, long j) {
        EventBuilder eventBuilderMarkEventBuilder = C18N.A0V(c70373Ks.A00).markEventBuilder(i, "mobile_power_stats");
        eventBuilderMarkEventBuilder.annotate("dimension", str);
        eventBuilderMarkEventBuilder.annotate("session_seq_no", j);
        eventBuilderMarkEventBuilder.annotate("snapshot_count", A01);
        int i2 = 0;
        Class[] clsArr = {C0J2.class, C0Io.class, C0Iz.class, C0J5.class, C09100Iv.class, C0JA.class, C0DQ.class};
        do {
            Class cls = clsArr[i2];
            AbstractC14600ds abstractC14600dsA0B = c14650dx.A0B(cls);
            if (abstractC14600dsA0B != null) {
                eventBuilderMarkEventBuilder.annotate(cls.getName(), abstractC14600dsA0B.toString());
            }
            i2++;
        } while (i2 < 7);
        C0J2 c0j2 = (C0J2) c14650dx.A0B(C0J2.class);
        if (c0j2 != null) {
            eventBuilderMarkEventBuilder.annotate(AnonymousClass000.A00(259), c0j2.realtimeMs);
        }
        C0Io c0Io = (C0Io) c14650dx.A0B(C0Io.class);
        if (c0Io != null) {
            eventBuilderMarkEventBuilder.annotate("cpu_user_time_s", c0Io.userTimeS);
            eventBuilderMarkEventBuilder.annotate("cpu_system_time_s", c0Io.systemTimeS);
            eventBuilderMarkEventBuilder.annotate("child_cpu_user_time_s", c0Io.childUserTimeS);
            eventBuilderMarkEventBuilder.annotate("child_cpu_system_time_s", c0Io.childSystemTimeS);
            eventBuilderMarkEventBuilder.annotate("total_cpu_time_s", c0Io.userTimeS + c0Io.systemTimeS + c0Io.childSystemTimeS + c0Io.childUserTimeS);
        }
        C0J5 c0j5 = (C0J5) c14650dx.A0B(C0J5.class);
        if (c0j5 != null) {
            eventBuilderMarkEventBuilder.annotate("liger_full_power_time_s", c0j5.ligerFullPowerTimeS);
            eventBuilderMarkEventBuilder.annotate("liger_low_power_time_s", c0j5.ligerLowPowerTimeS);
            eventBuilderMarkEventBuilder.annotate("liger_request_count", c0j5.ligerRequestCount);
            eventBuilderMarkEventBuilder.annotate("liger_wakeup_count", c0j5.ligerWakeupCount);
            eventBuilderMarkEventBuilder.annotate("mqtt_full_power_time_s", c0j5.mqttFullPowerTimeS);
            eventBuilderMarkEventBuilder.annotate("mqtt_low_power_time_s", c0j5.mqttLowPowerTimeS);
            eventBuilderMarkEventBuilder.annotate("mqtt_request_count", c0j5.mqttRequestCount);
            eventBuilderMarkEventBuilder.annotate("mqtt_wakeup_count", c0j5.mqttWakeupCount);
        }
        C0Iz c0Iz = (C0Iz) c14650dx.A0B(C0Iz.class);
        if (c0Iz != null) {
            eventBuilderMarkEventBuilder.annotate("mobile_bytes_rx", c0Iz.mobileBytesRx);
            eventBuilderMarkEventBuilder.annotate("mobile_bytes_tx", c0Iz.mobileBytesTx);
            eventBuilderMarkEventBuilder.annotate("wifi_bytes_rx", c0Iz.wifiBytesRx);
            eventBuilderMarkEventBuilder.annotate("wifi_bytes_tx", c0Iz.wifiBytesTx);
        }
        C0DQ c0dq = (C0DQ) c14650dx.A0B(C0DQ.class);
        if (c0dq != null) {
            eventBuilderMarkEventBuilder.annotate("chatd_connection_count", c0dq.connectedCount);
            eventBuilderMarkEventBuilder.annotate("chatd_disconnect_count", c0dq.disconnectedCount);
            eventBuilderMarkEventBuilder.annotate("chatd_message_send_bytes", c0dq.sendBytes);
            eventBuilderMarkEventBuilder.annotate("chatd_message_send_count", c0dq.sendCount);
            eventBuilderMarkEventBuilder.annotate("chatd_message_receive_bytes", c0dq.receiveBytes);
            eventBuilderMarkEventBuilder.annotate("chatd_message_receive_count", c0dq.receiveCount);
            eventBuilderMarkEventBuilder.annotate("chatd_current_connect_duration", c0dq.connectedDuration);
            eventBuilderMarkEventBuilder.annotate("chatd_misfired_events_count", c0dq.misfiredEventCounts);
            eventBuilderMarkEventBuilder.annotate("chatd_active_radio_time", c0dq.chatdActiveRadioTimeS);
            eventBuilderMarkEventBuilder.annotate("chatd_tail_radio_time", c0dq.chatdTailRadioTimeS);
            eventBuilderMarkEventBuilder.annotate("chatd_wakeup_count", c0dq.chatdRadioWakeupCount);
        }
        C0JA c0ja = (C0JA) c14650dx.A0B(C0JA.class);
        if (c0ja != null) {
            eventBuilderMarkEventBuilder.annotate(AnonymousClass000.A00(307), c0ja.javaHeapAllocatedKb);
            eventBuilderMarkEventBuilder.annotate(AnonymousClass000.A00(308), c0ja.javaHeapMaxSizeKb);
            eventBuilderMarkEventBuilder.annotate(AnonymousClass000.A00(313), c0ja.nativeHeapAllocatedKb);
            eventBuilderMarkEventBuilder.annotate(AnonymousClass000.A00(314), c0ja.nativeHeapSizeKb);
            eventBuilderMarkEventBuilder.annotate("vm_rss_kb", c0ja.vmRssKb);
            eventBuilderMarkEventBuilder.annotate("vm_size_kb", c0ja.vmSizeKb);
        }
        C09100Iv c09100Iv = (C09100Iv) c14650dx.A0B(C09100Iv.class);
        if (c09100Iv != null) {
            eventBuilderMarkEventBuilder.annotate("blk_io_ticks", c09100Iv.blkIoTicks);
            eventBuilderMarkEventBuilder.annotate(AnonymousClass000.A00(213), c09100Iv.cancelledWriteBytes);
            eventBuilderMarkEventBuilder.annotate("major_faults_count", c09100Iv.majorFaults);
            eventBuilderMarkEventBuilder.annotate("rchar_bytes", c09100Iv.rcharBytes);
            eventBuilderMarkEventBuilder.annotate("read_bytes", c09100Iv.readBytes);
            eventBuilderMarkEventBuilder.annotate("syscr_count", c09100Iv.syscrCount);
            eventBuilderMarkEventBuilder.annotate("syscw_count", c09100Iv.syscwCount);
            eventBuilderMarkEventBuilder.annotate("wchar_bytes", c09100Iv.wcharBytes);
            eventBuilderMarkEventBuilder.annotate(AnonymousClass000.A00(269), c09100Iv.writeBytes);
        }
        eventBuilderMarkEventBuilder.report();
    }
}
