package p000X;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.71a */
/* loaded from: classes4.dex */
public final class C1510271a extends AbstractC89334Eq {
    public final InterfaceC163927lI A00;

    public C1510271a(InterfaceC163927lI interfaceC163927lI) {
        this.A00 = interfaceC163927lI;
    }

    @Override // p000X.AbstractC89334Eq
    public void A06(RecyclerView recyclerView, int i) {
        C24750yX.A0G(recyclerView, 0);
        boolean zCanScrollVertically = recyclerView.canScrollVertically(-1);
        InterfaceC163927lI interfaceC163927lI = this.A00;
        if (zCanScrollVertically) {
            interfaceC163927lI.AFb();
        } else {
            interfaceC163927lI.D0M();
        }
    }
}
