package p000X;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Oqh, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51328Oqh {
    public C51329Oqi A00;
    public C51329Oqi A01;
    public Float A02;
    public Integer A03;

    private int A00(View view, AbstractC44221ww abstractC44221ww) {
        Integer num = this.A03;
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return abstractC44221ww.A0B(view);
        }
        if (iIntValue == 1) {
            return abstractC44221ww.A0B(view) + (abstractC44221ww.A09(view) / 2);
        }
        if (iIntValue == 2) {
            return abstractC44221ww.A08(view);
        }
        throw AbstractC10760Rg.A04("Invalid gravity :", QAQ.A00(num));
    }

    private int A01(AbstractC44221ww abstractC44221ww, AbstractC882949k abstractC882949k) {
        Integer num = this.A03;
        int iIntValue = num.intValue();
        int iA06 = 0;
        if (iIntValue == 0) {
            Float f = this.A02;
            RecyclerView recyclerView = abstractC882949k.A07;
            if (recyclerView == null || !recyclerView.A0U) {
                return 0;
            }
            return abstractC44221ww.A06() + Math.round(f.floatValue());
        }
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                throw AbstractC10760Rg.A04("Invalid gravity :", QAQ.A00(num));
            }
            RecyclerView recyclerView2 = abstractC882949k.A07;
            return (recyclerView2 == null || !recyclerView2.A0U) ? abstractC44221ww.A01() : abstractC44221ww.A03();
        }
        RecyclerView recyclerView3 = abstractC882949k.A07;
        if (recyclerView3 != null && recyclerView3.A0U) {
            iA06 = abstractC44221ww.A06();
        }
        return iA06 + (abstractC44221ww.A07() / 2);
    }

    public View A02(AbstractC882949k abstractC882949k) {
        C51329Oqi c51329Oqi;
        if (abstractC882949k.A1n()) {
            c51329Oqi = this.A00;
            if (c51329Oqi == null || c51329Oqi.A01 != abstractC882949k) {
                c51329Oqi = new C51329Oqi(new C2Sl(abstractC882949k), abstractC882949k);
                this.A00 = c51329Oqi;
            }
        } else {
            c51329Oqi = this.A01;
            if (c51329Oqi == null || c51329Oqi.A01 != abstractC882949k) {
                c51329Oqi = new C51329Oqi(new C44231wx(abstractC882949k), abstractC882949k);
                this.A01 = c51329Oqi;
            }
        }
        AbstractC44221ww abstractC44221ww = c51329Oqi.A00;
        int iA0V = abstractC882949k.A0V();
        View view = null;
        if (iA0V != 0) {
            if (this.A03 == C0RG.A01 && (abstractC882949k instanceof LinearLayoutManager)) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) abstractC882949k;
                if (linearLayoutManager.A1q() != 0) {
                    iA0V = linearLayoutManager.A1s() == abstractC882949k.A0W() + (-1) ? abstractC882949k.A0V() - 1 : 0;
                }
                return abstractC882949k.A0g(iA0V);
            }
            int iA01 = A01(abstractC44221ww, abstractC882949k);
            int i = Integer.MAX_VALUE;
            while (iA0V < iA0V) {
                View viewA0g = abstractC882949k.A0g(iA0V);
                int iA0D = AbstractC36435HSq.A0D(A00(viewA0g, abstractC44221ww), iA01);
                if (iA0D < i) {
                    view = viewA0g;
                    i = iA0D;
                }
                iA0V++;
            }
        }
        return view;
    }

    public int[] A03(View view, AbstractC882949k abstractC882949k) {
        int[] iArrA1Z = AbstractC36435HSq.A1Z();
        if (abstractC882949k.A1n()) {
            C51329Oqi c51329Oqi = this.A00;
            if (c51329Oqi == null || c51329Oqi.A01 != abstractC882949k) {
                c51329Oqi = new C51329Oqi(new C2Sl(abstractC882949k), abstractC882949k);
                this.A00 = c51329Oqi;
            }
            AbstractC44221ww abstractC44221ww = c51329Oqi.A00;
            iArrA1Z[0] = A00(view, abstractC44221ww) - A01(abstractC44221ww, abstractC882949k);
        } else {
            iArrA1Z[0] = 0;
        }
        if (!abstractC882949k.A1o()) {
            iArrA1Z[1] = 0;
            return iArrA1Z;
        }
        C51329Oqi c51329Oqi2 = this.A01;
        if (c51329Oqi2 == null || c51329Oqi2.A01 != abstractC882949k) {
            c51329Oqi2 = new C51329Oqi(new C44231wx(abstractC882949k), abstractC882949k);
            this.A01 = c51329Oqi2;
        }
        AbstractC44221ww abstractC44221ww2 = c51329Oqi2.A00;
        iArrA1Z[1] = A00(view, abstractC44221ww2) - A01(abstractC44221ww2, abstractC882949k);
        return iArrA1Z;
    }
}
