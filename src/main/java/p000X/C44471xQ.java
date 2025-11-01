package p000X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.litho.ComponentsSystrace;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.1xQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C44471xQ implements C49O, C4A9 {
    public final C44291x3 A00;
    public final boolean A01;

    public C44471xQ(C44291x3 c44291x3, boolean z) {
        this.A00 = c44291x3;
        this.A01 = z;
    }

    @Override // p000X.C49O
    public void AET(C3AL c3al) {
        this.A00.A00 = c3al.A00;
    }

    @Override // p000X.C49O
    public void ANU(int i) {
        boolean z = this.A01;
        C44291x3 c44291x3 = this.A00;
        if (!z) {
            c44291x3.A0S(i);
            return;
        }
        if (AnonymousClass050.isEndToEndTestRun) {
            C44291x3.A0I(c44291x3);
        }
        if (AbstractC45071yS.A00) {
            c44291x3.hashCode();
        }
        C140486hj c140486hj = new C140486hj(i);
        synchronized (c44291x3) {
            c44291x3.A1D = true;
            List list = c44291x3.A0i;
            int size = list.size();
            if (i < 0 || i >= size) {
                C1x4.A02(null, "removeItemAtAsync", size, i, false);
            }
            list.remove(i);
            C44291x3.A0F(c140486hj, c44291x3);
        }
    }

    @Override // p000X.C49O
    public void ANe(int i, int i2) {
        boolean z = this.A01;
        C44291x3 c44291x3 = this.A00;
        if (!z) {
            c44291x3.A0V(i, i2);
            return;
        }
        if (AnonymousClass050.isEndToEndTestRun) {
            C44291x3.A0I(c44291x3);
        }
        if (c44291x3.A0p) {
            C44291x3.A0N(c44291x3, i2);
        }
        if (AbstractC45071yS.A00) {
            c44291x3.hashCode();
        }
        C140466hh c140466hh = new C140466hh(i, i2);
        synchronized (c44291x3) {
            c44291x3.A1D = true;
            for (int i3 = 0; i3 < i2; i3++) {
                List list = c44291x3.A0i;
                int size = list.size();
                if (i < 0 || i >= size) {
                    C1x4.A02(null, "removeRangeAtAsync", size, i, false);
                }
                list.remove(i);
            }
            C44291x3.A0F(c140466hh, c44291x3);
        }
    }

    @Override // p000X.C4A9
    public void AO1() {
        this.A00.AO1();
    }

    @Override // p000X.C4A9
    public int AeX(int i) {
        return this.A00.AeX(i);
    }

    @Override // p000X.C49O
    public void BUG(C4Ln c4Ln, int i) {
        boolean z = this.A01;
        C44291x3 c44291x3 = this.A00;
        if (!z) {
            c44291x3.A0Z(c4Ln, i);
            return;
        }
        C24750yX.A0G(c4Ln, 1);
        if (AnonymousClass050.isEndToEndTestRun) {
            C44291x3.A0I(c44291x3);
        }
        if (c44291x3.A0p) {
            C44291x3.A0H(c44291x3);
        }
        if (AbstractC45071yS.A00) {
            c44291x3.hashCode();
            c4Ln.getName();
        }
        C51612Qg c51612QgA05 = C44291x3.A05(c44291x3, c4Ln);
        synchronized (c51612QgA05) {
            c51612QgA05.A08 = false;
        }
        C140446hf c140446hf = new C140446hf(c51612QgA05, i);
        synchronized (c44291x3) {
            c44291x3.A1D = true;
            List list = c44291x3.A0i;
            int size = list.size();
            if (i < 0 || i > size) {
                C1x4.A02(c4Ln, "insertItemAtAsync", size, i, true);
            }
            list.add(i, c140446hf.A01);
            C44291x3.A0E(c140446hf, c44291x3);
        }
    }

    @Override // p000X.C49O
    public void BUJ(List list, int i, int i2) {
        boolean z = this.A01;
        C44291x3 c44291x3 = this.A00;
        if (!z) {
            C24750yX.A0G(list, 1);
            AbstractC42311tU.A00();
            if (c44291x3.A0p) {
                C44291x3.A0H(c44291x3);
            }
            if (AbstractC45071yS.A00) {
                int size = list.size();
                String[] strArr = new String[size];
                for (int i3 = 0; i3 < size; i3++) {
                    strArr[i3] = ((C4Ln) list.get(i3)).getName();
                }
                c44291x3.hashCode();
                list.size();
                C24750yX.A0C(Arrays.toString(strArr));
            }
            synchronized (c44291x3) {
                int size2 = list.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    C4Ln c4Ln = (C4Ln) list.get(i4);
                    C51612Qg c51612QgA05 = C44291x3.A05(c44291x3, c4Ln);
                    if (c44291x3.A1D) {
                        throw AnonymousClass001.A0T("Trying to do a sync insert when using asynchronous mutations!");
                    }
                    c44291x3.A0g.add(i + i4, c51612QgA05);
                    c44291x3.A0Y.A00(c4Ln);
                }
            }
            c44291x3.A0P.A01.A02(i, list.size());
            C1xM c1xM = c44291x3.A0Z;
            list.size();
            boolean zA05 = c1xM.A05(i, c44291x3.A04);
            C44291x3.A0O(c44291x3, i, zA05);
            c1xM.A03(zA05);
            return;
        }
        C24750yX.A0G(list, 1);
        if (AnonymousClass050.isEndToEndTestRun) {
            C44291x3.A0I(c44291x3);
        }
        if (c44291x3.A0p) {
            C44291x3.A0H(c44291x3);
        }
        if (AbstractC45071yS.A00) {
            int size3 = list.size();
            String[] strArr2 = new String[size3];
            for (int i5 = 0; i5 < size3; i5++) {
                C4Ln c4Ln2 = (C4Ln) list.get(i5);
                strArr2[i5] = c4Ln2 != null ? c4Ln2.getName() : null;
            }
            c44291x3.hashCode();
            list.size();
            C24750yX.A0C(Arrays.toString(strArr2));
        }
        synchronized (c44291x3) {
            c44291x3.A1D = true;
            int size4 = list.size();
            for (int i6 = 0; i6 < size4; i6++) {
                C4Ln c4Ln3 = (C4Ln) list.get(i6);
                List list2 = c44291x3.A0i;
                int size5 = list2.size();
                int i7 = i + i6;
                if (i7 < 0 || i7 > size5) {
                    C1x4.A02(c4Ln3, "insertRangeAtAsync", size5, i7, true);
                }
                if (c4Ln3 == null) {
                    throw C18N.A0j();
                }
                int i8 = i + i6;
                C51612Qg c51612QgA052 = C44291x3.A05(c44291x3, c4Ln3);
                synchronized (c51612QgA052) {
                    try {
                        c51612QgA052.A08 = false;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                C140446hf c140446hf = new C140446hf(c51612QgA052, i8);
                list2.add(i + i6, c140446hf.A01);
                C44291x3.A0E(c140446hf, c44291x3);
            }
        }
    }

    @Override // p000X.C4A9
    public boolean BWB() {
        return this.A00.A0q;
    }

    @Override // p000X.C4A9
    public boolean BZ4() {
        return this.A00.A0r;
    }

    @Override // p000X.C4A9
    public void Bjr(C89744Gn c89744Gn, C44301x5 c44301x5, int i, int i2) {
        this.A00.Bjr(c89744Gn, c44301x5, i, i2);
    }

    @Override // p000X.C4A9
    public /* bridge */ /* synthetic */ void Bka(ViewGroup viewGroup) {
        this.A00.Bka((RecyclerView) viewGroup);
    }

    @Override // p000X.C49O
    public void Bkb(int i, int i2) {
        boolean z = this.A01;
        C44291x3 c44291x3 = this.A00;
        if (z) {
            c44291x3.A0U(i, i2);
        } else {
            c44291x3.A0T(i, i2);
        }
    }

    @Override // p000X.C49O
    public void Blj(InterfaceC90624Kt interfaceC90624Kt, boolean z) {
        boolean z2 = this.A01;
        C44291x3 c44291x3 = this.A00;
        if (!z2) {
            c44291x3.A0Y(interfaceC90624Kt, z);
            return;
        }
        boolean zBc3 = ComponentsSystrace.A00.Bc3();
        if (zBc3) {
            ComponentsSystrace.A01("notifyChangeSetCompleteAsync");
        }
        try {
            if (AbstractC45071yS.A00) {
                c44291x3.hashCode();
            }
            c44291x3.A1D = true;
            if (AnonymousClass050.isEndToEndTestRun) {
                C44291x3.A0I(c44291x3);
            }
            synchronized (c44291x3) {
                C168737ul c168737ul = c44291x3.A0B;
                if (c168737ul == null) {
                    c168737ul = new C168737ul(c44291x3.A00);
                }
                c168737ul.A01 = z;
                c168737ul.A00 = interfaceC90624Kt;
                c44291x3.A0e.addLast(c168737ul);
                c44291x3.A0k.set(true);
                c44291x3.A0B = null;
            }
            if (AbstractC42311tU.A01()) {
                C44291x3.A0M(c44291x3, 0);
                if (z) {
                    AbstractC52182Sx abstractC52182Sx = c44291x3.A0R;
                    if (abstractC52182Sx != null && AbstractC45221yi.A00(abstractC52182Sx)) {
                        c44291x3.A0D = abstractC52182Sx.A00;
                    }
                    C44291x3.A0L(c44291x3);
                }
            } else if (c44291x3.A0j.get()) {
                C123435rV.A00().A01(c44291x3.A0S);
            }
            if (AnonymousClass050.isEndToEndTestRun) {
                c44291x3.A0l.set(-1L);
            }
        } finally {
            if (zBc3) {
                ComponentsSystrace.A00();
            }
        }
    }

    @Override // p000X.C49O
    public void CrK(int i, int i2) {
        C44291x3 c44291x3 = this.A00;
        RecyclerView recyclerView = c44291x3.A08;
        if (recyclerView == null) {
            c44291x3.A01 = i;
            c44291x3.A03 = i2;
        } else {
            if (c44291x3.A0p) {
                i = C44291x3.A00(recyclerView, c44291x3, i);
            }
            c44291x3.A0T.CuE(i, i2);
        }
    }

    @Override // p000X.C49O
    public void CrL() {
        C44291x3 c44291x3 = this.A00;
        int iA03 = C44291x3.A03(c44291x3, "comment");
        RecyclerView recyclerView = c44291x3.A08;
        if (recyclerView == null) {
            c44291x3.A01 = iA03;
            c44291x3.A03 = 0;
        } else {
            if (c44291x3.A0p) {
                iA03 = C44291x3.A00(recyclerView, c44291x3, iA03);
            }
            c44291x3.A0T.CuE(iA03, 0);
        }
    }

    @Override // p000X.C49O
    public void Cra(Integer num, int i, int i2) {
        this.A00.A0b(num, i, i2);
    }

    @Override // p000X.C49O
    public void Crb(Integer num, Object obj) {
        C44291x3 c44291x3 = this.A00;
        C24750yX.A0G(num, 2);
        c44291x3.A0b(num, C44291x3.A03(c44291x3, obj), 0);
    }

    @Override // p000X.C4A9
    public void D4j(int i, int i2) {
        this.A00.D4j(i, i2);
    }

    @Override // p000X.C49O
    public boolean DEB() {
        return this.A01;
    }

    @Override // p000X.C4A9
    public /* bridge */ /* synthetic */ void DGg(ViewGroup viewGroup) {
        this.A00.DGg((RecyclerView) viewGroup);
    }

    @Override // p000X.C49O
    public void DHU(C4Ln c4Ln, int i) {
        boolean z = this.A01;
        C44291x3 c44291x3 = this.A00;
        if (!z) {
            c44291x3.A0a(c4Ln, i);
            return;
        }
        if (AnonymousClass050.isEndToEndTestRun) {
            C44291x3.A0I(c44291x3);
        }
        if (AbstractC45071yS.A00) {
            c44291x3.hashCode();
        }
        synchronized (c44291x3) {
            if (c4Ln != null) {
                C44291x3.A0F(new C140456hg(c4Ln, i), c44291x3);
            }
        }
    }

    @Override // p000X.C49O
    public void DIv(List list, int i, int i2) {
        boolean z = this.A01;
        C44291x3 c44291x3 = this.A00;
        if (!z) {
            c44291x3.A0c(list, i);
            return;
        }
        C24750yX.A0G(list, 1);
        if (AnonymousClass050.isEndToEndTestRun) {
            C44291x3.A0I(c44291x3);
        }
        if (AbstractC45071yS.A00) {
            c44291x3.hashCode();
            list.size();
        }
        synchronized (c44291x3) {
            C44291x3.A0F(new C140476hi(list, i), c44291x3);
        }
    }
}
