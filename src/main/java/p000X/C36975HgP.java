package p000X;

import java.util.List;

/* renamed from: X.HgP, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36975HgP extends C4NQ {

    /* renamed from: $t */
    public final int f2189$t;
    public final Object A00;

    public C36975HgP(Object obj, int i) {
        this.f2189$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4NQ
    public int A00(int i) {
        switch (this.f2189$t) {
            case 2:
                return i == 0 ? 3 : 1;
            case 3:
                return ((C4K7) C273418w.A0D(((C41707JmA) this.A00).A0H)).getItemViewType(i) == 2 ? 6 : 1;
            default:
                Number number = (Number) AbstractC12100Xa.A0a((List) this.A00, i);
                if (number != null) {
                    return number.intValue();
                }
                return 1;
        }
    }
}
