package p000X;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Hre */
/* loaded from: classes8.dex */
public final class C37486Hre extends C4NQ {

    /* renamed from: $t */
    public final int f2217$t;
    public final Object A00;
    public final Object A01;

    public C37486Hre(Object obj, Object obj2, int i) {
        this.f2217$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.C4NQ
    public int A00(int i) {
        if (this.f2217$t != 0) {
            return i < ((C51539Ov3) this.A01).A01.size() ? 3 : 1;
        }
        C4K7 c4k7 = ((RecyclerView) this.A01).A0H;
        if (c4k7 == null) {
            return -1;
        }
        int itemViewType = c4k7.getItemViewType(i);
        if (Integer.valueOf(itemViewType) == null) {
            return -1;
        }
        if (itemViewType == 1) {
            return ((C36518HWv) this.A00).A02;
        }
        return 1;
    }
}
