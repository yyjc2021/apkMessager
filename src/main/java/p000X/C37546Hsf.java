package p000X;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Hsf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37546Hsf extends AbstractC89334Eq {
    public AbstractC38751IXo A00;

    @Override // p000X.AbstractC89334Eq
    public void A07(RecyclerView recyclerView, int i, int i2) {
        AbstractC38751IXo abstractC38751IXo = this.A00;
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) abstractC38751IXo.A02;
        int iA1r = linearLayoutManager.A1r();
        int iA1t = linearLayoutManager.A1t();
        if (iA1r == -1 || iA1t == -1) {
            return;
        }
        C38753IXq c38753IXq = (C38753IXq) abstractC38751IXo.A05;
        int i3 = (iA1t - iA1r) + 1;
        if (c38753IXq instanceof C38752IXp) {
            return;
        }
        if (iA1r < 0 || iA1r >= ((AbstractC40134J1y) c38753IXq).A00.A03()) {
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0D(iA1r, " is not a valid value for the first visible item position."));
        }
        if (i3 < 0 || i3 > ((AbstractC40134J1y) c38753IXq).A00.A03()) {
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0D(i3, " is not a valid value for the item count."));
        }
        if (c38753IXq.A00 == iA1r && c38753IXq.A01 == i3) {
            return;
        }
        c38753IXq.A00 = iA1r;
        c38753IXq.A01 = i3;
        int i4 = i3 * 2;
        int i5 = i4 / 2;
        int iA0F = AbstractC36435HSq.A0F(iA1r, i5, 0);
        ((AbstractC40134J1y) c38753IXq).A00.A06(iA0F, (Math.min((iA1r + (i3 - 1)) + (i4 - i5), ((AbstractC40134J1y) c38753IXq).A00.A03() - 1) - iA0F) + 1, 2);
    }
}
