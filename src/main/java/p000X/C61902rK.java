package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2rK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C61902rK extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f122$t;
    public final int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C61902rK(Object obj, int i, Object obj2, int i2, int i3) {
        super(0);
        this.f122$t = i3;
        this.A03 = obj;
        this.A00 = i;
        this.A02 = obj2;
        this.A01 = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.f122$t != 0) {
            C1T1 c1t1 = (C1T1) this.A03;
            C1T2 c1t2 = c1t1.A00;
            c1t2.A04 = ((C0Js) c1t1.A0B.A00.get()).now();
            int i = 0;
            Integer[] numArr = {1, 2};
            do {
                int iIntValue = numArr[i].intValue();
                if (C1T1.A05(c1t1, iIntValue)) {
                    C1T1.A00(c1t1).markerAnnotate(729351308, iIntValue, "mailbox_sync_paging_progress", this.A00);
                    C1T1.A00(c1t1).markerAnnotate(729351308, iIntValue, "mailbox_sync_paging_total", this.A01);
                    if (iIntValue == 1) {
                        C1T1.A00(c1t1).markerPoint(729351308, iIntValue, "other_sync_completed");
                    } else if (iIntValue == 2) {
                        C1T1.A00(c1t1).markerPoint(729351308, iIntValue, "sync_completed");
                        C1T1.A01(c1t2, c1t1, 2);
                    }
                }
                i++;
            } while (i < 2);
        } else {
            C1T5 c1t5 = (C1T5) this.A03;
            int i2 = this.A00;
            if (C1T5.A01(c1t5).isMarkerOn(729363290, i2)) {
                C1T6 c1t6 = (C1T6) this.A02;
                int i3 = c1t6.A05 + 1;
                c1t6.A05 = i3;
                if (i3 <= 5) {
                    C1T5.A01(c1t5).markerPoint(729363290, i2, AbstractC10760Rg.A0V("non_mailbox_sync_completed_", c1t6.A05));
                }
                Map map = c1t6.A0L;
                Integer numValueOf = Integer.valueOf(this.A01);
                Number number = (Number) map.get(numValueOf);
                map.put(numValueOf, Integer.valueOf((number != null ? number.intValue() : 0) + 1));
            }
        }
        return C0Es.A00;
    }
}
