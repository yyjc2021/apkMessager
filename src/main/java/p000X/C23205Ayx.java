package p000X;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.Ayx */
/* loaded from: classes6.dex */
public final class C23205Ayx extends AbstractC89334Eq {
    public Set A00;
    public int A01 = 0;

    @Override // p000X.AbstractC89334Eq
    public void A06(RecyclerView recyclerView, int i) {
        Set set = this.A00;
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((AbstractC89334Eq) it.next()).A06(recyclerView, i);
            }
        }
        if (i != this.A01) {
            this.A01 = i;
        }
    }

    @Override // p000X.AbstractC89334Eq
    public void A07(RecyclerView recyclerView, int i, int i2) {
        Set set = this.A00;
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((AbstractC89334Eq) it.next()).A07(recyclerView, i, i2);
            }
        }
    }
}
