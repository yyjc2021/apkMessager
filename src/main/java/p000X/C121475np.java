package p000X;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.5np */
/* loaded from: classes4.dex */
public final class C121475np implements InterfaceC163827l7 {
    @Override // p000X.InterfaceC163827l7
    public C124745u3 A8t(C121415nj c121415nj, C119195jf c119195jf) {
        C24750yX.A0G(c119195jf, 0);
        C24750yX.A0G(c121415nj, 1);
        C121245nS c121245nS = c121415nj.A0H;
        QuickPromotionDefinition quickPromotionDefinition = c119195jf.A00;
        if (c121245nS.A00(quickPromotionDefinition._promotionId) == C0RG.A0N) {
            return AbstractC124735u2.A00();
        }
        long j = quickPromotionDefinition.startTime * 1000;
        long j2 = quickPromotionDefinition.endTime * 1000;
        long j3 = c121415nj.A00;
        boolean z = (j == 0 || j3 > j) && (j2 == 0 || j3 < j2);
        C124765u5 c124765u5 = new InterfaceC162767jK(j, j2, j3) { // from class: X.5u5
            public final long A00;
            public final long A01;
            public final long A02;

            public C124765u5(long j4, long j22, long j32) {
                this.A02 = j4;
                this.A01 = j22;
                this.A00 = j32;
            }

            @Override // p000X.InterfaceC162767jK
            public ImmutableMap ACb() {
                ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
                builder.put("startTimeEpochMillis", String.valueOf(this.A02));
                builder.put("endTimeEpochMillis", String.valueOf(this.A01));
                builder.put("clientTimeInEpochMillis", String.valueOf(this.A00));
                ImmutableMap immutableMapBuild = builder.build();
                C24750yX.A0C(immutableMapBuild);
                return immutableMapBuild;
            }
        };
        return z ? AbstractC124735u2.A01(c124765u5) : AbstractC124735u2.A02(c124765u5, "outside_of_enabled_time");
    }

    @Override // p000X.InterfaceC163827l7
    public String DLX() {
        return "client_enabled_time";
    }
}
