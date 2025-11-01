package p000X;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* renamed from: X.6qS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C145336qS extends AbstractC89334Eq {
    public int A01 = 0;
    public ArrayList A00 = null;

    @Override // p000X.AbstractC89334Eq
    public void A06(RecyclerView recyclerView, int i) {
        ArrayList arrayList = this.A00;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((AbstractC89334Eq) this.A00.get(i2)).A06(recyclerView, i);
            }
        }
        if (i != this.A01) {
            this.A01 = i;
        }
    }

    @Override // p000X.AbstractC89334Eq
    public void A07(RecyclerView recyclerView, int i, int i2) {
        ArrayList arrayList = this.A00;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((AbstractC89334Eq) this.A00.get(i3)).A07(recyclerView, i, i2);
            }
        }
    }
}
