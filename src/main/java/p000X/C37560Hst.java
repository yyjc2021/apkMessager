package p000X;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Hst */
/* loaded from: classes8.dex */
public final class C37560Hst extends AbstractC89334Eq {
    public AbstractC882949k A00;
    public C45251ym A01;
    public J8E A02;
    public J38 A03;
    public Integer A04;
    public final AnonymousClass476 A05;
    public final C37521HsG A06;

    public C37560Hst(AnonymousClass476 anonymousClass476, C37521HsG c37521HsG) {
        C18P.A1I(anonymousClass476, c37521HsG);
        this.A05 = anonymousClass476;
        this.A06 = c37521HsG;
    }

    public static final void A00(Context context, View view, J8E j8e, C37560Hst c37560Hst) {
        A01(view, c37560Hst);
        C38754IXr c38754IXr = new C38754IXr(AbstractC22352AkD.A0L(context), null, j8e.A01, null, 54);
        c37560Hst.A02 = c38754IXr;
        JXF jxf = c37560Hst.A06.A00;
        if (jxf != null) {
            JU9 ju9A00 = jxf.A00();
            c38754IXr.A01(AbstractC41815Jo8.A01(c38754IXr, ju9A00, ju9A00.A02));
        }
    }

    public static final void A01(View view, C37560Hst c37560Hst) {
        C38754IXr c38754IXr;
        J8E j8e = c37560Hst.A02;
        if ((j8e instanceof C38754IXr) && (c38754IXr = (C38754IXr) j8e) != null && (view instanceof C65182xJ)) {
            c38754IXr.A02((C65182xJ) view);
        }
    }

    public static final void A02(C37560Hst c37560Hst, Integer num, Function1 function1) {
        J8E j8e;
        if (num != null) {
            int iIntValue = num.intValue();
            C37521HsG c37521HsG = c37560Hst.A06;
            C2IO.A02(null);
            j8e = (J8E) AbstractC12100Xa.A0a(c37521HsG.A01, C37521HsG.A00(c37521HsG, iIntValue, iIntValue));
        } else {
            j8e = null;
        }
        if (C24750yX.areEqual(c37560Hst.A04, num)) {
            if (j8e == null) {
                return;
            }
            C4Ln c4Ln = j8e.A01;
            J8E j8e2 = c37560Hst.A02;
            if (c4Ln == (j8e2 != null ? j8e2.A01 : null)) {
                return;
            }
        }
        function1.invoke(j8e);
    }

    public static final boolean A03(View view, C37560Hst c37560Hst) {
        C65182xJ c65182xJ;
        J8E j8e = c37560Hst.A02;
        C38754IXr c38754IXr = j8e instanceof C38754IXr ? (C38754IXr) j8e : null;
        if (c38754IXr == null || !(view instanceof C65182xJ) || (c65182xJ = (C65182xJ) view) == null) {
            return false;
        }
        JXF jxf = c37560Hst.A06.A00;
        if (jxf != null) {
            c38754IXr.A03(c65182xJ, jxf.A00());
        }
        return true;
    }

    @Override // p000X.AbstractC89334Eq
    public void A07(RecyclerView recyclerView, int i, int i2) {
        Integer num;
        C45251ym c45251ym;
        View view;
        View view2;
        int i3;
        View viewA17;
        int top;
        int bottom;
        View view3;
        C24750yX.A0G(recyclerView, 0);
        C45251ym c45251ym2 = this.A01;
        if (c45251ym2 == null) {
            throw AnonymousClass001.A0P(C18M.A00(146));
        }
        View view4 = c45251ym2.A00;
        if (view4 == null) {
            throw AnonymousClass001.A0P(C18M.A00(305));
        }
        AbstractC882949k abstractC882949k = this.A00;
        if (abstractC882949k == null) {
            throw AnonymousClass001.A0P(C18M.A00(290));
        }
        AnonymousClass476 anonymousClass476 = this.A05;
        int iAUL = anonymousClass476.AUL();
        if (iAUL != -1) {
            J38 j38 = null;
            for (J38 j382 = this.A03; j382 != null && j382.A00 <= iAUL; j382 = j382.A01) {
                j38 = j382;
            }
            A02(this, j38 != null ? Integer.valueOf(j38.A00) : null, new C29972E3n(33, view4, recyclerView, this));
            if (j38 == null) {
                C45251ym c45251ym3 = this.A01;
                if (c45251ym3 != null && (view3 = c45251ym3.A00) != null) {
                    view3.setVisibility(8);
                }
                A01(view4, this);
                return;
            }
            int i4 = j38.A00;
            View viewA172 = abstractC882949k.A17(i4);
            if (viewA172 == null || viewA172.getTop() < recyclerView.getTop() - recyclerView.getPaddingTop()) {
                View view5 = c45251ym2.A00;
                if ((view5 == null || view5.getVisibility() != 8) && (num = this.A04) != null && i4 == num.intValue()) {
                    c45251ym = this.A01;
                    if (c45251ym != null && (view = c45251ym.A00) != null) {
                        view.setVisibility(0);
                    }
                    this.A04 = Integer.valueOf(i4);
                } else if (A03(view4, this)) {
                    c45251ym2.A0B(recyclerView.getWidth());
                    c45251ym2.A0A();
                    c45251ym = this.A01;
                    if (c45251ym != null) {
                        view.setVisibility(0);
                    }
                    this.A04 = Integer.valueOf(i4);
                } else {
                    C45251ym c45251ym4 = this.A01;
                    if (c45251ym4 != null && (view2 = c45251ym4.A00) != null) {
                        view2.setVisibility(8);
                    }
                    this.A04 = Integer.valueOf(i4);
                }
            }
            View view6 = c45251ym2.A00;
            if (view6 == null || view6.getVisibility() != 8) {
                J38 j383 = j38.A01;
                view4.setTranslationY((j383 == null || anonymousClass476.AUP() < (i3 = j383.A00) || (viewA17 = abstractC882949k.A17(i3)) == null || (top = viewA17.getTop() - recyclerView.getPaddingTop()) >= (bottom = view4.getBottom())) ? 0.0f : top - bottom);
            }
        }
    }
}
