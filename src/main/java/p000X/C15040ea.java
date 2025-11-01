package p000X;

/* renamed from: X.0ea, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15040ea implements InterfaceC14870eJ {
    @Override // p000X.InterfaceC14870eJ
    public /* bridge */ /* synthetic */ void Cr1(AbstractC14600ds abstractC14600ds, InterfaceC14920eO interfaceC14920eO) {
        C0J8 c0j8 = (C0J8) abstractC14600ds;
        int i = c0j8.acraActiveRadioTimeS;
        if (i != 0) {
            interfaceC14920eO.A52("acra_active_radio_time_s", i);
        }
        int i2 = c0j8.acraTailRadioTimeS;
        if (i2 != 0) {
            interfaceC14920eO.A52("acra_tail_radio_time_s", i2);
        }
        int i3 = c0j8.acraRadioWakeupCount;
        if (i3 != 0) {
            interfaceC14920eO.A52("acra_radio_wakeup_count", i3);
        }
        long j = c0j8.acraTxBytes;
        if (j != 0) {
            interfaceC14920eO.A53("acra_tx_bytes", j);
        }
    }
}
