package p000X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hsq */
/* loaded from: classes8.dex */
public final class C37557Hsq extends AbstractC89334Eq {

    /* renamed from: $t */
    public final int f2220$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C37557Hsq(int i, Object obj, Object obj2, Object obj3) {
        this.f2220$t = i;
        this.A02 = obj3;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.AbstractC89334Eq
    public void A06(RecyclerView recyclerView, int i) {
        AbstractC36968HgI abstractC36968HgI;
        View viewA07;
        int iA04;
        AbstractC36968HgI abstractC36968HgI2;
        View viewA072;
        int iA042;
        Function0 function0;
        LinearLayoutManager linearLayoutManager;
        Function1 function1;
        switch (this.f2220$t) {
            case 0:
                if (i == 0) {
                    recyclerView.announceForAccessibility(((TextView) this.A01).getText());
                    break;
                }
                break;
            case 1:
                C24750yX.A0G(recyclerView, 0);
                IN9 in9 = (IN9) this.A02;
                Function0 function02 = in9.A03;
                if (function02 != null) {
                    function02.invoke();
                }
                C873844v c873844v = ((C120855mo) this.A01).A00;
                if (c873844v != null && (abstractC36968HgI = c873844v.A00) != null && (viewA07 = abstractC36968HgI.A07(recyclerView.A0K)) != null && recyclerView.A0K != null && (iA04 = AbstractC882949k.A04(viewA07)) >= 0 && iA04 < in9.A02.size()) {
                    AbstractC22353AkE.A1N((C2JG) this.A00, iA04);
                    break;
                }
                break;
            case 2:
                C24750yX.A0G(recyclerView, 0);
                if (i == 0) {
                    ((C38561IQc) this.A02).A03.invoke(C42784KLh.A00);
                }
                C873844v c873844v2 = ((C120855mo) this.A01).A00;
                if (c873844v2 != null && (abstractC36968HgI2 = c873844v2.A00) != null && (viewA072 = abstractC36968HgI2.A07(recyclerView.A0K)) != null && recyclerView.A0K != null && (iA042 = AbstractC882949k.A04(viewA072)) >= 0) {
                    C38561IQc c38561IQc = (C38561IQc) this.A02;
                    if (iA042 < c38561IQc.A02.size()) {
                        C2JG c2jg = (C2JG) this.A00;
                        Integer numValueOf = Integer.valueOf(iA042);
                        c2jg.A03(numValueOf);
                        c38561IQc.A05.invoke(numValueOf);
                        break;
                    }
                }
                break;
            default:
                C24750yX.A0G(recyclerView, 0);
                if (i != 0) {
                    if (i == 1 && (function0 = ((C38494INn) this.A02).A05) != null) {
                        function0.invoke();
                        break;
                    }
                } else if (AbstractC165627oS.A1Y((C2JG) this.A00)) {
                    AbstractC882949k abstractC882949k = recyclerView.A0K;
                    if ((abstractC882949k instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) abstractC882949k) != null) {
                        C38494INn c38494INn = (C38494INn) this.A02;
                        C37562Hsv c37562Hsv = (C37562Hsv) this.A01;
                        int iA1q = linearLayoutManager.A1q();
                        if (iA1q != -1 && iA1q != c38494INn.A00 && (function1 = c38494INn.A07) != null) {
                            int i2 = c37562Hsv.A00;
                            int i3 = c37562Hsv.A01;
                            C40324J9t c40324J9t = new C40324J9t();
                            c40324J9t.A00 = iA1q;
                            c40324J9t.A01 = i2;
                            c40324J9t.A02 = i3;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            function1.invoke(c40324J9t);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // p000X.AbstractC89334Eq
    public void A07(RecyclerView recyclerView, int i, int i2) {
        if (this.f2220$t == 0) {
            C39312Imk c39312Imk = (C39312Imk) this.A00;
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) c39312Imk.A02.A0K;
            int iA1r = i < 0 ? linearLayoutManager.A1r() : linearLayoutManager.A1t();
            C37511Hs6 c37511Hs6 = (C37511Hs6) this.A02;
            c39312Imk.A07 = c37511Hs6.A0K(iA1r);
            ((TextView) this.A01).setText(c37511Hs6.A0K(iA1r).A02(c37511Hs6.A01));
        }
    }
}
