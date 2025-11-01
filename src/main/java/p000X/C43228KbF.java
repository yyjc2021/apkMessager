package p000X;

import android.view.View;
import com.facebook.common.callercontext.CallerContext;
import kotlin.jvm.functions.Function0;

/* renamed from: X.KbF, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43228KbF implements C0RO, Function0 {

    /* renamed from: $t */
    public final int f2471$t;
    public final Object A00;

    public C43228KbF(Object obj, int i) {
        this.f2471$t = i;
        this.A00 = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f2471$t) {
            case 0:
                ((Runnable) this.A00).run();
                return C0Es.A00;
            case 1:
                C42041JuR c42041JuR = ((C42349K4c) this.A00).A11;
                c42041JuR.A0g();
                if (C42041JuR.A02(c42041JuR) != null) {
                    c42041JuR.A0Q.A00.A00();
                }
                return C0Es.A00;
            case 2:
                ((C42349K4c) this.A00).A1N = null;
                return C0Es.A00;
            case 3:
                C42349K4c c42349K4c = (C42349K4c) ((HXI) this.A00).A00;
                CallerContext callerContext = C42349K4c.A1j;
                c42349K4c.A1N = null;
                return C0Es.A00;
            case 4:
                C30607EVz c30607EVz = (C30607EVz) this.A00;
                View view = c30607EVz.mView;
                if (view == null) {
                    return null;
                }
                AbstractC49542Gf.A04(view, 1);
                View view2 = c30607EVz.A05;
                if (view2 != null) {
                    AbstractC49542Gf.A06(view2, 500L);
                    return null;
                }
                AbstractC49542Gf.A05(view, 500L);
                return null;
            case 5:
                return new InterfaceC44357KvK[((InterfaceC17500kW[]) this.A00).length];
            default:
                return new Object[((InterfaceC17500kW[]) this.A00).length];
        }
    }
}
