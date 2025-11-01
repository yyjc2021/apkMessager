package p000X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Az2, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23210Az2 extends AbstractC89334Eq {
    public int A00 = -1;
    public boolean A01;
    public final AbstractC36968HgI A02;
    public final C118825ig A03;
    public final HTZ A04;

    public C23210Az2(AbstractC36968HgI abstractC36968HgI, C118825ig c118825ig, HTZ htz) {
        this.A03 = c118825ig;
        this.A04 = htz;
        this.A02 = abstractC36968HgI;
    }

    public static void A00(C118825ig c118825ig, HTZ htz, int i, boolean z) {
        C36443HSz c36443HSz;
        InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(97);
        if (interfaceC44543KyPAnO != null) {
            c36443HSz = new C36443HSz();
            c36443HSz.A02(Integer.valueOf(i));
            c36443HSz.A03(Boolean.valueOf(z));
            c36443HSz.A04(c118825ig, 2);
        } else {
            interfaceC44543KyPAnO = htz.AnO(51);
            if (interfaceC44543KyPAnO == null) {
                return;
            }
            c36443HSz = new C36443HSz();
            c36443HSz.A02(Integer.valueOf(i));
            c36443HSz.A03(c118825ig);
        }
        AbstractC22353AkE.A1S(htz, c118825ig, c36443HSz, interfaceC44543KyPAnO);
    }

    @Override // p000X.AbstractC89334Eq
    public void A06(RecyclerView recyclerView, int i) {
        AbstractC882949k abstractC882949k;
        View viewA07;
        boolean z = true;
        if (i != 1) {
            if (i != 0 || (abstractC882949k = recyclerView.A0K) == null || (viewA07 = this.A02.A07(abstractC882949k)) == null) {
                return;
            }
            int iA04 = RecyclerView.A04(viewA07);
            if (iA04 == this.A00 && !this.A01) {
                return;
            }
            A00(this.A03, this.A04, iA04, this.A01);
            this.A00 = iA04;
            z = false;
        }
        this.A01 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C23210Az2 c23210Az2 = (C23210Az2) obj;
                if (this.A02 != c23210Az2.A02 || this.A04.A04 != c23210Az2.A04.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A06(this.A02) + this.A04.A04;
    }
}
