package p000X;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Hss */
/* loaded from: classes8.dex */
public final class C37559Hss extends AbstractC89334Eq {
    public final /* synthetic */ float A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ int A03;
    public final /* synthetic */ int A04;
    public final /* synthetic */ int A05;
    public final /* synthetic */ C2JG A06;
    public final /* synthetic */ C2JG A07;
    public final /* synthetic */ C120855mo A08;
    public final /* synthetic */ IM8 A09;
    public final /* synthetic */ List A0A;
    public final /* synthetic */ List A0B;

    public C37559Hss(C2JG c2jg, C2JG c2jg2, C120855mo c120855mo, IM8 im8, List list, List list2, float f, int i, int i2, int i3, int i4, int i5) {
        this.A09 = im8;
        this.A08 = c120855mo;
        this.A06 = c2jg;
        this.A07 = c2jg2;
        this.A00 = f;
        this.A05 = i;
        this.A02 = i2;
        this.A01 = i3;
        this.A04 = i4;
        this.A03 = i5;
        this.A0B = list;
        this.A0A = list2;
    }

    @Override // p000X.AbstractC89334Eq
    public void A06(RecyclerView recyclerView, int i) {
        AbstractC36968HgI abstractC36968HgI;
        View viewA07;
        int iA04;
        C24750yX.A0G(recyclerView, 0);
        IM8 im8 = this.A09;
        AbstractC22353AkE.A1V(im8.A02, i);
        C873844v c873844v = this.A08.A00;
        if (c873844v == null || (abstractC36968HgI = c873844v.A00) == null || (viewA07 = abstractC36968HgI.A07(recyclerView.A0K)) == null || recyclerView.A0K == null || (iA04 = AbstractC882949k.A04(viewA07)) < 0) {
            return;
        }
        List list = im8.A00;
        if (iA04 < list.size()) {
            im8.A01.invoke(list.get(iA04));
            AbstractC22353AkE.A1N(this.A06, iA04);
        }
    }

    @Override // p000X.AbstractC89334Eq
    public void A07(RecyclerView recyclerView, int i, int i2) {
        C24750yX.A0G(recyclerView, 0);
        AbstractC882949k abstractC882949k = recyclerView.A0K;
        C24750yX.A0K(abstractC882949k, AbstractC93724aA.A00(429));
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) abstractC882949k;
        int iA1r = linearLayoutManager.A1r();
        int iA1t = linearLayoutManager.A1t();
        C2JG c2jg = this.A06;
        int iA08 = AbstractC165627oS.A08(c2jg);
        C066307b c066307bA1J = AbstractC16250gj.A1J(this.A09.A00);
        float f = this.A00;
        int i3 = this.A05;
        int i4 = this.A02;
        int i5 = this.A01;
        int i6 = this.A04;
        int i7 = this.A03;
        List list = this.A0B;
        List list2 = this.A0A;
        Iterator it = c066307bA1J.iterator();
        int i8 = Integer.MAX_VALUE;
        while (it.hasNext()) {
            int iA03 = AbstractC22352AkD.A03(it);
            if (iA1r > iA03 || iA03 > iA1t) {
                AbstractC22354AkF.A1M((C45441zC) list.get(iA03), 1.0f);
                AbstractC22354AkF.A1M((C45441zC) list2.get(iA03), 0.0f);
            } else {
                View childAt = recyclerView.getChildAt(iA03 - iA1r);
                if (childAt != null) {
                    int iA0D = AbstractC36435HSq.A0D(AbstractC36435HSq.A0M(recyclerView), childAt.getLeft() + AbstractC36435HSq.A0M(childAt));
                    float f2 = f - 1.0f;
                    float f3 = f - ((iA0D / (((((i3 / 2) + (i4 / 2)) + i5) + i6) + i7)) * f2);
                    if (f3 < 1.0f) {
                        f3 = 1.0f;
                    }
                    AbstractC22354AkF.A1M((C45441zC) list.get(iA03), f3);
                    AbstractC22354AkF.A1M((C45441zC) list2.get(iA03), (f3 - 1.0f) / f2);
                    if (iA0D < i8) {
                        i8 = iA0D;
                        iA08 = iA03;
                    }
                }
            }
        }
        if (iA08 != AbstractC165627oS.A08(c2jg)) {
            AbstractC22353AkE.A1N(c2jg, iA08);
        }
        this.A07.A05(C43965KoI.A00);
    }
}
