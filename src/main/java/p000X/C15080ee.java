package p000X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15080ee implements InterfaceC14870eJ {
    public boolean A00 = true;

    @Override // p000X.InterfaceC14870eJ
    public /* bridge */ /* synthetic */ void Cr1(AbstractC14600ds abstractC14600ds, InterfaceC14920eO interfaceC14920eO) {
        C0J4 c0j4 = (C0J4) abstractC14600ds;
        long j = c0j4.heldTimeMs;
        if (j != 0) {
            interfaceC14920eO.A53("wakelock_held_time_ms", j);
        }
        long j2 = c0j4.acquiredCount;
        if (j2 != 0) {
            interfaceC14920eO.A53("wakelock_acquired_count", j2);
        }
        if (this.A00) {
            try {
                JSONObject jSONObjectA0B = c0j4.A0B();
                if (jSONObjectA0B != null) {
                    interfaceC14920eO.A55("wakelock_tag_time_ms", jSONObjectA0B.toString());
                }
            } catch (JSONException e) {
                AbstractC09940Nm.A00("WakeLockMetricsReporter", "Failed to serialize wakelock attribution data", e);
            }
        }
    }
}
