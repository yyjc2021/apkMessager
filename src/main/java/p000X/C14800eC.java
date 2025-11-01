package p000X;

import android.os.health.SystemHealthManager;

/* renamed from: X.0eC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C14800eC extends C0Kd {
    public SystemHealthManager A00;

    @Override // p000X.C0Kd
    public /* bridge */ /* synthetic */ AbstractC14600ds A03() {
        return new C14790eB();
    }

    @Override // p000X.C0Kd
    public /* bridge */ /* synthetic */ boolean A04(AbstractC14600ds abstractC14600ds) {
        try {
            ((C14790eB) abstractC14600ds).A0C(this.A00.takeMyUidSnapshot());
            return true;
        } catch (RuntimeException e) {
            AbstractC09940Nm.A00("HealthStatsMetricsCollector", "Unable to snapshot healthstats", e);
            return false;
        }
    }
}
