package p000X;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Hsh */
/* loaded from: classes8.dex */
public final class C37548Hsh extends AbstractC89334Eq {
    public AbstractC41993JtO A00;
    public AbstractC41993JtO A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;

    @Override // p000X.AbstractC89334Eq
    public void A06(RecyclerView recyclerView, int i) {
        boolean z = true;
        if (i != 1) {
            if (!this.A03 || i != 0) {
                return;
            }
            AbstractC41993JtO abstractC41993JtO = this.A02 ? this.A01 : this.A00;
            if (abstractC41993JtO != null) {
                abstractC41993JtO.A06();
            }
            z = false;
        }
        this.A03 = z;
    }

    @Override // p000X.AbstractC89334Eq
    public void A07(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        if (!this.A04) {
            i = i2;
        }
        if (i > 10) {
            z = true;
        } else if (i >= -10) {
            return;
        } else {
            z = false;
        }
        this.A02 = z;
    }
}
