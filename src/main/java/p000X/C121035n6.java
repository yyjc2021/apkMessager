package p000X;

import java.util.Map;

/* renamed from: X.5n6 */
/* loaded from: classes4.dex */
public final class C121035n6 extends C0RQ implements C08R {
    public final /* synthetic */ C121015n4 $childTracker;
    public final /* synthetic */ C120995n2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C121035n6(C121015n4 c121015n4, C120995n2 c120995n2) {
        super(5);
        this.$childTracker = c121015n4;
        this.this$0 = c120995n2;
    }

    @Override // p000X.C08R
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        long jLongValue = ((Number) obj3).longValue();
        int iIntValue = ((Number) obj4).intValue();
        int iIntValue2 = ((Number) obj5).intValue();
        this.$childTracker.A00((Map) this.this$0.A00.A02.getValue(), (Map) this.this$0.A00.A03.getValue(), iIntValue, iIntValue2);
        C08R c08r = this.this$0.A02;
        if (c08r != null) {
            c08r.invoke(obj, obj2, Long.valueOf(jLongValue), Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
        }
        return C0Es.A00;
    }
}
