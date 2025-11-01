package p000X;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;

/* renamed from: X.1vv */
/* loaded from: classes2.dex */
public final class C43641vv implements C49J {
    public int A00;
    public int A01;
    public int A02;
    public int[] A03;

    public void A00(RecyclerView recyclerView, boolean z) {
        this.A00 = 0;
        int[] iArr = this.A03;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        AbstractC882949k abstractC882949k = recyclerView.A0K;
        C4K7 c4k7 = recyclerView.A0H;
        if (c4k7 == null || abstractC882949k == null || !abstractC882949k.A0C) {
            return;
        }
        if (z) {
            if (recyclerView.A0D.A04.size() <= 0) {
                abstractC882949k.A0v(this, c4k7.getItemCount());
            }
        } else if (!recyclerView.A1P()) {
            abstractC882949k.A1b(this, recyclerView.mState, this.A01, this.A02);
        }
        int i = this.A00;
        if (i > abstractC882949k.A02) {
            abstractC882949k.A02 = i;
            abstractC882949k.A0E = z;
            recyclerView.A10.A08();
        }
    }

    @Override // p000X.C49J
    public void A7K(int i, int i2) {
        if (i2 < 0) {
            throw AnonymousClass001.A0L("Pixel distance must be non-negative");
        }
        int i3 = this.A00 * 2;
        int[] iArr = this.A03;
        if (iArr == null) {
            int[] iArr2 = new int[4];
            this.A03 = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i3 >= iArr.length) {
            int[] iArr3 = new int[i3 * 2];
            this.A03 = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        }
        int[] iArr4 = this.A03;
        iArr4[i3] = i;
        iArr4[i3 + 1] = i2;
        this.A00++;
    }
}
