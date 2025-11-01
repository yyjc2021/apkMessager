package p000X;

import com.google.common.collect.ImmutableMap;

/* renamed from: X.5u8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C124785u8 implements InterfaceC162767jK {
    public Long A00;
    public Long A01;
    public Long A02;
    public Long A03;
    public final C5u7 A04;

    public C124785u8(C5u7 c5u7) {
        this.A04 = c5u7;
    }

    @Override // p000X.InterfaceC162767jK
    public ImmutableMap ACb() {
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        C121415nj c121415nj = this.A04.A00;
        long j = c121415nj.A00;
        builder.put("currentTimeEpochMillis", String.valueOf(j));
        Long l = this.A01;
        if (l != null) {
            builder.put("lastDismissalEpochMillis", String.valueOf(l.longValue()));
            builder.put("surfaceCoolDownMillis", String.valueOf(c121415nj.A04));
        }
        Long l2 = this.A00;
        if (l2 != null) {
            builder.put("dismissDeltaMillis", String.valueOf(j - l2.longValue()));
        }
        Long l3 = this.A02;
        if (l3 != null) {
            builder.put("lastImpressionEpochMillis", String.valueOf(l3.longValue()));
            builder.put("minImpressionDelayMillis", String.valueOf(c121415nj.A02));
        }
        Long l4 = this.A03;
        if (l4 != null) {
            builder.put("impressionDeltaMillis", String.valueOf(j - l4.longValue()));
        }
        ImmutableMap immutableMapBuild = builder.build();
        C24750yX.A0C(immutableMapBuild);
        return immutableMapBuild;
    }
}
