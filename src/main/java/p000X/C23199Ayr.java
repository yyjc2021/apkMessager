package p000X;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Ayr */
/* loaded from: classes6.dex */
public final class C23199Ayr extends AbstractC89334Eq {
    public C26920Clj A00;

    @Override // p000X.AbstractC89334Eq
    public void A06(RecyclerView recyclerView, int i) {
        boolean z = false;
        C24750yX.A0G(recyclerView, 0);
        boolean zA1Z = AbstractC22354AkF.A1Z(recyclerView);
        C26920Clj c26920Clj = this.A00;
        if (zA1Z) {
            if (c26920Clj == null) {
                return;
            }
        } else if (c26920Clj == null) {
            return;
        } else {
            z = true;
        }
        if (c26920Clj.A00 != z) {
            c26920Clj.A00 = z;
        }
    }
}
