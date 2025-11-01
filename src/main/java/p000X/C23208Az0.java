package p000X;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Az0, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23208Az0 extends AbstractC89334Eq {
    public final C118825ig A00;
    public final HTZ A01;
    public final InterfaceC44543KyP A02;

    public C23208Az0(C118825ig c118825ig, HTZ htz, InterfaceC44543KyP interfaceC44543KyP) {
        this.A01 = htz;
        this.A02 = interfaceC44543KyP;
        this.A00 = c118825ig;
    }

    @Override // p000X.AbstractC89334Eq
    public void A07(RecyclerView recyclerView, int i, int i2) {
        HTZ htz = this.A01;
        int i3 = htz.getInt(53, 0);
        if (i3 != 0) {
            String str = recyclerView.canScrollVertically(i3) ? "can_scroll" : "cannot_scroll";
            C36443HSz c36443HSz = new C36443HSz();
            c36443HSz.A04(str, 0);
            C118825ig c118825ig = this.A00;
            c36443HSz.A03(c118825ig);
            AbstractC36766Hcw.A01(htz, c118825ig, c36443HSz.A01(), this.A02);
        }
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C23208Az0) {
                C23208Az0 c23208Az0 = (C23208Az0) obj;
                if (c23208Az0.A02 != this.A02 || c23208Az0.A01.getInt(53, 0) != this.A01.getInt(53, 0)) {
                }
            }
            return false;
        }
        return true;
    }
}
