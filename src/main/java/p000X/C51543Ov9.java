package p000X;

import androidx.recyclerview.widget.RecyclerView;
import com.facebook.widget.hscrollrecyclerview.HScrollRecyclerView;

/* renamed from: X.Ov9 */
/* loaded from: classes10.dex */
public final class C51543Ov9 extends AbstractC89334Eq {
    public int A00 = 0;
    public int A01 = -1;
    public final /* synthetic */ HScrollRecyclerView A02;

    public C51543Ov9(HScrollRecyclerView hScrollRecyclerView) {
        this.A02 = hScrollRecyclerView;
    }

    @Override // p000X.AbstractC89334Eq
    public void A06(RecyclerView recyclerView, int i) {
        InterfaceC55556RkP interfaceC55556RkP;
        int i2;
        HScrollRecyclerView hScrollRecyclerView = this.A02;
        float f = RecyclerView.A1F;
        if (hScrollRecyclerView.A07 == 0 && hScrollRecyclerView.A0G && (interfaceC55556RkP = hScrollRecyclerView.A0E) != null) {
            this.A01 = i;
            C4O7 c4o7 = ((AbstractC882949k) hScrollRecyclerView.A0A).A06;
            if (c4o7 == null || !c4o7.A05) {
                if (i == 0 || i == 2) {
                    if (Math.abs(this.A00) > hScrollRecyclerView.A02) {
                        int i3 = hScrollRecyclerView.getLayoutDirection() == 1 ? -1 : 1;
                        int i4 = this.A00;
                        i2 = hScrollRecyclerView.A05 + ((((int) Math.abs((double) i4)) <= ((HScrollRecyclerView) interfaceC55556RkP).A02 ? 0 : 1) * i3 * (i4 > 0 ? 1 : -1));
                    } else {
                        i2 = hScrollRecyclerView.A05;
                    }
                    if (((RecyclerView) hScrollRecyclerView).A0H != null && i2 != -1) {
                        hScrollRecyclerView.A05 = i2;
                        hScrollRecyclerView.A0z(i2);
                    }
                    if (i2 != hScrollRecyclerView.A04 || 0 != hScrollRecyclerView.A03) {
                        hScrollRecyclerView.A04 = i2;
                        hScrollRecyclerView.A03 = 0;
                    }
                    this.A00 = 0;
                }
            }
        }
    }

    @Override // p000X.AbstractC89334Eq
    public void A07(RecyclerView recyclerView, int i, int i2) {
        HScrollRecyclerView hScrollRecyclerView = this.A02;
        float f = RecyclerView.A1F;
        AbstractC89334Eq abstractC89334Eq = hScrollRecyclerView.A0C;
        if (abstractC89334Eq != null) {
            abstractC89334Eq.A07(recyclerView, i, i2);
        }
        int i3 = this.A01;
        if (i3 == 1 || i3 == -1) {
            this.A00 += i;
        }
    }
}
