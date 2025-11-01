package p000X;

/* renamed from: X.0eb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15050eb implements InterfaceC14870eJ {
    public static boolean A00(InterfaceC14920eO interfaceC14920eO, String str, int i) {
        if (i == 0) {
            return false;
        }
        interfaceC14920eO.A52(str, i);
        return true;
    }

    @Override // p000X.InterfaceC14870eJ
    public /* bridge */ /* synthetic */ void Cr1(AbstractC14600ds abstractC14600ds, InterfaceC14920eO interfaceC14920eO) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        C0J5 c0j5 = (C0J5) abstractC14600ds;
        boolean zA00 = A00(interfaceC14920eO, "mqtt_full_power_time_s", c0j5.mqttFullPowerTimeS) | A00(interfaceC14920eO, "mqtt_low_power_time_s", c0j5.mqttLowPowerTimeS);
        long j = c0j5.mqttTxBytes;
        if (j == 0) {
            z = false;
        } else {
            interfaceC14920eO.A53("mqtt_tx_bytes", j);
            z = true;
        }
        boolean z5 = zA00 | z;
        long j2 = c0j5.mqttRxBytes;
        if (j2 == 0) {
            z2 = false;
        } else {
            interfaceC14920eO.A53("mqtt_rx_bytes", j2);
            z2 = true;
        }
        boolean zA002 = z5 | z2 | A00(interfaceC14920eO, "mqtt_request_count", c0j5.mqttRequestCount) | A00(interfaceC14920eO, "mqtt_wakeup_count", c0j5.mqttWakeupCount) | A00(interfaceC14920eO, "liger_full_power_time_s", c0j5.ligerFullPowerTimeS) | A00(interfaceC14920eO, "liger_low_power_time_s", c0j5.ligerLowPowerTimeS);
        long j3 = c0j5.ligerTxBytes;
        if (j3 == 0) {
            z3 = false;
        } else {
            interfaceC14920eO.A53("liger_tx_bytes", j3);
            z3 = true;
        }
        boolean z6 = zA002 | z3;
        long j4 = c0j5.ligerRxBytes;
        if (j4 == 0) {
            z4 = false;
        } else {
            interfaceC14920eO.A53("liger_rx_bytes", j4);
            z4 = true;
        }
        boolean zA003 = z6 | z4 | A00(interfaceC14920eO, "liger_request_count", c0j5.ligerRequestCount) | A00(interfaceC14920eO, "liger_wakeup_count", c0j5.ligerWakeupCount) | A00(interfaceC14920eO, "proxygen_active_radio_time_s", c0j5.proxygenActiveRadioTimeS);
        int i = c0j5.proxygenTailRadioTimeS;
        if (i != 0) {
            interfaceC14920eO.A52("proxygen_tail_radio_time_s", i);
        } else if (!zA003) {
            return;
        }
        interfaceC14920eO.A52("proxygen_meter_version", 1);
    }
}
