package p000X;

/* renamed from: X.0Is, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0Is extends AbstractC14600ds {
    public float batteryLevelPct;
    public long batteryRealtimeMs;
    public long chargingRealtimeMs;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C0Is c0Is = (C0Is) obj;
                if (this.batteryLevelPct != c0Is.batteryLevelPct || this.batteryRealtimeMs != c0Is.batteryRealtimeMs || this.chargingRealtimeMs != c0Is.chargingRealtimeMs) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A08(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        long j;
        C0Is c0Is = (C0Is) abstractC14600ds;
        C0Is c0Is2 = (C0Is) abstractC14600ds2;
        if (c0Is2 == null) {
            c0Is2 = new C0Is();
        }
        if (c0Is == null) {
            c0Is2.batteryLevelPct = this.batteryLevelPct;
            c0Is2.batteryRealtimeMs = this.batteryRealtimeMs;
            j = this.chargingRealtimeMs;
        } else {
            c0Is2.batteryLevelPct = this.batteryLevelPct - c0Is.batteryLevelPct;
            c0Is2.batteryRealtimeMs = this.batteryRealtimeMs - c0Is.batteryRealtimeMs;
            j = this.chargingRealtimeMs - c0Is.chargingRealtimeMs;
        }
        c0Is2.chargingRealtimeMs = j;
        return c0Is2;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A09(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        long j;
        C0Is c0Is = (C0Is) abstractC14600ds;
        C0Is c0Is2 = (C0Is) abstractC14600ds2;
        if (c0Is2 == null) {
            c0Is2 = new C0Is();
        }
        if (c0Is == null) {
            c0Is2.batteryLevelPct = this.batteryLevelPct;
            c0Is2.batteryRealtimeMs = this.batteryRealtimeMs;
            j = this.chargingRealtimeMs;
        } else {
            c0Is2.batteryLevelPct = this.batteryLevelPct + c0Is.batteryLevelPct;
            c0Is2.batteryRealtimeMs = this.batteryRealtimeMs + c0Is.batteryRealtimeMs;
            j = this.chargingRealtimeMs + c0Is.chargingRealtimeMs;
        }
        c0Is2.chargingRealtimeMs = j;
        return c0Is2;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ void A0A(AbstractC14600ds abstractC14600ds) {
        C0Is c0Is = (C0Is) abstractC14600ds;
        this.batteryLevelPct = c0Is.batteryLevelPct;
        this.batteryRealtimeMs = c0Is.batteryRealtimeMs;
        this.chargingRealtimeMs = c0Is.chargingRealtimeMs;
    }

    public int hashCode() {
        float f = this.batteryLevelPct;
        return AnonymousClass002.A02(this.chargingRealtimeMs, AnonymousClass002.A01(this.batteryRealtimeMs, (f != 0.0f ? Float.floatToIntBits(f) : 0) * 31));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DeviceBatteryMetrics{batteryLevelPct=");
        sbA0k.append(this.batteryLevelPct);
        sbA0k.append(", batteryRealtimeMs=");
        sbA0k.append(this.batteryRealtimeMs);
        sbA0k.append(", chargingRealtimeMs=");
        return AnonymousClass002.A09(sbA0k, this.chargingRealtimeMs);
    }
}
