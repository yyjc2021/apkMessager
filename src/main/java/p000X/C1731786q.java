package p000X;

import com.facebook.litho.LithoView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.86q */
/* loaded from: classes5.dex */
public final class C1731786q {
    public BTN A00 = new BTN((List) null, 3, 11);
    public LithoView A01;

    private final void A00() {
        C1GB c479929i;
        LithoView lithoView = this.A01;
        if (lithoView != null) {
            BTN btn = this.A00;
            if (btn.A01) {
                C22382Aki c22382Aki = new C22382Aki(this, 46);
                C195469Jt c195469Jt = new C195469Jt();
                c195469Jt.A00 = btn;
                c195469Jt.A01 = c22382Aki;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c479929i = c195469Jt;
            } else {
                c479929i = new C479929i();
            }
            lithoView.A11(c479929i);
        }
    }

    public static final void A01(C1731786q c1731786q, String str) {
        BTN btn = c1731786q.A00;
        if (btn.A01) {
            ArrayList arrayListA0g = AbstractC12100Xa.A0g((Collection) btn.A00);
            arrayListA0g.add(str);
            if (arrayListA0g.size() > 3) {
                arrayListA0g.remove(0);
            }
            BTN btn2 = c1731786q.A00;
            c1731786q.A00 = new BTN(btn2.A01, AbstractC12100Xa.A0m(arrayListA0g), 11);
            c1731786q.A00();
        }
    }

    public final void A02(P1A p1a) {
        BTN btn = this.A00;
        boolean z = !btn.A01;
        List list = (List) btn.A00;
        C24750yX.A0G(list, 1);
        BTN btn2 = new BTN(z, list, 11);
        this.A00 = btn2;
        if (btn2.A01) {
            A01(this, p1a.toString());
        } else {
            A00();
        }
    }
}
