package p000X;

import com.bloks.stdlib.components.bkcomponentscollection.StickyHeadersLinearLayoutManager;
import java.util.List;

/* renamed from: X.Ayb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23183Ayb extends AbstractC872343z {
    public final /* synthetic */ StickyHeadersLinearLayoutManager A00;

    public C23183Ayb(StickyHeadersLinearLayoutManager stickyHeadersLinearLayoutManager) {
        this.A00 = stickyHeadersLinearLayoutManager;
    }

    @Override // p000X.AbstractC872343z
    public void A02() {
        List list;
        C36825Hdu c36825Hdu;
        StickyHeadersLinearLayoutManager stickyHeadersLinearLayoutManager = this.A00;
        List list2 = stickyHeadersLinearLayoutManager.A05;
        list2.clear();
        AbstractC36820Hdo abstractC36820Hdo = stickyHeadersLinearLayoutManager.A04;
        int size = abstractC36820Hdo != null ? abstractC36820Hdo.A03.size() : 0;
        boolean z = true;
        for (int i = 0; i < size; i++) {
            AbstractC36820Hdo abstractC36820Hdo2 = stickyHeadersLinearLayoutManager.A04;
            if (abstractC36820Hdo2 != null && (list = abstractC36820Hdo2.A03) != null && (c36825Hdu = (C36825Hdu) list.get(i)) != null && AbstractC22871At3.A00(c36825Hdu.A01)) {
                list2.add(Integer.valueOf(i));
                if (i == stickyHeadersLinearLayoutManager.A02) {
                    z = false;
                }
            }
        }
        if (stickyHeadersLinearLayoutManager.A03 == null || !z) {
            return;
        }
        StickyHeadersLinearLayoutManager.A0J((C43591vq) null, stickyHeadersLinearLayoutManager);
    }

    @Override // p000X.AbstractC872343z
    public void A04(int i, int i2) {
        StickyHeadersLinearLayoutManager stickyHeadersLinearLayoutManager = this.A00;
        List list = stickyHeadersLinearLayoutManager.A05;
        int size = list.size();
        if (size > 0) {
            int i3 = i + i2;
            int i4 = i3 - 1;
            boolean z = false;
            if (i <= i4) {
                while (true) {
                    int iA05 = StickyHeadersLinearLayoutManager.A05(stickyHeadersLinearLayoutManager, i4);
                    if (iA05 != -1) {
                        list.remove(Integer.valueOf(iA05));
                        size--;
                        if (iA05 == stickyHeadersLinearLayoutManager.A02) {
                            z = true;
                        }
                    }
                    if (i4 == i) {
                        break;
                    } else {
                        i4--;
                    }
                }
            }
            if (stickyHeadersLinearLayoutManager.A03 != null && z) {
                StickyHeadersLinearLayoutManager.A0J((C43591vq) null, stickyHeadersLinearLayoutManager);
            }
            int iA0E = StickyHeadersLinearLayoutManager.A0E(stickyHeadersLinearLayoutManager, i3);
            if (iA0E != -1) {
                while (iA0E < size) {
                    list.set(iA0E, Integer.valueOf(-i2));
                    iA0E++;
                }
            }
        }
    }

    @Override // p000X.AbstractC872343z
    public void A05(int i, int i2) {
        List list;
        C36825Hdu c36825Hdu;
        StickyHeadersLinearLayoutManager stickyHeadersLinearLayoutManager = this.A00;
        List list2 = stickyHeadersLinearLayoutManager.A05;
        int size = list2.size();
        int iA0E = StickyHeadersLinearLayoutManager.A0E(stickyHeadersLinearLayoutManager, i);
        if (size > 0 && iA0E != -1) {
            while (iA0E < size) {
                list2.set(iA0E, Integer.valueOf(AbstractC93754aD.A06(list2, iA0E) + i2));
                iA0E++;
            }
        }
        int i3 = i2 + i;
        while (i < i3) {
            AbstractC36820Hdo abstractC36820Hdo = stickyHeadersLinearLayoutManager.A04;
            if (abstractC36820Hdo != null && (list = abstractC36820Hdo.A03) != null && (c36825Hdu = (C36825Hdu) list.get(i)) != null && AbstractC22871At3.A00(c36825Hdu.A01)) {
                int iA0E2 = StickyHeadersLinearLayoutManager.A0E(stickyHeadersLinearLayoutManager, i);
                Integer numValueOf = Integer.valueOf(i);
                if (iA0E2 != -1) {
                    list2.add(iA0E2, numValueOf);
                } else {
                    list2.add(numValueOf);
                }
            }
            i++;
        }
    }
}
