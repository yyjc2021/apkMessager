package p000X;

import java.util.Map;

/* renamed from: X.5n5 */
/* loaded from: classes4.dex */
public final class C121025n5 extends C0RQ implements C08R {
    public final /* synthetic */ C121015n4 $childTracker;
    public final /* synthetic */ C479229a $this_render;
    public final /* synthetic */ C120995n2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C121025n5(C479229a c479229a, C121015n4 c121015n4, C120995n2 c120995n2) {
        super(5);
        this.$childTracker = c121015n4;
        this.this$0 = c120995n2;
        this.$this_render = c479229a;
    }

    @Override // p000X.C08R
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        C27096Con c27096Con;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        int iIntValue3 = ((Number) obj3).intValue();
        int iIntValue4 = ((Number) obj4).intValue();
        int iIntValue5 = ((Number) obj5).intValue();
        this.$childTracker.A00((Map) this.this$0.A00.A02.getValue(), (Map) this.this$0.A00.A03.getValue(), iIntValue, iIntValue2);
        C120995n2 c120995n2 = this.this$0;
        if ((c120995n2.A05 || !this.$this_render.A06.A03.A01.A0L) && (c27096Con = c120995n2.A01) != null && iIntValue2 >= (iIntValue3 - 1) - c27096Con.A00) {
            c27096Con.A01.invoke();
        }
        C08R c08r = this.this$0.A03;
        if (c08r != null) {
            c08r.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue3), Integer.valueOf(iIntValue4), Integer.valueOf(iIntValue5));
        }
        return C0Es.A00;
    }
}
