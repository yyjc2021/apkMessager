package p000X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: X.HeO, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36853HeO {
    public Rect A00;
    public View A01;
    public boolean A02;
    public final ViewGroup A03;
    public final C36832He1 A04;

    public C36853HeO(ViewGroup viewGroup, C36832He1 c36832He1) {
        C24750yX.A0G(viewGroup, 1);
        C24750yX.A0G(c36832He1, 2);
        this.A03 = viewGroup;
        this.A04 = c36832He1;
    }

    public static final void A00(ViewGroup viewGroup, C36853HeO c36853HeO) {
        Object objA0S;
        ViewGroup viewGroup2;
        boolean z = viewGroup instanceof AbstractC65272xU;
        int iA0R = z ? ((AbstractC65272xU) viewGroup).A0R() : viewGroup.getChildCount();
        int i = 0;
        while (c36853HeO.A01 == null && i < iA0R) {
            int i2 = i + 1;
            if (z) {
                try {
                    objA0S = ((AbstractC65272xU) viewGroup).A0S(i);
                } catch (IllegalArgumentException unused) {
                    objA0S = null;
                }
            } else {
                objA0S = viewGroup.getChildAt(i);
            }
            if (objA0S instanceof C50372Jt) {
                C50372Jt c50372Jt = (C50372Jt) objA0S;
                Object obj = c50372Jt.A04;
                if (c50372Jt.A01.A07.A0M() == c36853HeO.A04.A06 && (obj instanceof View)) {
                    c36853HeO.A01 = (View) obj;
                    return;
                } else if (obj instanceof ViewGroup) {
                    viewGroup2 = (ViewGroup) obj;
                    A00(viewGroup2, c36853HeO);
                }
            } else if (objA0S instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) objA0S;
                A00(viewGroup2, c36853HeO);
            }
            i = i2;
        }
    }
}
