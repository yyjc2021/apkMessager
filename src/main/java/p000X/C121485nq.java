package p000X;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.5nq */
/* loaded from: classes4.dex */
public final class C121485nq implements InterfaceC163827l7 {
    /* JADX WARN: Removed duplicated region for block: B:31:0x0035  */
    @Override // p000X.InterfaceC163827l7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C124745u3 A8t(C121415nj c121415nj, C119195jf c119195jf) {
        boolean z;
        C24750yX.A0G(c119195jf, 0);
        C24750yX.A0G(c121415nj, 1);
        C121245nS c121245nS = c121415nj.A0H;
        QuickPromotionDefinition quickPromotionDefinition = c119195jf.A00;
        if (c121245nS.A00(quickPromotionDefinition._promotionId) == C0RG.A0N) {
            return AbstractC124735u2.A00();
        }
        long j = quickPromotionDefinition.clientTtlSeconds * 1000;
        long j2 = c121415nj.A00;
        long j3 = c121415nj.A01;
        if (j == 0 || j3 == 0) {
            z = true;
        } else {
            z = false;
            if (j2 < j3 + j) {
            }
        }
        C124775u6 c124775u6 = new InterfaceC162767jK(j, j2, j3) { // from class: X.5u6
            public final long A00;
            public final long A01;
            public final long A02;

            public C124775u6(long j4, long j22, long j32) {
                this.A02 = j4;
                this.A01 = j22;
                this.A00 = j32;
            }

            @Override // p000X.InterfaceC162767jK
            public ImmutableMap ACb() {
                ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
                long j4 = this.A02;
                builder.put("ttlInMillis", String.valueOf(j4));
                long j5 = this.A01;
                builder.put("clientTimeInEpochMillis", String.valueOf(j5));
                long j6 = this.A00;
                builder.put("fetchTimeInEpochMillis", String.valueOf(j6));
                builder.put("deltaSinceFetchInMillis", String.valueOf((j5 - j6) - j4));
                ImmutableMap immutableMapBuild = builder.build();
                C24750yX.A0C(immutableMapBuild);
                return immutableMapBuild;
            }
        };
        return z ? AbstractC124735u2.A01(c124775u6) : AbstractC124735u2.A02(c124775u6, "outside_of_client_ttl");
    }

    @Override // p000X.InterfaceC163827l7
    public String DLX() {
        return "client_ttl";
    }
}
