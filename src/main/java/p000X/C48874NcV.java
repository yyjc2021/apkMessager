package p000X;

import androidx.core.widget.NestedScrollView;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function3;

/* renamed from: X.NcV */
/* loaded from: classes9.dex */
public final class C48874NcV implements InterfaceC44205Ksn {

    /* renamed from: $t */
    public final int f2855$t;
    public final Object A00;

    @NeverInline
    public C48874NcV(Object obj, int i) {
        this.f2855$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC44205Ksn
    public final void CRr(NestedScrollView nestedScrollView, int i, int i2) {
        boolean z;
        switch (this.f2855$t) {
            case 0:
                C24750yX.A0G(nestedScrollView, 0);
                ((Function3) this.A00).invoke(nestedScrollView, Integer.valueOf(i), Integer.valueOf(i2));
                break;
            case 1:
                AbstractC46195Lt5 abstractC46195Lt5 = (AbstractC46195Lt5) this.A00;
                if (abstractC46195Lt5.A01) {
                    z = i != 0;
                } else if (i > 0) {
                }
                abstractC46195Lt5.A01 = z;
                break;
            case 2:
                break;
            default:
                boolean z2 = !nestedScrollView.canScrollVertically(-1);
                C41681s6 c41681s6 = (C41681s6) this.A00;
                if (c41681s6.A02 != null) {
                    c41681s6.A0S(AbstractC22360AkL.A0S(Boolean.valueOf(z2)), "updateState:MigNuxChild.setScrolledToTopState");
                    break;
                }
                break;
        }
    }
}
