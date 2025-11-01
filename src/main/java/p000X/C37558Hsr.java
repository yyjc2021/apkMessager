package p000X;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;

/* renamed from: X.Hsr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37558Hsr extends AbstractC89334Eq {
    public final /* synthetic */ float A00;
    public final /* synthetic */ C1075453g A01;
    public final /* synthetic */ C2JG A02;
    public final /* synthetic */ C2JG A03;
    public final /* synthetic */ C2JG A04;
    public final /* synthetic */ IO8 A05;

    public C37558Hsr(C1075453g c1075453g, C2JG c2jg, C2JG c2jg2, C2JG c2jg3, IO8 io8, float f) {
        this.A05 = io8;
        this.A01 = c1075453g;
        this.A00 = f;
        this.A03 = c2jg;
        this.A04 = c2jg2;
        this.A02 = c2jg3;
    }

    @Override // p000X.AbstractC89334Eq
    public void A06(RecyclerView recyclerView, int i) {
        LinearLayoutManager linearLayoutManager;
        Object objA0a;
        C24750yX.A0G(recyclerView, 0);
        if (AbstractC165627oS.A1Y(this.A03) && i == 0) {
            C2JG c2jg = this.A04;
            c2jg.A05(C43867Kmd.A00);
            AbstractC882949k abstractC882949k = recyclerView.A0K;
            if (!(abstractC882949k instanceof LinearLayoutManager) || (linearLayoutManager = (LinearLayoutManager) abstractC882949k) == null) {
                return;
            }
            int iA1r = linearLayoutManager.A1r();
            IO8 io8 = this.A05;
            JSK jsk = (JSK) AbstractC12100Xa.A0a(io8.A0H, iA1r);
            View childAt = recyclerView.getChildAt(0);
            if (jsk != null) {
                String str = jsk.A01;
                InterfaceC60216UDy interfaceC60216UDy = io8.A0I;
                Iterator<E> it = interfaceC60216UDy.iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (!C24750yX.areEqual(((C39458IpM) it.next()).A03, str)) {
                        i2++;
                    } else if (i2 >= 0 && i2 < interfaceC60216UDy.size()) {
                        C2JG c2jg2 = this.A02;
                        if (AbstractC165627oS.A08(c2jg2) != i2) {
                            c2jg2.A05(new C22397Akx(i2, 27));
                        }
                        if (!AbstractC165627oS.A1Y(c2jg) && (objA0a = AbstractC12100Xa.A0a(interfaceC60216UDy, i2)) != null) {
                            io8.A0G.invoke(Integer.valueOf(i2), objA0a);
                        }
                    }
                }
                io8.A0F.invoke(jsk.A00, Integer.valueOf(childAt != null ? childAt.getTop() : 0));
            }
        }
    }

    @Override // p000X.AbstractC89334Eq
    public void A07(RecyclerView recyclerView, int i, int i2) {
        C45441zC c45441zC;
        Float fValueOf;
        View viewA17;
        C24750yX.A0G(recyclerView, 0);
        AbstractC882949k abstractC882949k = recyclerView.A0K;
        LinearLayoutManager linearLayoutManager = abstractC882949k instanceof LinearLayoutManager ? (LinearLayoutManager) abstractC882949k : null;
        int top = 0;
        int iA1r = linearLayoutManager != null ? linearLayoutManager.A1r() : 0;
        if (iA1r >= 1) {
            c45441zC = this.A05.A05;
            fValueOf = Float.valueOf(0.0f);
        } else {
            if (linearLayoutManager != null && (viewA17 = linearLayoutManager.A17(iA1r)) != null) {
                top = viewA17.getTop();
            }
            C1075453g c1075453g = this.A01;
            c1075453g.A01(Float.valueOf(top));
            float f = this.A00;
            float f2 = f * (-0.6f);
            AbstractC42311tU.A00();
            float fA00 = 1.0f;
            if (C18N.A00(c1075453g.A00) <= f2) {
                AbstractC42311tU.A00();
                fA00 = 1.0f - ((f2 - C18N.A00(c1075453g.A00)) / (f + f2));
            }
            IO8 io8 = this.A05;
            c45441zC = io8.A05;
            fValueOf = Float.valueOf(AbstractC066207a.A01(((-fA00) * f) + io8.A00, -f, 0.0f));
        }
        c45441zC.A00(fValueOf);
    }
}
