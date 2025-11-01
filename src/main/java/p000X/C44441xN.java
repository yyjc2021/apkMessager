package p000X;

import android.view.View;
import java.util.List;

/* renamed from: X.1xN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C44441xN {
    public int A00;
    public int A01;
    public int A03;
    public int A04;
    public int A05;
    public int A07;
    public int A08;
    public boolean A0A;
    public boolean A0B = true;
    public int A02 = 0;
    public int A06 = 0;
    public List A09 = null;

    public static void A00(View view, C44441xN c44441xN) {
        int iA00;
        int iA002;
        int size = c44441xN.A09.size();
        View view2 = null;
        int i = Integer.MAX_VALUE;
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                View view3 = ((C44C) c44441xN.A09.get(i2)).A0I;
                C46R c46r = (C46R) view3.getLayoutParams();
                if (view3 != view && !c46r.A00.A08() && (iA002 = (c46r.A00() - c44441xN.A01) * c44441xN.A03) >= 0 && iA002 < i) {
                    view2 = view3;
                    if (iA002 == 0) {
                        break;
                    } else {
                        i = iA002;
                    }
                }
                i2++;
            } else if (view2 == null) {
                iA00 = -1;
            }
        }
        iA00 = ((C46R) view2.getLayoutParams()).A00();
        c44441xN.A01 = iA00;
    }

    public View A01(C43591vq c43591vq) {
        List list = this.A09;
        if (list == null) {
            View viewA00 = C43591vq.A00(c43591vq, this.A01);
            this.A01 += this.A03;
            return viewA00;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View view = ((C44C) this.A09.get(i)).A0I;
            C46R c46r = (C46R) view.getLayoutParams();
            if (!c46r.A00.A08() && this.A01 == c46r.A00()) {
                A00(view, this);
                return view;
            }
        }
        return null;
    }
}
